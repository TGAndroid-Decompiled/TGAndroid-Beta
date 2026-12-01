package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class zha {
    public if9 a;
    public cf9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public qha h;
    public float i;
    public float j;
    public yha k;
    public vha l;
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

    public final void b(Canvas canvas, pra praVar, yha yhaVar) {
        Paint paint;
        Paint paint2;
        float width = (yhaVar.d / praVar.a) * canvas.getWidth();
        float height = (yhaVar.e / praVar.b) * canvas.getHeight();
        float M = gl.M(5.0f);
        boolean z = yhaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (yhaVar.d / praVar.a) * canvas.getWidth();
        float height2 = (yhaVar.e / praVar.b) * canvas.getHeight();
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
        qha qhaVar = this.h;
        if (qhaVar != null) {
            float f = qhaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - qhaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - qhaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                qha qhaVar2 = this.h;
                fArr[0] = cos + qhaVar2.b;
                fArr[1] = ((float) yo8.d(d, fArr[1], sin)) + qhaVar2.c;
            }
        }
    }

    public final void e() {
        qha qhaVar;
        if9 if9Var = this.a;
        if (if9Var != null && if9Var.getPainting() != null && (qhaVar = this.h) != null) {
            qhaVar.f = if9Var.getCurrentWeight();
            v18 painting = if9Var.getPainting();
            qha qhaVar2 = this.h;
            int currentColor = if9Var.getCurrentColor();
            if (qhaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new k95(painting, qhaVar2, currentColor, (byte) 21));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            hf9 hf9Var = if9Var.a;
            if (hf9Var != null) {
                hf9Var.n();
            }
            if9Var.e.z = true;
        }
    }
}
