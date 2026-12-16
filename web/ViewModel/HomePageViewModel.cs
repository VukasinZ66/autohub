using AutoHub.Models;

namespace AutoHub.ViewModel
{
    public class HomePageViewModel
    {
        public CreateMessageViewModel CreateMessageViewModel { get; set; }
        public List<Message> Comments { get; set; }

        public MeetUpLocationViewModel MeetUpLocation { get; set; }

        public List<MeetUpLocationViewModel> MeetUpLocationsList { get; set; }

        public User User { get; set; }
    }
}
