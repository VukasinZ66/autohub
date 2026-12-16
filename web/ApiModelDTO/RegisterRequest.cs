using Microsoft.AspNetCore.Mvc;

namespace AutoHub.ApiModelDTO
{
    public class RegisterRequest
    {

            [FromForm(Name = "UserName")]
            public string UserName { get; set; }

            [FromForm(Name = "UserlastName")]
            public string UserLastName { get; set; }

            [FromForm(Name = "UserNickName")]
            public string UserNickName { get; set; }

            [FromForm(Name = "UserPassHash")]
            public string UserPassHash { get; set; }

            [FromForm(Name = "image")]
            public IFormFile Image { get; set; }




    }
}
