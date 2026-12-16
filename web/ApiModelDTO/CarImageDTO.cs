namespace AutoHub.ApiModelDTO
{
    public class CarImageDTO
    {

        public string? CarImagePath { get; set; }
        public List<IFormFile?> CarImage { get; set; } = new List<IFormFile?>(); 

        public int UserId { get; set; }
    }
}
