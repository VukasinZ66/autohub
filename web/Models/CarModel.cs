using System;
using System.Collections.Generic;

namespace AutoHub.Models;

public partial class CarModel
{
    public int IdMark { get; set; }

    public string NameModel { get; set; } = null!;

    public int IdBrand { get; set; }

    public virtual ICollection<CarModelUser> CarModelUsers { get; set; } = new List<CarModelUser>();

    public virtual CarBrand IdBrandNavigation { get; set; } = null!;
}
