using AutoHub.Data;
using AutoHub.Models;
using Microsoft.EntityFrameworkCore;

namespace AutoHub.Repository
{
    public class ResponseRepository
    {
        private readonly DataBaseContext _context;

        public ResponseRepository(DataBaseContext _context)
        {
            this._context = _context;
        }

        public async Task postResponse(Response response)
        {
            
            await _context.Responses.AddAsync(response);
            await _context.SaveChangesAsync();
        }

        public async Task<List<Response>> GetResponsesForMessageAsync(int idMessage)
        {
            return await _context.Responses.Include(x=>x.User).Include(x=>x.IdMessageNavigation).Where(x=>x.IdMessage == idMessage).ToListAsync();
        }

    }
}
