using AutoHub.Data;
using AutoHub.Models;
using Microsoft.AspNetCore.Mvc;
using Microsoft.EntityFrameworkCore;

namespace AutoHub.Repository
{
    public class LocationRepository
    {
        private readonly DataBaseContext _context;


        public LocationRepository(DataBaseContext _context)
        {
            this._context = _context;         
        }

        public async Task saveMeetUpLocationAsync(MeetUpLocation location)
        {
            try
            {
                _context.MeetUpLocations.Add(location);
                await _context.SaveChangesAsync();
            }
            catch (DbUpdateException ex)
            {
                Console.WriteLine("DB ERROR: " + (ex.InnerException?.Message ?? ex.Message));
                throw;
            }


        }
        public async Task<Boolean> saveMeetUpLocationAsyncTest(MeetUpLocation location)
        {
            try
            {
                _context.MeetUpLocations.Add(location);
                return await _context.SaveChangesAsync() == 1;
            }
            catch (DbUpdateException ex)
            {
                Console.WriteLine("DB ERROR: " + (ex.InnerException?.Message ?? ex.Message));
                throw;
            }


        }

        public async Task<List<MeetUpLocation>> GetMeetUpLocationsAsync()
        {
            return await _context.MeetUpLocations.ToListAsync();


        }



    }
}
