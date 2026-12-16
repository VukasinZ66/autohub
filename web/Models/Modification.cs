using System;
using System.Collections.Generic;

namespace AutoHub.Models;

public partial class Modification
{
    public int IdModification { get; set; }

    public string ModName { get; set; } = null!;

    public virtual ICollection<CarModelUserModif> CarModelUserModifs { get; set; } = new List<CarModelUserModif>();
}
