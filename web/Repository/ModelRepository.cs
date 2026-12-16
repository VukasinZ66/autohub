using AutoHub.Data;
using AutoHub.Models;
using Microsoft.EntityFrameworkCore;

namespace AutoHub.Repository
{
    public class ModelRepository  
    {
        private readonly DataBaseContext _context;
        
        public ModelRepository(DataBaseContext dataBaseContext) 
        {
            this._context = dataBaseContext;

        }


        public async Task<List<CarModel>> GetCarModelsAsync()
        {

            return await _context.CarModels.ToListAsync();
        }

        public async Task<CarModel> GetCarModelById(int idCarModel)
        {
            return await _context.CarModels.FirstOrDefaultAsync(x=>x.IdMark == idCarModel);
        }


    }
}
