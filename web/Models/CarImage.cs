using System;
using System.Collections.Generic;

namespace AutoHub.Models;

public partial class CarImage
{
    public int IdCarImages { get; set; }

    public string CarImage1 { get; set; } = null!;

    public int UserId { get; set; }

    public virtual User User { get; set; } = null!;
}
