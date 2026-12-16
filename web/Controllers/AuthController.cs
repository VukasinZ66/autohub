    using AutoHub.Service;
    using Microsoft.AspNetCore.Mvc;
    using AutoHub.Models;

    namespace AutoHub.Controllers
    {
        public class AuthController : Controller
        {

            private readonly AuthService authService;
            public AuthController(AuthService authService)
            {
                this.authService = authService;
            }

            [HttpGet]
            public IActionResult Login()
            {
                return View();
            }

            [HttpPost]
            public async Task<IActionResult> Login(String userNickName, String password)
            {
            
                User? user =  await authService.LoginValidationAsync(userNickName, password);
                if (user == null)
                {
                    ViewBag.Error = "Pogresno korisnicko ime ili lozinka ";
                    return View();  
                }
                HttpContext.Session.SetInt32("userId", user.UserId);
                HttpContext.Session.SetString("userNickName", user.UserNickName);

                return RedirectToAction("HomePage","Home");



            }
        [HttpPost]
        public IActionResult Logout()
        {
            HttpContext.Session.Clear();
            return RedirectToAction("Login", "Auth");
        }





    }
    }
