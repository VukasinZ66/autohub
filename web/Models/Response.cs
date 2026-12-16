using System;
using System.Collections.Generic;

namespace AutoHub.Models;

public partial class Response
{
    public int IdResponse { get; set; }

    public string TextResponse { get; set; } = null!;

    public string? ImageResponse { get; set; }

    public int IdMessage { get; set; }

    public int UserId { get; set; }

    public virtual Message IdMessageNavigation { get; set; } = null!;

    public virtual User User { get; set; } = null!;
}
