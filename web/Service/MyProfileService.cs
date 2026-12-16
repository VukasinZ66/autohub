using AutoHub.Models;
using AutoHub.Repository;
using AutoHub.ViewModel;
using Microsoft.AspNetCore.Http.HttpResults;
using Microsoft.AspNetCore.Mvc;

namespace AutoHub.Service
{
    public class MyProfileService
    {
        private readonly UserRepository _userRepository;
        private readonly BrandRepository _brandRepository;
        private readonly ModelRepository _modelRepository;
        private readonly ModificationRepository _modificationRepository;
        private readonly CarImagesRepository _carImagesRepository;
        private readonly CarModelUserRepository _carModelUserRepository;
        private readonly CarModelUserModifsRepository _carModelModifsRepository;


        public MyProfileService(CarModelUserModifsRepository carModelUserModifsRepository,CarModelUserRepository carModelUserRepository, UserRepository userRepository, BrandRepository brandRepository, ModelRepository modelRepository,ModificationRepository modificationRepository,CarImagesRepository carImagesRepository)
        {
            _userRepository = userRepository;
            _brandRepository = brandRepository;
            _modelRepository = modelRepository;
            _modificationRepository = modificationRepository;
            _carImagesRepository = carImagesRepository;
            _carModelUserRepository = carModelUserRepository;
            _carModelModifsRepository = carModelUserModifsRepository;
        }

        public async Task<User> GetUserByIdAsync(int idUser)
        {
         
            return await _userRepository.GetUserByIdAsync(idUser);
        }

        public async Task<List<CarBrand>> GetCarBrandsAsync()
        {
            return await _brandRepository.GetCarBrandsAsync();
        }

        public async Task<List<CarModel>> GetCarModelsAsync()
        {
            return await _modelRepository.GetCarModelsAsync();
        }
        public async Task<List<ModificationCBViewModel>> GetModificationsAsync(int userId)
        {
            
            List<Modification> list =  await _modificationRepository.GetModificationsAsync();
            List<CarModelUserModif> carModelUserModifs = await _carModelModifsRepository.GetAllModifsForUsersCar(userId);
            return list.Select(x => new ModificationCBViewModel
            {
                Id = x.IdModification,
                ModName = x.ModName,
                IsSelected = carModelUserModifs.Find(m => m.IdModification == x.IdModification) != null ? true : false

            }).ToList();




        }
        public async Task<List<CarImageViewModel>> GetAllCarImagesFromUser(int id)
        {
            User user = await _userRepository.GetUserByIdAsync(id);
            List<CarImage> images = await _carImagesRepository.GetCarImagesByUserIdAsync(id);
            return images.Select(x => new CarImageViewModel
            {
                ImagePath = x.CarImage1,

            }).ToList();



        }


        public async Task PostCarImagesAsync(CarImagesViewModel carImagesViewModel,int userId)
        {
            

            string folder = Path.Combine(Directory.GetCurrentDirectory(), "wwwroot", "car-images");
            foreach (var img in carImagesViewModel.Images)
            {
                if (img == null || img.Length == 0) continue;

                var ext = Path.GetExtension(img.FileName);
                var fileName = $"{Guid.NewGuid()}{ext}";
                var filePath = Path.Combine(folder, fileName);

                using (var fs = new FileStream(filePath, FileMode.Create))
                {
                    await img.CopyToAsync(fs);
                }

                var dbPath = "/car-images/" + fileName;
                await _carImagesRepository.PostCarImagesAsync(dbPath,userId);


            }
        }

        public async Task<bool> PostCar(int idUser,int idModel)
        {
            Console.WriteLine($"{idUser} lolololololololollol");
            if(!await _carModelUserRepository.validatePostCar(idUser))
            {
                return false;
            }


            if (idUser <= 0 && idModel <= 0)
            {
                return false;
            }

            User user =await _userRepository.GetUserByIdAsync(idUser);
            CarModel carModel =  await _modelRepository.GetCarModelById(idModel);
            if (carModel == null && user == null)
            {
                return false;
            }

            CarModelUser carModelUser = new CarModelUser()
            {
                IdMark = idModel,
                UserId = idUser
            };

            return await _carModelUserRepository.PostCar(carModelUser);


        }

        public async Task<String> GetCarBrandModelName(int idUser)
        {
            return await _carModelUserRepository.GetCarBrandModelNameAsync(idUser);

        }

        public async Task<IActionResult> GetAllModificationsForUser(int userId)
        {

            return null;
        }

        public async Task<Boolean> SaveModificationForUser(List<int> modifs, int userId)
        {

            CarModelUser carModelUser = await _carModelUserRepository.GetCarModelUserAsync(userId);
            List<CarModelUserModif> res = new List<CarModelUserModif>();
            foreach (var mod in modifs)
            {
                var curr = new CarModelUserModif()
                {
                    Done = true,
                    IdCarModelUser = carModelUser.IdCarModelUser,
                    IdModification = mod
                };
                res.Add(curr);
            }

            return await _carModelModifsRepository.SaveUpdateAllModifications(res,userId);




        }
        public async void DeleteModificationsForUser(int userId)
        {
        }

        public async Task DeleteCarForUser(int userId)
        {
            await _carModelModifsRepository.RemoveAllModificationsForUser(userId);
            await _carModelUserRepository.RemoveCarForUserAsync(userId);
        }

    }
}
