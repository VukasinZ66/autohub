using System.ComponentModel.DataAnnotations;

namespace AutoHub.ViewModel
{
    public class RegisterViewModel
    {

        [Required(ErrorMessage ="Ime je obavezno")]
        public String userName {  get; set; }

        [Required(ErrorMessage = "Prezime je obavezno")]
        public String userLastName { get; set; }

        [Required(ErrorMessage = "Korisnicko ime je obavezno")]
        [StringLength(maximumLength: 20, MinimumLength = 5, ErrorMessage = "Korisnicko ime mora imati izmejdu 20 i 5 karaktera")]
        public String userNickName { get; set; }

        [Required(ErrorMessage = "Lozinka je obavezna")]
        [StringLength(50, MinimumLength = 6, ErrorMessage = "Lozinka mora imati najmanje 6 karaktera")]
        public String password { get; set; }

        public string? ImagePah {  get; set; }
        public IFormFile ImageFile { get; set; }   





    }
}
