package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class wha {
    public ff9 a;
    public ze9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public nha h;
    public float i;
    public float j;
    public vha k;
    public sha l;
    public ArrayList m;
    public ArrayList n;
    public Matrix o;
    public float[] p;

    public static float a(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = f5 - f3;
        float f8 = f6 - f4;
        float max = Math.max(Math.min((((f2 - f4) * f8) + ((f - f3) * f7)) / ((f8 * f8) + (f7 * f7)), 1.0f), 0.0f);
        float f9 = ((f7 * max) + f3) - f;
        float f10 = ((max * f8) + f4) - f2;
        return (float) Math.sqrt((f10 * f10) + (f9 * f9));
    }

    public final void b(Canvas canvas, mra mraVar, vha vhaVar) {
        Paint paint;
        Paint paint2;
        float width = (vhaVar.d / mraVar.a) * canvas.getWidth();
        float height = (vhaVar.e / mraVar.b) * canvas.getHeight();
        float M = gl.M(5.0f);
        boolean z = vhaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (vhaVar.d / mraVar.a) * canvas.getWidth();
        float height2 = (vhaVar.e / mraVar.b) * canvas.getHeight();
        float M2 = gl.M(5.0f);
        if (z) {
            paint2 = this.e;
        } else {
            paint2 = this.g;
        }
        canvas.drawCircle(width2, height2, M2, paint2);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        int i;
        float[] fArr = this.p;
        nha nhaVar = this.h;
        if (nhaVar != null) {
            float f = nhaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - nhaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - nhaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                nha nhaVar2 = this.h;
                fArr[0] = cos + nhaVar2.b;
                fArr[1] = ((float) vo8.d(d, fArr[1], sin)) + nhaVar2.c;
            }
        }
    }

    public final void e() {
        nha nhaVar;
        ff9 ff9Var = this.a;
        if (ff9Var != null && ff9Var.getPainting() != null && (nhaVar = this.h) != null) {
            nhaVar.f = ff9Var.getCurrentWeight();
            s18 painting = ff9Var.getPainting();
            nha nhaVar2 = this.h;
            int currentColor = ff9Var.getCurrentColor();
            if (nhaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new j95(painting, nhaVar2, currentColor, (byte) 21));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            ef9 ef9Var = ff9Var.a;
            if (ef9Var != null) {
                ef9Var.n();
            }
            ff9Var.e.z = true;
        }
    }
}
