using AutoHub.Data;
using AutoHub.Models;
using Microsoft.EntityFrameworkCore;

namespace AutoHub.Repository
{
    public class ModificationRepository
    {

        private readonly DataBaseContext _context;

        public ModificationRepository(DataBaseContext context)
        {
            _context = context;
        }

        public async Task<List<Modification>> GetModificationsAsync()
        {
            return await _context.Modifications.ToListAsync();
        }

    }
}
