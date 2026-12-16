using AutoHub.Interfaces.Services;
using AutoHub.Models;
using AutoHub.Repository;
using AutoHub.ViewModel;
using Microsoft.AspNetCore.Identity;

namespace AutoHub.Service
{
    public class AuthService 
    {
        private readonly UserRepository userRepository;
        private readonly IPasswordHasher<User> passwordHasher;
        public AuthService(UserRepository userRepository,IPasswordHasher<User> passwordHasher)
        {
            this.userRepository = userRepository;
            this.passwordHasher = passwordHasher;

        }

        public async Task<User?> LoginValidationAsync(String userNickName, String password)
        {
            var user = await userRepository.GetUserAsync(userNickName);

            if (user == null){ return null; }

            var isEqual = passwordHasher.VerifyHashedPassword(user, user.UserPassHash, password);

            if (isEqual == PasswordVerificationResult.Success) return user;
            return null;

        }


        public async Task<bool> RegisterAsync(RegisterViewModel registerModel)
        {
            var user = new User
            {
                UserName = registerModel.userName,
                UserLastName = registerModel.userLastName,
                UserNickName = registerModel.userNickName,
            };

            User ifExists = await userRepository.findUserByNickNameAsync(user.UserNickName);
            if(ifExists != null)
            {
                return false;
            }

            user.UserPassHash = passwordHasher.HashPassword(user,registerModel.password);

            if (registerModel.ImageFile != null)
            {
                string uploadsFolder = Path.Combine(Directory.GetCurrentDirectory(), "wwwroot/images");
                string uniqueFileName = Guid.NewGuid().ToString() + "_" + registerModel.ImageFile.FileName;
                string filePath = Path.Combine(uploadsFolder, uniqueFileName);

                using (var fileStream = new FileStream(filePath, FileMode.Create))
                {
                    await registerModel.ImageFile.CopyToAsync(fileStream);
                }

                string imagePath = "/images/" + uniqueFileName;

                user.ImagePath = imagePath;

            }

            return   await userRepository.CreateUserAsync(user);

        }

        
    }
}
