using System.ComponentModel.DataAnnotations;

namespace AutoHub.ViewModel
{
    public class MeetUpLocationViewModel
    {
        public int IdMeetUpLocationViewModel {  get; set; }

        [Required]
//        [Range(-90.0, 90.0)]
        public double latitude {  get; set; }

        [Required]
//        [Range(-180.0, 180.0)]
        public double longitude { get; set; }

        [Required]
        public DateTime date {  get; set; }

        [Required]
        [StringLength(200, MinimumLength = 5)]
        public string description { get; set; }

        [Required]
        public string city  { get; set; }

    }
}
