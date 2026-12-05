package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Random;
public final class z1d {
    public static final int[] f = {-16106272, -16754689, -14779393, -13326081, -10235137, -6559233};
    public final ArrayList a = new ArrayList();
    public final Random b = new Random();
    public final Paint c = new Paint(1);
    private final Path d;
    public long e;

    public z1d() {
        Path path = new Path();
        this.d = path;
        path.moveTo(0.0f, -1.0f);
        path.quadTo(0.12f, -0.12f, 1.0f, 0.0f);
        path.quadTo(0.12f, 0.12f, 0.0f, 1.0f);
        path.quadTo(-0.12f, 0.12f, -1.0f, 0.0f);
        path.quadTo(-0.12f, -0.12f, 0.0f, -1.0f);
        path.close();
    }

    public final y1d a(float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            this.e = SystemClock.uptimeMillis();
        }
        ?? obj = new Object();
        obj.l = 1.0f;
        obj.a = f2;
        obj.b = f3;
        double d = f4;
        obj.c = ((float) Math.cos(d)) * f5;
        obj.d = ((float) Math.sin(d)) * f5;
        obj.e = f6;
        obj.f = f7;
        obj.g = f8;
        obj.k = f[this.b.nextInt(6)];
        obj.h = e(0.0f, 90.0f);
        obj.i = e(-180.0f, 180.0f);
        arrayList.add(obj);
        return obj;
    }

    public final void b(float f2, float f3) {
        float f4 = pl.p;
        for (int i = 0; i < 28; i++) {
            a(f2, f3, e(0.0f, 6.2831855f), e(60.0f, 300.0f) * f4, e(2.5f, 6.0f) * f4, e(0.5f, 0.9f), 3.0f);
        }
    }

    public final void c(Canvas canvas) {
        long uptimeMillis = SystemClock.uptimeMillis();
        float min = Math.min(0.033f, ((float) (uptimeMillis - this.e)) / 1000.0f);
        this.e = uptimeMillis;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            y1d y1dVar = (y1d) arrayList.get(size);
            float f2 = y1dVar.j + min;
            y1dVar.j = f2;
            if (f2 >= 0.0f) {
                if (f2 >= y1dVar.f) {
                    arrayList.remove(size);
                } else {
                    float exp = (float) Math.exp((-y1dVar.g) * min);
                    float f3 = y1dVar.c * exp;
                    y1dVar.c = f3;
                    float f4 = y1dVar.d * exp;
                    y1dVar.d = f4;
                    y1dVar.a = (f3 * min) + y1dVar.a;
                    y1dVar.b = (f4 * min) + y1dVar.b;
                    y1dVar.h = (y1dVar.i * min) + y1dVar.h;
                    float f5 = y1dVar.j / y1dVar.f;
                    float i = zt2.i(f5, 0.35f, 0.65f, 1.0f, 0.0f);
                    float min2 = (1.0f - ((3.0f - (i * 2.0f)) * (i * i))) * Math.min(1.0f, 8.0f * f5) * y1dVar.l;
                    float B = wub.B(f5, 0.5f, 1.0f, y1dVar.e);
                    int save = canvas.save();
                    canvas.translate(y1dVar.a, y1dVar.b);
                    canvas.rotate(y1dVar.h);
                    canvas.scale(B, B);
                    int i2 = y1dVar.k;
                    Paint paint = this.c;
                    paint.setColor(i2);
                    paint.setAlpha(Math.round(20.4f * min2));
                    canvas.drawCircle(0.0f, 0.0f, 1.4f, paint);
                    paint.setAlpha(Math.round(min2 * 255.0f));
                    canvas.drawPath(this.d, paint);
                    canvas.restoreToCount(save);
                }
            }
        }
    }

    public final boolean d() {
        return !this.a.isEmpty();
    }

    public final float e(float f2, float f3) {
        return tg4.A(f3, f2, this.b.nextFloat(), f2);
    }

    public final void f() {
        float f2;
        this.a.clear();
        float f3 = pl.p;
        for (int i = 0; i < 48; i++) {
            int i2 = -1;
            while (i2 <= 1) {
                if (i2 < 0) {
                    f2 = 3.1415927f;
                } else {
                    f2 = 0.0f;
                }
                z1d z1dVar = this;
                y1d a = z1dVar.a(0.0f, (this.e(-3.0f, 3.0f) * f3) + 0.0f, this.e(-0.6f, 0.6f) + f2, this.e(150.0f, 310.0f) * f3, this.e(1.3f, 3.2f) * f3, this.e(0.65f, 1.05f), 1.8f);
                a.k = -6562049;
                a.l = z1dVar.e(0.3f, 1.0f);
                a.j = (-i) * 0.006f;
                i2 += 2;
                this = z1dVar;
            }
        }
    }

    public final void g(float f2, float f3) {
        float f4 = pl.p;
        a(f2, f3, e(0.0f, 6.2831855f), e(0.0f, 28.0f) * f4, e(1.5f, 3.5f) * f4, e(0.35f, 0.6f), 2.0f);
    }
}
