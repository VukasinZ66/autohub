using AutoHub.Models;
using AutoHub.Service;
using AutoHub.ViewModel;
using Microsoft.AspNetCore.Mvc;
namespace AutoHub.Controllers
{
    public class RegisterController : Controller
    {
        private readonly AuthService authService;

        public RegisterController(AuthService authService) 
        {
            this.authService = authService;
        }


        [HttpGet]
        public IActionResult Registration()
        {
            return View();
        }

        [HttpPost]
        public async Task<IActionResult> Registration(RegisterViewModel registerViewModel)
        {
            if (!ModelState.IsValid) return View(registerViewModel);
            bool isOk = await authService.RegisterAsync(registerViewModel);
             if(isOk)
            {
                return RedirectToAction("Login","Auth");
            }
            ModelState.AddModelError("", "Something went wrong, please try again.");
            return View(registerViewModel);
        }
        
        

    }
}
