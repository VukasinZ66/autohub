package com.example.myapplication.view;

import android.content.Context;
import android.net.Uri;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class ImageUtills {

    public static byte[] getByteFromUri(Context context, Uri uri) throws IOException{
        InputStream inputStream = context.getContentResolver().openInputStream(uri);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        int nRead;
        byte[] data = new byte[1024];
        while ((nRead = inputStream.read(data,0, data.length))!=-1){
            byteArrayOutputStream.write(data,0,nRead);
        }

        byteArrayOutputStream.flush();

        return  byteArrayOutputStream.toByteArray();
    }
}
