package com.example.seminar04;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

// entitatea room: fiecare obiect Bratara devine un rand in tabela "bratari"
@Entity(tableName = "bratari")
public class Bratara implements Parcelable{
    @PrimaryKey(autoGenerate = true)
    private long id;
    private String marca;
    private boolean arePietre;
    private String marime;
    private float rating;
    private String material;
    private boolean ajustabila;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public boolean getArePietre() {
        return arePietre;
    }

    public String getMarime() {
        return marime;
    }

    public float getRating() {
        return rating;
    }

    public String getMaterial() {
        return material;
    }

    public boolean isAjustabila() {
        return ajustabila;
    }

    // constructorul folosit de room si de aplicatie (id-ul e setat separat prin setId)
    public Bratara(String marca, boolean arePietre, String marime, String material, float rating, boolean ajustabila) {
        this.marca = marca;
        this.arePietre = arePietre;
        this.marime = marime;
        this.rating = rating;
        this.material = material;
        this.ajustabila = ajustabila;
    }

    @Ignore
    protected Bratara(Parcel in) {
        id = in.readLong();
        marca = in.readString();
        arePietre = in.readByte() != 0;
        marime = in.readString();
        rating = in.readFloat();
        material = in.readString();
        ajustabila = in.readByte() != 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(id);
        dest.writeString(marca);
        dest.writeByte((byte) (arePietre ? 1 : 0));
        dest.writeString(marime);
        dest.writeFloat(rating);
        dest.writeString(material);
        dest.writeByte((byte) (ajustabila ? 1 : 0));
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Bratara> CREATOR = new Creator<Bratara>() {
        @Override
        public Bratara createFromParcel(Parcel in) {
            return new Bratara(in);
        }

        @Override
        public Bratara[] newArray(int size) {
            return new Bratara[size];
        }
    };

    @Override
    public String toString() {
        return "Bratara{" +
                "Id: " + id +
                ", Marca: '" + marca + '\'' +
                ", Pietre: " + (arePietre ? "Da" : "Nu") +
                ", Marime: '" + marime + '\'' +
                ", Rating: " + rating +
                ", Material: '" + material + '\'' +
                ", Ajustabila: " + (ajustabila ? "Da" : "Nu") +
                '}';
    }

}
