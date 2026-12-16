using AutoHub.Data;
using AutoHub.Models;
using Microsoft.EntityFrameworkCore;

namespace AutoHub.Repository
{
    public class BrandRepository
    {

        DataBaseContext _context;
        public BrandRepository(DataBaseContext dataBaseContext)
        {
            this._context = dataBaseContext;
        }

        public async Task<List<CarBrand>> GetCarBrandsAsync() 
        {
            return await _context.CarBrands.ToListAsync();
        }


    }
}
