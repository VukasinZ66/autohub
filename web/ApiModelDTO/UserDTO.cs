namespace AutoHub.ApiModelDTO
{
    public class UserDTO
    {

     
        public int IdUser {  get; set; }
        public string? UserFirstName { get; set; }


        public string? ImagePath { get; set; }


        public string UserNickName { get; set; } = null!;

        public string? UserPassHash { get; set; } = null!;

        public string? UserLastName { get; set; } = null!;

        public string? ModDescription { get; set; }





    }
}
