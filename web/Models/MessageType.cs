using System;
using System.Collections.Generic;

namespace AutoHub.Models;

public partial class MessageType
{
    public int IdMessageType { get; set; }

    public string MessageTypeName { get; set; } = null!;

    public virtual ICollection<Message> Messages { get; set; } = new List<Message>();
}
