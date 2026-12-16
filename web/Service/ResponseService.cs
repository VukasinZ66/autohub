using AutoHub.Models;
using AutoHub.Repository;
using AutoHub.ViewModel;

namespace AutoHub.Service
{
    public class ResponseService
    {
        private readonly ResponseRepository _responseRepository;
        private readonly MessageRepository  _messageRepository;
        public ResponseService(ResponseRepository responseRepository, MessageRepository messageRepository)
        {
            _messageRepository = messageRepository;
            _responseRepository = responseRepository;
        }    


        public async Task<List<ResponseViewModel>> GetResponsesFromMessageAsync(int idMessage)
        {



            var list = await _responseRepository.GetResponsesForMessageAsync(idMessage);

            return list.Select(x => new ResponseViewModel
            {
                textResponse = x.TextResponse,
                idMessage = x.IdMessage,
                user = x.User


            }).ToList();
        }


        public async Task<List<Response>> GetResponsesFromMessageAsyncAndroid(int idMessage)
        {
            return await _responseRepository.GetResponsesForMessageAsync(idMessage);

        }



    }
}
