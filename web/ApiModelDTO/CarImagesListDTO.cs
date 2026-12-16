namespace AutoHub.ApiModelDTO
{
    public class CarImagesListDTO
    {

        public ICollection<CarImageDTO> carImages { get; set; } = new List<CarImageDTO>();
    }
}
