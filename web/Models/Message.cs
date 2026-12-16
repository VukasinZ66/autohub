using System;
using System.Collections.Generic;

namespace AutoHub.Models;

public partial class Message
{
    public int IdMessage { get; set; }

    public string MessageText { get; set; } = null!;

    public string? ImageMessage { get; set; }

    public int IdMessageType { get; set; }

    public int UserId { get; set; }

    public virtual MessageType IdMessageTypeNavigation { get; set; } = null!;

    public virtual ICollection<Response> Responses { get; set; } = new List<Response>();

    public virtual User User { get; set; } = null!;
}
