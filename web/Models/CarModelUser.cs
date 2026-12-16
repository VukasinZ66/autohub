using System;
using System.Collections.Generic;

namespace AutoHub.Models;

public partial class CarModelUser
{
    public int IdCarModelUser { get; set; }

    public int UserId { get; set; }

    public int IdMark { get; set; }

    public virtual ICollection<CarModelUserModif> CarModelUserModifs { get; set; } = new List<CarModelUserModif>();

    public virtual CarModel IdMarkNavigation { get; set; } = null!;

    public virtual User User { get; set; } = null!;
}
