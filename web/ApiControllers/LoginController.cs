using AutoHub.ApiModelDTO;
using AutoHub.Models;
using AutoHub.Service;
using AutoHub.ViewModel;
using AutoHub.Views.Registration;
using Microsoft.AspNetCore.Mvc;

namespace AutoHub.ApiControllers
{

    [ApiController]
    [Route("api/login-register")]
    public class LoginController :ControllerBase
    {
        private readonly AuthService _authService;
        
        public LoginController(AuthService authService)
        {
            _authService = authService; 
        }


        [HttpPost("login")]
        public async Task<IActionResult> Login([FromBody]LoginRequest loginRequest)
        {
            User? user = await _authService.LoginValidationAsync(loginRequest.UserName, loginRequest.Password);
            if (user == null)
            {
                return Unauthorized();
            }
            UserDTO userDTO = new UserDTO()
            {
                UserNickName = user.UserNickName,
                IdUser = user.UserId,
            };
            return Ok(userDTO);

        }

        [HttpPost("register")]
        public async Task<IActionResult> Register([FromForm]RegisterRequest registerRequest)
        {





            if (registerRequest==null)
            {
                return BadRequest();
            }

            RegisterViewModel user = new RegisterViewModel
            {
                userName = registerRequest.UserName,
                userLastName = registerRequest.UserLastName,
                userNickName = registerRequest.UserNickName,
                password = registerRequest.UserPassHash,
                ImageFile = registerRequest.Image

            };
            if (await _authService.RegisterAsync(user))
            {
                return Ok();
            }
            return BadRequest();

        }


    }
}
