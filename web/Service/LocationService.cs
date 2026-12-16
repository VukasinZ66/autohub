using AutoHub.Models;
using AutoHub.Repository;
using AutoHub.ViewModel;
using System.Globalization;

namespace AutoHub.Service
{
    public class LocationService
    {
        private readonly LocationRepository locationRepository;
        public LocationService(LocationRepository locationRepository) 
        {
            this.locationRepository = locationRepository;
        }    


        public async Task saveMeetUpLocation(MeetUpLocationViewModel meetUpLocationViewModel )
        {
          

                    var meetUpLocation = new MeetUpLocation()
            {
                Latitude = meetUpLocationViewModel.latitude,
                Longitude = meetUpLocationViewModel.longitude,
                City = meetUpLocationViewModel.city,
                Description = meetUpLocationViewModel.description,
                Date = meetUpLocationViewModel.date
            };
            await locationRepository.saveMeetUpLocationAsync(meetUpLocation);



        }
        //public async Task<Boolean> saveMeetUpLocationTest(MeetUpLocationViewModel meetUpLocationViewModel)
        //{


        //    var meetUpLocation = new MeetUpLocation()
        //    {
        //        Latitude = meetUpLocationViewModel.latitude,
        //        Longitude = meetUpLocationViewModel.longitude,
        //        City = meetUpLocationViewModel.city,
        //        Description = meetUpLocationViewModel.description,
        //        Date = meetUpLocationViewModel.date
        //    };
        //    return await locationRepository.saveMeetUpLocationAsyncTest(meetUpLocation);



        //}


        public async Task<List<MeetUpLocationViewModel>> GetAllMeetUpLocationsAsync()
        {
           var locations = await locationRepository.GetMeetUpLocationsAsync();



            return  locations.Select(l => new MeetUpLocationViewModel
            {
                IdMeetUpLocationViewModel = l.IdMeetUpLocation,
                latitude = l.Latitude,
                longitude = l.Longitude,
                description = l.Description,
                city = l.City,
                date = l.Date

            }).ToList();
    
        }

    }
}
