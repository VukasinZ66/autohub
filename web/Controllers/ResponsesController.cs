using AutoHub.Service;
using AutoHub.ViewModel;
using Microsoft.AspNetCore.Mvc;
using Microsoft.AspNetCore.Mvc.ModelBinding;
using AutoHub.Models;
namespace AutoHub.Controllers
{
    public class ResponsesController:Controller
    {

        private readonly ResponseService responseService;
        private readonly CommentingService commentingService;

        public ResponsesController(ResponseService responseService, CommentingService commentingService)
        {
            this.responseService = responseService;
            this.commentingService = commentingService;
        }

        public async Task<IActionResult> ResponsePage(int idMessage)
        {
            
            var message = await commentingService.GetMessageByIdAsync(idMessage);
            if (message == null)
            {
                ViewBag.Error = ("Poruka ne postoji");
                return RedirectToAction("HomePage","Home");
            }

            List<ResponseViewModel> list = await responseService.GetResponsesFromMessageAsync(idMessage);

            ResponsePageViewModel responePageViewModel = new ResponsePageViewModel
            {
                Message = message,
                ResponseViewModels = list,
            };

            return View(responePageViewModel);
        }

    }
}
