using AutoHub.ApiModelDTO;
using AutoHub.Models;
using AutoHub.Service;
using AutoHub.ViewModel;
using Microsoft.AspNetCore.Mvc;

namespace AutoHub.ApiControllers
{
    [ApiController]
    [Route("api/comment-section")]
    public class CommentSectionController : ControllerBase
    {
        private readonly CommentingService _commentingService;
        private readonly ResponseService _responseService;


        public CommentSectionController(CommentingService commentingService, ResponseService responseService)
        {
            _commentingService = commentingService;
            _responseService = responseService;
        }

        [HttpGet("comments")]
        public async Task<IActionResult> GetComments()
        {
            var comments = await _commentingService.GetAllMessagesAsync();
            var results = comments.Select(m => new MessageDTO
            {
                IdMessage = m.IdMessage,
                IdUser = m.User.UserId,
                UserNickName = m.User.UserNickName,
                MessageText = m.MessageText,
                UserPicture = m.User.ImagePath,

            }).ToList();

            return Ok(results);
        }

        [HttpGet("commentsType")]
        public async Task<IActionResult> GetMessagesTypes()
        {
            var types = await _commentingService.GetAllMessagesTypeAsync();
            var results = types.Select(t => new MessageTypeDTO
            {
                IdMessageType = t.IdMessageType,
                MessageTypeName = t.MessageTypeName,
            }).ToList();

            return Ok(results);

        }

        [HttpGet("filter-messages")]
        public async Task<IActionResult> GetMessagesByType(int typeId)
        {
            var messages = await _commentingService.getAllMessagesByTypeAsync(typeId);
            var results = messages.Select(m => new MessageDTO
            {
                IdMessage = m.IdMessage,
                IdUser = m.User.UserId,
                UserNickName = m.User.UserNickName,
                MessageText = m.MessageText,
                UserPicture = m.User.ImagePath,


            }).ToList();

            return Ok(results);
        }

        [HttpPost("post-comment")]
        public async Task<IActionResult> PostMessagesTypes([FromBody]CreateMessageDTO messageDTO)
        {
            Console.WriteLine($"KORISNIKKK {messageDTO.UserName},{messageDTO.messageTypeId}");
            if (messageDTO == null)
            {
                return BadRequest();
            }
            await _commentingService.postMessageAndroid(messageDTO);
            return Ok();
            


        }

        [HttpPost("post-response")]
        public async Task<IActionResult> PostResponse([FromBody]ResponseDTO responseDTO)
        {
            Console.WriteLine("Usli smo u metoduaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
            Console.WriteLine($"{responseDTO.UserName}");
            Console.WriteLine($"{responseDTO.UserId}");
            Console.WriteLine($"{responseDTO.IdMessage}");
            Console.WriteLine($"{responseDTO.TextResponse}");
            if (responseDTO == null)
            {
                Console.WriteLine("ETO GDE PUCAaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
                return BadRequest();
            }
            ResponseViewModel responseViewModel = new ResponseViewModel()
            {
                idMessage = responseDTO.IdMessage,
                textResponse = responseDTO.TextResponse

            };

            await _commentingService.postResponse(responseViewModel, responseDTO.UserId);

            return Ok();

        }

        [HttpGet("responses")]
        public async Task<IActionResult> GetAllResponsesForMessage(int messageId)
        {
            if (messageId == -1)
            {
                return BadRequest();
            }
            var list = await _responseService.GetResponsesFromMessageAsyncAndroid(messageId);
            var results = list.Select(r => new ResponseDTO
            {

                IdMessage = r.IdMessage,
                TextResponse = r.TextResponse,
                UserId = r.UserId,
                UserName = r.User.UserNickName,
                UserPicture = r.User.ImagePath
            });



            return Ok(results);

        }



    }
}
