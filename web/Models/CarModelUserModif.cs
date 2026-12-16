using System;
using System.Collections.Generic;

namespace AutoHub.Models;

public partial class CarModelUserModif
{
    public int IdCarModelUserModifs { get; set; }

    public bool Done { get; set; }

    public int IdCarModelUser { get; set; }

    public int IdModification { get; set; }

    public virtual CarModelUser IdCarModelUserNavigation { get; set; } = null!;

    public virtual Modification IdModificationNavigation { get; set; } = null!;
}
