using AutoHub.Data;
using AutoHub.Models;
using AutoHub.Service;
using AutoHub.ViewModel;
using Microsoft.AspNetCore.Mvc;
using Microsoft.EntityFrameworkCore;

namespace AutoHub.Controllers
{
    public class LocationController :Controller
    {
        private readonly LocationService locationService;


        public LocationController(LocationService locationService,DataBaseContext _context)
        {
            this.locationService = locationService;
        }

        [HttpPost]
        public async Task<IActionResult> postMeetUpLocation(MeetUpLocationViewModel meetUpLocationViewModel)
        {
            if (!ModelState.IsValid) return RedirectToAction("HomePage", "Home");


            await locationService.saveMeetUpLocation(meetUpLocationViewModel);

          
            return RedirectToAction("HomePage", "Home");


        }


    }
}
