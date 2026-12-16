using AutoHub.ApiModelDTO;
using AutoHub.Models;
using AutoHub.Repository;
using AutoHub.ViewModel;

namespace AutoHub.Service
{
    public class CommentingService
    {
        private readonly MessageTypeRepository messageTypeRepository;
        private readonly MessageRepository messageRepository;
        private readonly ResponseRepository responseRepository;
        private readonly UserRepository userRepository;
        public CommentingService(MessageTypeRepository messageTypeRepository,MessageRepository messageRepository,ResponseRepository responseRepository,UserRepository userRepository)
        {
            this.messageTypeRepository = messageTypeRepository;
            this.messageRepository = messageRepository; 
            this.responseRepository = responseRepository;
            this.userRepository = userRepository;
        }

        public async Task<List<MessageType>> GetAllMessagesTypeAsync()
        {
            return await messageTypeRepository.GetAllAsync();
        }

        public async Task<Message> GetMessageByIdAsync(int id)
        {
            return await messageRepository.GetMessageByIdAsync(id);
        }
        public async Task<MessageType> GetMessageTypeById(int id)
        {
            return await messageTypeRepository.GetMessageTypeByIdAsync(id);
        }

        public async Task postMessage(CreateMessageViewModel createmessageViewModel, int userId)
        {
            var message = new Message
            {
                MessageText = createmessageViewModel.messageText,
                IdMessageType = createmessageViewModel.messageTypeId,
                UserId = userId
            };

            await messageRepository.saveMessage(message);


        }

        public async Task postMessageAndroid(CreateMessageDTO createMessageDTO)
        {
            var message = new Message
            {
                MessageText = createMessageDTO.MessageText,
                IdMessageType = createMessageDTO.messageTypeId,
                UserId = createMessageDTO.UserId
            };

            await messageRepository.saveMessage(message);
        }

        public async Task<List<Message>> GetAllMessagesAsync()
        {
            return  await messageRepository.GetAllMessagesAsync();

        }

        public async Task<List<Message>> getAllMessagesByTypeAsync(int idMessageType)
        {
            return await messageRepository.GetAllMessageByType(idMessageType);
        }

        public async Task postResponse(ResponseViewModel createresponseViewModel, int userId)
        {
            Response response = new Response()
            {
                UserId = userId,
                TextResponse = createresponseViewModel.textResponse,
                IdMessage = createresponseViewModel.idMessage,


            };

            await responseRepository.postResponse(response);



        }

        public async Task<User> GetUserByIdAsync(int id)
        {
            return await userRepository.GetUserByIdAsync(id);
        }

        public IQueryable<Message> QueryMessages()
        {
            return messageRepository.GetAllMessagesQueryable();
        }

        


    }
}
