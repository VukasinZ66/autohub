using System;
using System.Collections.Generic;

namespace AutoHub.Models;

public partial class User
{
    public int UserId { get; set; }

    public string UserName { get; set; } = null!;

    public string UserNickName { get; set; } = null!;

    public string UserPassHash { get; set; } = null!;

    public string UserLastName { get; set; } = null!;

    public string? ModDescription { get; set; }

    public string? ImagePath { get; set; }

    public virtual ICollection<CarImage> CarImages { get; set; } = new List<CarImage>();

    public virtual ICollection<CarModelUser> CarModelUsers { get; set; } = new List<CarModelUser>();

    public virtual ICollection<Message> Messages { get; set; } = new List<Message>();

    public virtual ICollection<Response> Responses { get; set; } = new List<Response>();
}
