using AutoHub.Data;
using AutoHub.Models;
using Microsoft.EntityFrameworkCore;

namespace AutoHub.Repository
{
    public class UserRepository
    {
        private readonly DataBaseContext _context;

        public UserRepository(DataBaseContext context)
        {
            _context = context;

        }

        public async Task<User?> GetUserAsync(String userNickName)
        {
            return await _context.Users.FirstOrDefaultAsync(u => u.UserNickName == userNickName);

        }

            public async Task<bool> CreateUserAsync(User user) 
            {
                await _context.Users.AddAsync(user);
                return await _context.SaveChangesAsync() > 0 ? true : false;
            
            }

        public async Task<User> findUserByNickNameAsync(String nickName)
        {
            return await _context.Users.FirstOrDefaultAsync(u=> u.UserName == nickName);
        }

        public async Task<User> GetUserByIdAsync(int id)
        {
            return await _context.Users.FirstOrDefaultAsync(x=>x.UserId == id);
        }

        public async void RemoveCarAsync(int userId)
        {


        }


    }
}
