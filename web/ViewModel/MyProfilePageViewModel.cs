using AutoHub.Models;

namespace AutoHub.ViewModel
{
    public class MyProfilePageViewModel
    {

        public User User { get; set; }


        public string? carModelBrandName {  get; set; }
        public List<CarBrand> CarBrands { get; set; }
        public List<CarModel> CarModels { get; set; }
        public List<ModificationCBViewModel> Modifications { get; set; }
        public List<CarImageViewModel> carImageViewModel { get; set; } // za prikaz slikaaaaaaaaaaaaaaaaaaa

        public CarImagesViewModel carImagesViewModel { get; set; }// za uplooooooooooooooooooad

    }
}
