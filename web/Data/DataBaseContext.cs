using System;
using System.Collections.Generic;
using AutoHub.Models;
using Microsoft.EntityFrameworkCore;

namespace AutoHub.Data;

public partial class DataBaseContext : DbContext
{
    public DataBaseContext()
    {
    }

    public DataBaseContext(DbContextOptions<DataBaseContext> options)
        : base(options)
    {
    }

    public virtual DbSet<CarBrand> CarBrands { get; set; }

    public virtual DbSet<CarImage> CarImages { get; set; }

    public virtual DbSet<CarModel> CarModels { get; set; }

    public virtual DbSet<CarModelUser> CarModelUsers { get; set; }

    public virtual DbSet<CarModelUserModif> CarModelUserModifs { get; set; }

    public virtual DbSet<MeetUpLocation> MeetUpLocations { get; set; }

    public virtual DbSet<Message> Messages { get; set; }

    public virtual DbSet<MessageType> MessageTypes { get; set; }

    public virtual DbSet<Modification> Modifications { get; set; }

    public virtual DbSet<Response> Responses { get; set; }

    public virtual DbSet<User> Users { get; set; }

    protected override void OnConfiguring(DbContextOptionsBuilder optionsBuilder)
#warning To protect potentially sensitive information in your connection string, you should move it out of source code. You can avoid scaffolding the connection string by using the Name= syntax to read it from configuration - see https://go.microsoft.com/fwlink/?linkid=2131148. For more guidance on storing connection strings, see https://go.microsoft.com/fwlink/?LinkId=723263.
        => optionsBuilder.UseSqlServer("Server=localhost\\SQLEXPRESS;Database=AutoHub;Trusted_Connection=True;TrustServerCertificate=True;");

