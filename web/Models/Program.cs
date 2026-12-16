using AutoHub.Data;
using AutoHub.Repository;
using AutoHub.Service;
using Microsoft.AspNetCore.Identity;
using Microsoft.AspNetCore.Localization;
using Microsoft.EntityFrameworkCore;
using System.Globalization;
using Microsoft.AspNetCore.OData;
using Microsoft.OData.ModelBuilder;
using Microsoft.OData.Edm;


namespace AutoHub.Models
{
    public class Program
    {
        public static void Main(string[] args)
        {
            var builder = WebApplication.CreateBuilder(args);

            builder.Services.AddDbContext<DataBaseContext>(options =>
                    options.UseSqlServer(builder.Configuration.GetConnectionString("DefaultConnection")));
            builder.Services.AddScoped<UserRepository, UserRepository>();
            builder.Services.AddScoped<AuthService, AuthService>();
            builder.Services.AddScoped<IPasswordHasher<User>, PasswordHasher<User>>();
            builder.Services.AddScoped<CommentingService, CommentingService> ();
            builder.Services.AddScoped<MessageTypeRepository, MessageTypeRepository>();
            builder.Services.AddScoped<MessageRepository, MessageRepository>();
            builder.Services.AddScoped<ResponseRepository, ResponseRepository>();
            builder.Services.AddScoped<LocationRepository, LocationRepository>();
            builder.Services.AddScoped<LocationService, LocationService>();
            builder.Services.AddScoped<ResponseService, ResponseService>();
            builder.Services.AddScoped<MyProfileService,MyProfileService>();
            builder.Services.AddScoped<ModelRepository, ModelRepository>();
            builder.Services.AddScoped<BrandRepository, BrandRepository>();
            builder.Services.AddScoped<ModificationRepository, ModificationRepository>();
            builder.Services.AddScoped<CarImagesRepository, CarImagesRepository>();
            builder.Services.AddScoped<CarModelUserRepository,CarModelUserRepository>();
            builder.Services.AddScoped<CarModelUserModifsRepository, CarModelUserModifsRepository>();
            builder.Services.AddControllersWithViews();

            builder.Services.AddDistributedMemoryCache();
            builder.Services.AddSession(options =>
            {
                options.IdleTimeout = TimeSpan.FromHours(2);
                options.Cookie.HttpOnly = true;
                options.Cookie.IsEssential = true;
            });
            builder.Services.AddCors(options =>
            {
                options.AddDefaultPolicy(policy =>
                    policy.AllowAnyOrigin()
                          .AllowAnyHeader()
                          .AllowAnyMethod());
            });


           
            var app = builder.Build();

            app.UseStaticFiles();

            app.UseRouting();
            app.UseSession();
            app.UseCors();
            app.MapControllerRoute(
                name: "default",
                pattern: "{controller=Auth}/{action=Login}/{id?}");
           
            var supportedCultures = new[] { new CultureInfo("sr-Latn-RS") };

            app.UseRequestLocalization(new RequestLocalizationOptions
            {
                DefaultRequestCulture = new RequestCulture("sr-Latn-RS"),
                SupportedCultures = supportedCultures,
                SupportedUICultures = supportedCultures
            });

            app.UseStaticFiles();

            app.Run("http://0.0.0.0:5189");
        }
    }
}
