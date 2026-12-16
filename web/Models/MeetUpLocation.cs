using System;
using System.Collections.Generic;

namespace AutoHub.Models;

public partial class MeetUpLocation
{
    public int IdMeetUpLocation { get; set; }

    public double Latitude { get; set; }

    public double Longitude { get; set; }

    public DateTime Date { get; set; }

    public string Description { get; set; } = null!;

    public string? City { get; set; }
}
