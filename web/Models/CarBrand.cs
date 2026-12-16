using System;
using System.Collections.Generic;

namespace AutoHub.Models;

public partial class CarBrand
{
    public int IdBrand { get; set; }

    public string BrandName { get; set; } = null!;

    public virtual ICollection<CarModel> CarModels { get; set; } = new List<CarModel>();
}
