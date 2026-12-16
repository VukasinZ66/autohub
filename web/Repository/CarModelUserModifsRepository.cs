using AutoHub.Data;
using AutoHub.Models;
using Microsoft.EntityFrameworkCore;

namespace AutoHub.Repository
{
    public class CarModelUserModifsRepository
    {
        private readonly DataBaseContext _context;
        public CarModelUserModifsRepository(DataBaseContext dataBaseContext) 
        { 
            _context = dataBaseContext;
        }


        public async Task<List<CarModelUserModif>> GetAllModifsForUsersCar(int idUser)
        {

            var res= await _context.CarModelUserModifs
               .Include(u => u.IdCarModelUserNavigation)
               .Where(x => x.IdCarModelUserNavigation.UserId == idUser).ToListAsync();

        return res;
        }
        
        public async Task RemoveAllModificationsForUser(int idUser)
        {
            var existing = await _context.CarModelUserModifs
                .Include(u => u.IdCarModelUserNavigation)
               .Where(x => x.IdCarModelUserNavigation.UserId == idUser)
               .ToListAsync();

             _context.CarModelUserModifs.RemoveRange(existing);

            await _context.SaveChangesAsync();

        }

        public async Task<Boolean> SaveUpdateAllModifications(List<CarModelUserModif> modifications,int idUser)
        {
            var existing = await _context.CarModelUserModifs
                .Include(u => u.IdCarModelUserNavigation)
               .Where(x => x.IdCarModelUserNavigation.UserId == idUser)
               .ToListAsync();

            _context.CarModelUserModifs.RemoveRange(existing);


            await _context.AddRangeAsync(modifications);
            return await _context.SaveChangesAsync()!=0?true:false;

        }



    }
}
