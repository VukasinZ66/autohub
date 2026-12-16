using AutoHub.Models;
using AutoHub.Service;
using AutoHub.ViewModel;
using Microsoft.AspNetCore.Mvc;
using Microsoft.AspNetCore.OData.Query;
namespace AutoHub.Controllers
{
    public class HomeController : Controller
    {
        private readonly CommentingService messageService;
        private readonly LocationService locationService;
        
        public HomeController(CommentingService messageService,LocationService locationService)
        {
            this.messageService = messageService;
            this.locationService = locationService;
        }


        [HttpGet]
        public async Task<IActionResult> HomePage(int? messageTypeId)
        {
            var allMessages = new List<Message>();
            if(messageTypeId ==  null || messageTypeId == 0)
            {
                allMessages = await messageService.GetAllMessagesAsync();
            }else
            {
                allMessages =await messageService.getAllMessagesByTypeAsync((int)messageTypeId);

            }

            var userId = HttpContext.Session.GetInt32("userId");
            User user = await messageService.GetUserByIdAsync((int) userId);


            HomePageViewModel homePageViewModel = new()
            {
                CreateMessageViewModel = new CreateMessageViewModel
                {
                    messageTypes = await messageService.GetAllMessagesTypeAsync()
                },
                Comments = allMessages,
                MeetUpLocationsList = await locationService.GetAllMeetUpLocationsAsync(),
                User = user

            };


            

            return View(homePageViewModel);
        }

        [HttpPost]
        public async Task<IActionResult> PostComment(CreateMessageViewModel createMessageViewModel)
        {
            if (!ModelState.IsValid)
            {
                createMessageViewModel.messageTypes = await messageService.GetAllMessagesTypeAsync();

                return View("HomePage", createMessageViewModel);
            }
            var userId = HttpContext.Session.GetInt32("userId");

            await messageService.postMessage(createMessageViewModel, (int)userId);

            return RedirectToAction("HomePage");
        }



        [HttpPost]
        public async Task<IActionResult> PostResponse(ResponseViewModel createResponseViewModel)
        {
            if (!ModelState.IsValid)
            {

                return RedirectToAction("HomePage");
            }
            var userId = HttpContext.Session.GetInt32("userId");
            if(userId == null)
            {
                return RedirectToAction("Login", "Auth");
            }
           await messageService.postResponse(createResponseViewModel,(int)userId);


            return RedirectToAction("HomePage");
        }


        [HttpGet]
        public async Task<IActionResult> RedirectToSelectedUserProfile(int id)
        {
            Console.WriteLine($"USER ID JEEEEEEEEEEEEEEEEEEE{id}");
            var userToBeRedirected = await  messageService.GetUserByIdAsync(id);
            if (userToBeRedirected == null)
            {
                return RedirectToAction("HomePage");
            }


            return RedirectToAction("MyProfile", "MyProfile", new { userToRedirect = id});
        }


        [EnableQuery]
        [HttpGet]
        public IActionResult GetMessages()
        {
            return Ok(messageService.QueryMessages());
        }

    }
}
