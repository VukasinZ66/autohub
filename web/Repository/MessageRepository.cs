using AutoHub.Data;
using AutoHub.Models;
using Microsoft.EntityFrameworkCore;

namespace AutoHub.Repository
{
    public class MessageRepository
    {
        private readonly DataBaseContext _context;

        public MessageRepository(DataBaseContext context    )
        {
            _context = context;
        }

        public async Task saveMessage(Message message)
        {        
            await _context.Messages.AddAsync( message );
            await _context.SaveChangesAsync();
        }

        public async Task<List<Message>> GetAllMessagesAsync()
        {
            return await _context.Messages.Include(x=> x.User).ToListAsync();   
        }

        public async Task<List<Message>> GetAllMessageByType(int idMessageType)
        {
                return await _context.Messages.Include(x=>x.User).Where(x=>x.IdMessageType == idMessageType).ToListAsync();


        }

        public async Task<Message> GetMessageByIdAsync(int id)
        {

            return await _context.Messages.Include(u=>u.User).FirstOrDefaultAsync(x => x.IdMessage == id);

        }

        public IQueryable<Message> GetAllMessagesQueryable()
        {
            return _context.Messages;
        }



    }
}
