using AutoHub.Models;

namespace AutoHub.ViewModel
{
    public class CreateMessageViewModel
    {
        public string messageText { get; set; }

        public int messageTypeId { get; set; }


        public List<MessageType> messageTypes { get; set; } = new();

    }
}
