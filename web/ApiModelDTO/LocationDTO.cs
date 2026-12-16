namespace AutoHub.ApiModelDTO
{
    public class LocationDTO
    {
        public int IdLocation{ get; set; }

        public double Latitude { get; set; }

        public double Longitude { get; set; }

        public String Date { get; set; }

        public string Description { get; set; } = null!;

        public string? City { get; set; }
        }
}
