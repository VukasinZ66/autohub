using AutoHub.ApiModelDTO;
using AutoHub.Models;
using AutoHub.Service;
using AutoHub.ViewModel;
using Microsoft.AspNetCore.Mvc;

namespace AutoHub.ApiControllers
{
    [ApiController]
    [Route("api/meetup-location")]
    public class LocationController:ControllerBase
    {
        private readonly LocationService locationService;

        public LocationController(LocationService locationService)
        {
            this.locationService = locationService;
        }


        [HttpGet]
        [Route("locations")]
        public async Task<IActionResult> getAllMeetupLocations()
        {
            var meetUpLocations = await locationService.GetAllMeetUpLocationsAsync();
            var results = meetUpLocations.Select(l => new LocationDTO
            {
                IdLocation = l.IdMeetUpLocationViewModel,
                Latitude = l.latitude,
                Longitude = l.longitude,
                Date = l.date.ToString(),
                Description = l.description,
                City = l.city,
            }).ToList();

            return Ok(results);
        }


        [HttpPost]
        [Route("save-location")]
        public async Task<IActionResult> saveMeetUpLocation([FromBody] LocationDTO locationDTO)
        {
            DateTime dateTime = DateTime.Parse(locationDTO.Date);
            Console.WriteLine($"ALOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO {locationDTO.Latitude}");
            MeetUpLocationViewModel viewModel = new MeetUpLocationViewModel
            {
                latitude = locationDTO.Latitude,
                longitude = locationDTO.Longitude,
                date= dateTime,
                city=locationDTO.City,
                description=locationDTO.Description,
            };

           await locationService.saveMeetUpLocation(viewModel);
            return Ok();

        }
    }
}
