// Mint Weather modifications, copyright 2026 microzjs. LGPL-3.0-or-later.
package org.breezyweather.remoteviews;
import android.graphics.*;
public final class MintWidgetIcons {
    public static Bitmap icon(String code, boolean daylight){
        Bitmap b=Bitmap.createBitmap(180,180,Bitmap.Config.ARGB_8888);Canvas canvas=new Canvas(b);Paint p=new Paint(3);
        if(code.equals("clear")||code.equals("partly_cloudy")){p.setShader(new RadialGradient(99,53,49,new int[]{Color.rgb(255,239,174),Color.rgb(255,184,65)},null,Shader.TileMode.CLAMP));canvas.drawCircle(110,65,39,p);p.setShader(null);if(!daylight){p.setColor(Color.rgb(226,239,251));canvas.drawCircle(110,65,39,p);p.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));canvas.drawCircle(127,48,34,p);p.setXfermode(null);}if(code.equals("clear"))return b;}
        Path cloud=new Path();cloud.moveTo(42,117);cloud.cubicTo(10,117,10,76,40,71);cloud.cubicTo(42,25,105,22,119,64);cloud.cubicTo(155,56,174,83,156,105);cloud.cubicTo(151,115,140,117,128,117);cloud.close();
        p.setShader(new LinearGradient(40,38,112,125,new int[]{Color.rgb(255,255,255),Color.rgb(237,244,249),Color.rgb(171,190,207)},new float[]{0f,.54f,1f},Shader.TileMode.CLAMP));canvas.drawPath(cloud,p);p.setShader(null);
        if(code.contains("rain")||code.contains("thunder")||code.equals("sleet")){for(int j=0;j<3;j++){float x=48+j*39,y=133+(j%2)*13;Path drop=new Path();drop.moveTo(x+4,y-8);drop.cubicTo(x-5,y-1,x-10,y+7,x-4,y+12);drop.cubicTo(x+4,y+18,x+11,y+10,x+4,y-8);p.setShader(new LinearGradient(x-6,y,x+6,y+14,Color.rgb(137,236,250),Color.rgb(32,160,222),Shader.TileMode.CLAMP));canvas.drawPath(drop,p);p.setShader(null);}}
        if(code.equals("snow")||code.equals("hail")){p.setColor(Color.WHITE);for(int j=0;j<3;j++)canvas.drawCircle(50+j*35,143,5,p);}
        if(code.equals("fog")||code.equals("haze")||code.equals("wind")){p.setColor(Color.rgb(203,215,224));p.setStrokeWidth(6);p.setStrokeCap(Paint.Cap.ROUND);canvas.drawLine(40,135,145,135,p);canvas.drawLine(55,150,130,150,p);}
        return b;
    }
}
