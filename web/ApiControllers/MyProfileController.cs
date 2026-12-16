using AutoHub.ApiModelDTO;
using AutoHub.Models;
using AutoHub.Service;
using AutoHub.ViewModel;
using Microsoft.AspNetCore.Mvc;

namespace AutoHub.ApiControllers
{
    [ApiController]
    [Route("api/my-profile")]
    public class MyProfileController:ControllerBase
    {
        MyProfileService _service;
        public MyProfileController(MyProfileService myProfileService)
        {
            _service = myProfileService;
        }

        [HttpPost("car-images")]
        public async Task<IActionResult> postCarImages([FromForm] CarImageDTO imageDTO) 
        {
            Console.WriteLine($"BROOOOOOOOOOOOOOOOOOJ SLIKA JE {imageDTO.CarImage.Count}");


            if (imageDTO == null || imageDTO.CarImage.Count == 0&& imageDTO.UserId>=0) 
            {
                return BadRequest();
            }

            CarImagesViewModel carImagesViewModel = new CarImagesViewModel()
            {
                Images = imageDTO.CarImage
            };

           await _service.PostCarImagesAsync(carImagesViewModel, imageDTO.UserId);

            return Ok();

        }

        [HttpGet("get-images")]
        public async Task<IActionResult> GetCarImages(int userId)
        {
            Console.WriteLine($"EVO NAAAAAAAAAAAS LELE{userId}");
            var list = await _service.GetAllCarImagesFromUser(userId);
            return Ok(list);

        }



    }
}
