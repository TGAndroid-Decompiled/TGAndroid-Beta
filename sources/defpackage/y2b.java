package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class y2b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public mo6 l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public y2b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new x2b(this));
        }
        int M = pm.M(10.0f);
        Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
        this.d = createBitmap;
        Path path = new Path();
        float f = M >> 1;
        int i4 = (int) (0.85f * f);
        path.moveTo(0.0f, f);
        float f2 = i4;
        path.lineTo(f2, f2);
        path.lineTo(f, 0.0f);
        float f3 = M - i4;
        path.lineTo(f3, f2);
        float f4 = M;
        path.lineTo(f4, f);
        path.lineTo(f3, f3);
        path.lineTo(f, f4);
        path.lineTo(f2, f3);
        path.lineTo(0.0f, f);
        path.close();
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColor(ave.q1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            mo6 mo6Var = new mo6(i2, (byte) 3);
            this.l = mo6Var;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < mo6Var.b; i5++) {
                mo6.b(0.0f, 0.0f, width, height, i5, (float[]) mo6Var.d);
            }
            this.m = v4.b(createBitmap);
            return;
        }
        this.l = null;
        this.m = null;
    }

    public final void a(Canvas canvas, int i) {
        b(canvas, i, 1.0f);
    }

    public final void b(Canvas canvas, int i, float f) {
        if (!a3i.e(131072)) {
            return;
        }
        int i2 = this.j;
        ArrayList arrayList = this.b;
        int min = Math.min(i2, arrayList.size());
        float f2 = 2.0f;
        if (this.l != null) {
            Bitmap bitmap = this.d;
            float width = bitmap.getWidth();
            float height = bitmap.getHeight();
            for (int i3 = 0; i3 < min; i3++) {
                x2b x2bVar = (x2b) arrayList.get(i3);
                float f3 = x2bVar.i * x2bVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                mo6 mo6Var = this.l;
                float f6 = x2bVar.a;
                float f7 = x2bVar.b;
                mo6.b(f6 - f4, f7 - f5, f4 + f6, f5 + f7, i3, (float[]) mo6Var.c);
                this.l.A(i3, en2.p(i, (int) (Utilities.l(x2bVar.h * f) * 255.0f)));
            }
            v4.c(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                x2b x2bVar2 = (x2b) arrayList.get(i4);
                float f8 = x2bVar2.h * f;
                y2b y2bVar = x2bVar2.j;
                Paint paint = y2bVar.f;
                Rect rect = y2bVar.g;
                Bitmap bitmap2 = y2bVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) vp1.f((bitmap2.getWidth() / f2) * x2bVar2.i, x2bVar2.e, f8, x2bVar2.a), (int) vp1.f((bitmap2.getHeight() / f2) * x2bVar2.i, x2bVar2.e, f8, x2bVar2.b), (int) c50.y((bitmap2.getWidth() / f2) * x2bVar2.i, x2bVar2.e, f8, x2bVar2.a), (int) c50.y((bitmap2.getHeight() / f9) * x2bVar2.i, x2bVar2.e, f8, x2bVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, y2bVar.f);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(x2b x2bVar, long j, boolean z) {
        long j2;
        x2bVar.f = j;
        rcg rcgVar = Utilities.c;
        x2bVar.g = pm.Y1(rcgVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            x2bVar.f -= Utilities.l(rcgVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        x2bVar.a = pm.V1(rectF.left, rectF.right, rcgVar.nextFloat());
        x2bVar.b = pm.V1(rectF.top, rectF.bottom, rcgVar.nextFloat());
        if (this.a == 0) {
            x2bVar.c = pm.M(pm.V1(-7.0f, -18.0f, rcgVar.nextFloat()));
            x2bVar.d = pm.M(pm.V1(-2.0f, 2.0f, rcgVar.nextFloat()));
        } else {
            x2bVar.c = rectF.centerX() - x2bVar.a;
            x2bVar.d = rectF.centerY() - x2bVar.b;
            float f = x2bVar.c;
            float f2 = x2bVar.d;
            float M = pm.M(pm.V1(1.0f, 4.0f, rcgVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            x2bVar.c *= M;
            x2bVar.d *= M;
        }
        x2bVar.i = pm.V1(0.4f, 1.0f, rcgVar.nextFloat());
        x2bVar.e = pm.V1(0.8f, 1.2f, rcgVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (a3i.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                x2b x2bVar = (x2b) arrayList.get(i);
                long j = x2bVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - x2bVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(x2bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                x2bVar.a = (x2bVar.c * min) + x2bVar.a;
                x2bVar.b = (x2bVar.d * min) + x2bVar.b;
                float f2 = 4.0f * f;
                x2bVar.h = f2 - (f * f2);
                i++;
            }
            this.o = currentTimeMillis;
            long j2 = this.n;
            if (j2 == 0 || j2 - currentTimeMillis >= 66) {
                this.n = currentTimeMillis;
                return true;
            }
        }
        return false;
    }

    public final void e() {
        if (this.a == 2) {
            long currentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.b;
                if (i < arrayList.size()) {
                    x2b x2bVar = (x2b) arrayList.get(i);
                    if (!this.c.contains((int) x2bVar.a, (int) x2bVar.b)) {
                        c(x2bVar, currentTimeMillis, this.k);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void f(int i, int i2, int i3, int i4) {
        this.c.set(i, i2, i3, i4);
        e();
    }

    public final void g(RectF rectF) {
        this.c.set(rectF);
        e();
    }
}
