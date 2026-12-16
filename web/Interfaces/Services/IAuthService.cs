namespace AutoHub.Interfaces.Services
{
    public interface IAuthService
    {

        Task<bool> LoginValidation();
    }
}
