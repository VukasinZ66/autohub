using AutoHub.Data;
using AutoHub.Models;
using Microsoft.EntityFrameworkCore;

namespace AutoHub.Repository
{
    public class CarModelUserRepository
    {
        DataBaseContext _context;

        public CarModelUserRepository(DataBaseContext context)
        {
            _context = context;
        }

        public async Task<bool> PostCar(CarModelUser carModelUser)
        {
            await _context.CarModelUsers.AddAsync(carModelUser);
            return await _context.SaveChangesAsync() > 0 ? true : false;
        }
        public async Task<bool> validatePostCar(int userId)
        {
            return await _context.CarModelUsers.FirstOrDefaultAsync(x => x.UserId == userId) == null ? true : false;
        }
        public async Task<string> GetCarBrandModelNameAsync(int idUser)
        {

            var carModelUser = await _context.CarModelUsers.
                Include(c => c.IdMarkNavigation)
                .ThenInclude(m => m.IdBrandNavigation)
                .FirstOrDefaultAsync(x => x.UserId == idUser);

            if (carModelUser != null)
            {
                return carModelUser.IdMarkNavigation.NameModel + " " + carModelUser.IdMarkNavigation.IdBrandNavigation.BrandName;
            }
            return "Please select youre vehicle";
        }
        public async Task<CarModelUser> GetCarModelUserAsync(int userId)
        {
            return await _context.CarModelUsers.FirstOrDefaultAsync(x => x.UserId == userId);
        }

        public async Task RemoveCarForUserAsync(int idUser)
        {
            var carModelUser = _context.CarModelUsers.FirstOrDefault(x => x.UserId == idUser);
            if (carModelUser != null)
            {
                _context.CarModelUsers.RemoveRange(carModelUser);
                await _context.SaveChangesAsync();
            }

        }
    }
}