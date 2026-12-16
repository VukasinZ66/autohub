namespace AutoHub.ApiModelDTO
{
    public class MessageDTO
    {

        public int IdMessage {  get; set; }
        public string MessageText { get; set; }
        public int IdUser {  get; set; }
        public string UserNickName {  get; set; }
        public string UserPicture {  get; set; }

        public int? idMessageType {  get; set; }



    }
}
