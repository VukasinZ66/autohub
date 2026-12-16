using AutoHub.Models;

namespace AutoHub.ViewModel
{
    public class MessageViewModel
    {
        public string MessageText { get; set; }
        public string MessageTypeName { get; set; }
        public string UserName { get; set; }

        public List<ResponseViewModel> responsesToAComment {  get; set; }
    }

}
