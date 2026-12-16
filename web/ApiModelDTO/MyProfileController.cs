using AutoHub.Models;
using AutoHub.Service;
using Microsoft.AspNetCore.Mvc;

namespace AutoHub.ApiModelDTO
{
    [ApiController]
    [Route("api/my-profile")]
    public class MyProfileController:ControllerBase
    {
        private MyProfileService _profileService;
        public MyProfileController(MyProfileService myProfileService) 
        {
            _profileService = myProfileService;

        }

        [HttpGet("user")]
        public async Task<IActionResult> GetUserByIdAsync(int userId)
        {
            Console.WriteLine("USLI SMO LLELELELLELELELELELELEL");
            if(userId <= 0)
            {
                Console.WriteLine("PUKLIIIIIIIIIIIIIII");
                return BadRequest();
            }

            User user = await _profileService.GetUserByIdAsync(userId);

            UserDTO userDTO = new UserDTO
            {
                IdUser = user.UserId,
                UserFirstName = user.UserName,
                UserLastName = user.UserLastName,
                UserNickName = user.UserNickName,
                ImagePath = user.ImagePath,
                //ModDescription = user.ModDescription,
            };

            return Ok(userDTO);

        }

        [HttpGet("car-brands")]
        public async Task<IActionResult> GetCarBrands()
        {

            Console.WriteLine("USLI SMO U SPINEEER METODUUUUUUUUUUUUUUUUUUUUUUUUUU");
            List<CarBrand> carBrands = await _profileService.GetCarBrandsAsync();
            var results = carBrands.Select(x => new CarBrandDTO
            {
                IdBrand = x.IdBrand,
                BrandName = x.BrandName

            });

            return Ok(results);

        }

        [HttpGet("car-models")]
        public async Task<IActionResult> GetCarModels()
        {
            Console.WriteLine("USLI SMO U SPINEEER METODUUUUUUUUUUUUUUUUUUUUUUUUUU@@@@@@@@@@@@@@@@@@@@@@@@@@");
            List<CarModel> carModels = await  _profileService.GetCarModelsAsync();
            var results = carModels.Select(x => new CarModelDTO
            {
                IdMark = x.IdMark,
                IdBrand = x.IdBrand,
                NameModel = x.NameModel,
            });

            return Ok(results);
        }

        [HttpPost("post-car")]
        public async Task<IActionResult> PostCar(int idUser,int idModel)
        {
            Console.WriteLine($"POSTCAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAR{idUser}, KOLAAA{idModel}");
            return Ok(await _profileService.PostCar(idUser, idModel));
        }

    }
}
