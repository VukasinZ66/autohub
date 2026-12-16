using AutoHub.Data;
using AutoHub.Models;

namespace AutoHub.Repository
{
    public class CarImagesRepository
    {
        private readonly DataBaseContext _context;
        public CarImagesRepository(DataBaseContext _context)
        {
            this._context = _context;
        }

        public async Task PostCarImagesAsync(string dbFileName, int userId)
        {
            _context.CarImages.Add(new CarImage
            {
                UserId = userId,
                CarImage1 = dbFileName

            });

            await _context.SaveChangesAsync();
        }


        public async Task<List<CarImage>> GetCarImagesByUserIdAsync(int id)
        {
            return _context.CarImages.Where(x=>x.UserId == id).ToList();

        }
    }
}
