using AutoHub.Models;
using AutoHub.Repository;
using AutoHub.Service;
using AutoHub.ViewModel;
using Microsoft.AspNetCore.Mvc;
using Microsoft.EntityFrameworkCore;

namespace AutoHub.Controllers
{
    public class MyProfileController :Controller
    {

        private readonly MyProfileService _profileService;

        public MyProfileController(MyProfileService myProfileService) 
        {
            _profileService = myProfileService;
        }

        public async Task<IActionResult> MyProfile(int? userToRedirect)
        {
            int userId;
            User user;
            if (userToRedirect != null )
            {
                userId = (int)userToRedirect;
                user = await _profileService.GetUserByIdAsync(userId);
            }
            else
            {
                userId = (int)HttpContext.Session.GetInt32("userId");
                user = await _profileService.GetUserByIdAsync(userId);
            }
            
            
            string carBrandModelName = await _profileService.GetCarBrandModelName((int)userId);
            List<CarBrand> brands = await _profileService.GetCarBrandsAsync(); 
            List<CarModel> models = await _profileService.GetCarModelsAsync();
            List<ModificationCBViewModel> modifs = await _profileService.GetModificationsAsync((int)userId);
            List<CarImageViewModel> images = await _profileService.GetAllCarImagesFromUser((int)userId);

            MyProfilePageViewModel myProfilePageViewModel = new MyProfilePageViewModel()
            {
                User = user,
                carModelBrandName = carBrandModelName,
                CarBrands = brands,
                CarModels = models,
                Modifications = modifs,
                carImageViewModel = images
            };
            return View(myProfilePageViewModel);
        }

        [HttpPost]
        public async Task<IActionResult> SaveImageOfCarsForUser(CarImagesViewModel carImagesViewModel,int userId)
        {
            Console.WriteLine($"USERIDDDDDDDDDDDJE {userId}");
            int sessionUserId = (int)HttpContext.Session.GetInt32("userId");
            Console.WriteLine($"USERIDDDDDDDDDDDJEaksajkjskajkajka {sessionUserId}");
            if (sessionUserId == 0 || sessionUserId != userId)
            {
                return Unauthorized();
            }

           

            if(carImagesViewModel.Images == null || carImagesViewModel.Images.Count == 0)
            {
                return RedirectToAction("MyProfile");
            }

            await _profileService.PostCarImagesAsync(carImagesViewModel,(int)sessionUserId);

            return RedirectToAction("MyProfile");

        }

        

        [HttpPost]
        public async Task<IActionResult> AddCar(int carModel,int userId)
        {
            

            int sessionUserId = (int) HttpContext.Session.GetInt32("userId");
            if (sessionUserId == 0 || sessionUserId != userId)
            {
                return Unauthorized();
            }


            if(await _profileService.PostCar(sessionUserId, carModel))
            {
                return RedirectToAction("MyProfile");
            }

            return RedirectToAction("MyProfile");

        }
        [HttpPost]
        public async Task<IActionResult> SaveModifications(List<int> mods, int userId)
        {
            int sessionUserId = (int)HttpContext.Session.GetInt32("userId");
            if (sessionUserId == 0 || sessionUserId != userId)
            {
                return Unauthorized();
            }
            await _profileService.SaveModificationForUser(mods,sessionUserId);
            return RedirectToAction("MyProfile");

        }

        public async Task<IActionResult> RemoveCar()
        {
            int userId = (int)HttpContext.Session.GetInt32("userId");
            await _profileService.DeleteCarForUser(userId);
            return RedirectToAction("MyProfile");
        }



    }
}