    protected override void OnModelCreating(ModelBuilder modelBuilder)
    {
        modelBuilder.Entity<CarBrand>(entity =>
        {
            entity.HasKey(e => e.IdBrand).HasName("PK__CarBrand__E353A48E0305DDC5");

            entity.ToTable("CarBrand");

            entity.Property(e => e.IdBrand).HasColumnName("idBrand");
            entity.Property(e => e.BrandName)
                .HasMaxLength(256)
                .HasColumnName("brandName");
        });

        modelBuilder.Entity<CarImage>(entity =>
        {
            entity.HasKey(e => e.IdCarImages).HasName("PK__CarImage__3A834896E9C6B361");

            entity.Property(e => e.IdCarImages).HasColumnName("idCarImages");
            entity.Property(e => e.CarImage1)
                .HasMaxLength(200)
                .HasColumnName("carImage");
            entity.Property(e => e.UserId).HasColumnName("userId");

            entity.HasOne(d => d.User).WithMany(p => p.CarImages)
                .HasForeignKey(d => d.UserId)
                .HasConstraintName("FK_CarImages_User");
        });

        modelBuilder.Entity<CarModel>(entity =>
        {
            entity.HasKey(e => e.IdMark).HasName("PK__CarModel__C362C40C9F9ECF05");

            entity.ToTable("CarModel");

            entity.Property(e => e.IdMark).HasColumnName("idMark");
            entity.Property(e => e.IdBrand)
                .HasDefaultValue(1)
                .HasColumnName("idBrand");
            entity.Property(e => e.NameModel)
                .HasMaxLength(256)
                .HasColumnName("nameModel");

            entity.HasOne(d => d.IdBrandNavigation).WithMany(p => p.CarModels)
                .HasForeignKey(d => d.IdBrand)
                .OnDelete(DeleteBehavior.ClientSetNull)
                .HasConstraintName("FK_CarModel_CarBrand");
        });

        modelBuilder.Entity<CarModelUser>(entity =>
        {
            entity.HasKey(e => e.IdCarModelUser);

            entity.ToTable("CarModel_User");

            entity.Property(e => e.IdCarModelUser)
                .ValueGeneratedOnAdd()
                .HasColumnName("idCarModelUser");
            entity.Property(e => e.IdMark).HasColumnName("idMark");
            entity.Property(e => e.UserId).HasColumnName("userId");

            entity.HasOne(d => d.IdMarkNavigation).WithMany(p => p.CarModelUsers)
                .HasForeignKey(d => d.IdMark)
                .OnDelete(DeleteBehavior.ClientSetNull)
                .HasConstraintName("FK_CarModelUser_CarModel");

            entity.HasOne(d => d.User).WithMany(p => p.CarModelUsers)
                .HasForeignKey(d => d.UserId)
                .OnDelete(DeleteBehavior.ClientSetNull)
                .HasConstraintName("FK_CarModelUser_User");
        });

        modelBuilder.Entity<CarModelUserModif>(entity =>
        {
            entity.HasKey(e => e.IdCarModelUserModifs).HasName("PK__CarModel__70E205424D4C598E");

            entity.ToTable("CarModel_User_Modifs");

            entity.Property(e => e.IdCarModelUserModifs).HasColumnName("idCarModelUserModifs");
            entity.Property(e => e.Done).HasColumnName("done");
            entity.Property(e => e.IdCarModelUser).HasColumnName("idCarModelUser");
            entity.Property(e => e.IdModification).HasColumnName("idModification");

            entity.HasOne(d => d.IdCarModelUserNavigation).WithMany(p => p.CarModelUserModifs)
                .HasForeignKey(d => d.IdCarModelUser)
                .OnDelete(DeleteBehavior.ClientSetNull)
                .HasConstraintName("FK_CarModelUserModifs_CarModelUser");

            entity.HasOne(d => d.IdModificationNavigation).WithMany(p => p.CarModelUserModifs)
                .HasForeignKey(d => d.IdModification)
                .OnDelete(DeleteBehavior.ClientSetNull)
                .HasConstraintName("FK_CarModelUserModifs_Modifications");
        });

        modelBuilder.Entity<MeetUpLocation>(entity =>
        {
            entity.HasKey(e => e.IdMeetUpLocation).HasName("PK__MeetUpLo__BE909CE7B221417A");

            entity.ToTable("MeetUpLocation");

            entity.Property(e => e.IdMeetUpLocation).HasColumnName("idMeetUpLocation");
            entity.Property(e => e.City)
                .HasMaxLength(200)
                .HasColumnName("city");
            entity.Property(e => e.Date)
                .HasPrecision(0)
                .HasColumnName("date");
            entity.Property(e => e.Description).HasColumnName("description");
            entity.Property(e => e.Latitude).HasColumnName("latitude");
            entity.Property(e => e.Longitude).HasColumnName("longitude");
        });

        modelBuilder.Entity<Message>(entity =>
        {
            entity.HasKey(e => e.IdMessage).HasName("PK__Message__8D0E911D100BBA6A");

            entity.ToTable("Message");

            entity.Property(e => e.IdMessage).HasColumnName("idMessage");
            entity.Property(e => e.IdMessageType).HasColumnName("idMessageType");
            entity.Property(e => e.ImageMessage)
                .HasMaxLength(256)
                .HasColumnName("imageMessage");
            entity.Property(e => e.MessageText).HasColumnName("messageText");
            entity.Property(e => e.UserId).HasColumnName("userId");

            entity.HasOne(d => d.IdMessageTypeNavigation).WithMany(p => p.Messages)
                .HasForeignKey(d => d.IdMessageType)
                .HasConstraintName("FK_Message_MessageType");

            entity.HasOne(d => d.User).WithMany(p => p.Messages)
                .HasForeignKey(d => d.UserId)
                .HasConstraintName("FK_Message_User");
        });

        modelBuilder.Entity<MessageType>(entity =>
        {
            entity.HasKey(e => e.IdMessageType).HasName("PK__MessageT__CDD365C46276F73D");

            entity.ToTable("MessageType");

            entity.Property(e => e.IdMessageType).HasColumnName("idMessageType");
            entity.Property(e => e.MessageTypeName)
                .HasMaxLength(150)
                .HasColumnName("messageTypeName");
        });

        modelBuilder.Entity<Modification>(entity =>
        {
            entity.HasKey(e => e.IdModification).HasName("PK__Modifica__97B300E9D49E1CC7");

            entity.Property(e => e.IdModification).HasColumnName("idModification");
            entity.Property(e => e.ModName)
                .HasMaxLength(200)
                .HasColumnName("modName");
        });

        modelBuilder.Entity<Response>(entity =>
        {
            entity.HasKey(e => e.IdResponse).HasName("PK__Response__E6CAF69BB6647D61");

            entity.ToTable("Response");

            entity.Property(e => e.IdResponse).HasColumnName("idResponse");
            entity.Property(e => e.IdMessage).HasColumnName("idMessage");
            entity.Property(e => e.ImageResponse)
                .HasMaxLength(256)
                .HasColumnName("imageResponse");
            entity.Property(e => e.TextResponse).HasColumnName("textResponse");
            entity.Property(e => e.UserId).HasColumnName("userId");

            entity.HasOne(d => d.IdMessageNavigation).WithMany(p => p.Responses)
                .HasForeignKey(d => d.IdMessage)
                .HasConstraintName("FK_Response_Message");

            entity.HasOne(d => d.User).WithMany(p => p.Responses)
                .HasForeignKey(d => d.UserId)
                .OnDelete(DeleteBehavior.ClientSetNull)
                .HasConstraintName("FK_Response_User");
        });

        modelBuilder.Entity<User>(entity =>
        {
            entity.HasKey(e => e.UserId).HasName("PK__User__CB9A1CFF6E68D8AF");

            entity.ToTable("User");

            entity.Property(e => e.UserId).HasColumnName("userId");
            entity.Property(e => e.ImagePath)
                .HasMaxLength(256)
                .HasColumnName("imagePath");
            entity.Property(e => e.ModDescription)
                .HasMaxLength(256)
                .HasColumnName("modDescription");
            entity.Property(e => e.UserLastName)
                .HasMaxLength(50)
                .HasColumnName("userLastName");
            entity.Property(e => e.UserName)
                .HasMaxLength(50)
                .HasColumnName("userName");
            entity.Property(e => e.UserNickName)
                .HasMaxLength(50)
                .HasColumnName("userNickName");
            entity.Property(e => e.UserPassHash).HasColumnName("userPassHash");
        });

        OnModelCreatingPartial(modelBuilder);
    }

    

    partial void OnModelCreatingPartial(ModelBuilder modelBuilder);
}
