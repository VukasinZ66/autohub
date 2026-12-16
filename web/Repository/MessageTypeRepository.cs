using AutoHub.Data;
using AutoHub.Models;
using Microsoft.EntityFrameworkCore;

namespace AutoHub.Repository
{
    public class MessageTypeRepository
    {
        private readonly DataBaseContext dbContext;



        public MessageTypeRepository(DataBaseContext dbContext)
        {
            this.dbContext = dbContext;
        }

        public async Task<List<MessageType>> GetAllAsync() 
        {
            return await dbContext.MessageTypes.ToListAsync();
        }

        public async Task<MessageType> GetMessageTypeByIdAsync(int id)
        {
            return await dbContext.MessageTypes.FirstOrDefaultAsync(x=> x.IdMessageType == id);
        }



    }
}
