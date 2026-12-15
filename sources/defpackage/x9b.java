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
public final class x9b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public ncc l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public x9b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new w9b(this));
        }
        int M = bm.M(10.0f);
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
        paint.setColor(gyb.p1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            ncc nccVar = new ncc(i2);
            this.l = nccVar;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < nccVar.b; i5++) {
                ncc.d((float[]) nccVar.d, i5, 0.0f, 0.0f, width, height);
            }
            this.m = t4.a(createBitmap);
            return;
        }
        this.l = null;
        this.m = null;
    }

    public final void a(Canvas canvas, int i) {
        b(canvas, i, 1.0f);
    }

    public final void b(Canvas canvas, int i, float f) {
        if (!bf6.e(131072)) {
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
                w9b w9bVar = (w9b) arrayList.get(i3);
                float f3 = w9bVar.i * w9bVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                ncc nccVar = this.l;
                float f6 = w9bVar.a;
                float f7 = w9bVar.b;
                ncc.d((float[]) nccVar.c, i3, f6 - f4, f7 - f5, f6 + f4, f7 + f5);
                this.l.s(i3, hp2.o(i, (int) (Utilities.l(w9bVar.h * f) * 255.0f)));
            }
            t4.c(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                w9b w9bVar2 = (w9b) arrayList.get(i4);
                float f8 = w9bVar2.h * f;
                x9b x9bVar = w9bVar2.j;
                Paint paint = x9bVar.f;
                Rect rect = x9bVar.g;
                Bitmap bitmap2 = x9bVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) ds1.i((bitmap2.getWidth() / f2) * w9bVar2.i, w9bVar2.e, f8, w9bVar2.a), (int) ds1.i((bitmap2.getHeight() / f2) * w9bVar2.i, w9bVar2.e, f8, w9bVar2.b), (int) o40.y((bitmap2.getWidth() / f2) * w9bVar2.i, w9bVar2.e, f8, w9bVar2.a), (int) o40.y((bitmap2.getHeight() / f9) * w9bVar2.i, w9bVar2.e, f8, w9bVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(w9b w9bVar, long j, boolean z) {
        long j2;
        w9bVar.f = j;
        sed sedVar = Utilities.c;
        w9bVar.g = bm.X1(sedVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            w9bVar.f -= Utilities.l(sedVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        w9bVar.a = bm.U1(rectF.left, rectF.right, sedVar.nextFloat());
        w9bVar.b = bm.U1(rectF.top, rectF.bottom, sedVar.nextFloat());
        if (this.a == 0) {
            w9bVar.c = bm.M(bm.U1(-7.0f, -18.0f, sedVar.nextFloat()));
            w9bVar.d = bm.M(bm.U1(-2.0f, 2.0f, sedVar.nextFloat()));
        } else {
            w9bVar.c = rectF.centerX() - w9bVar.a;
            w9bVar.d = rectF.centerY() - w9bVar.b;
            float f = w9bVar.c;
            float f2 = w9bVar.d;
            float M = bm.M(bm.U1(1.0f, 4.0f, sedVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            w9bVar.c *= M;
            w9bVar.d *= M;
        }
        w9bVar.i = bm.U1(0.4f, 1.0f, sedVar.nextFloat());
        w9bVar.e = bm.U1(0.8f, 1.2f, sedVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (bf6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                w9b w9bVar = (w9b) arrayList.get(i);
                long j = w9bVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - w9bVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(w9bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                w9bVar.a = (w9bVar.c * min) + w9bVar.a;
                w9bVar.b = (w9bVar.d * min) + w9bVar.b;
                float f2 = 4.0f * f;
                w9bVar.h = f2 - (f * f2);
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
                    w9b w9bVar = (w9b) arrayList.get(i);
                    if (!this.c.contains((int) w9bVar.a, (int) w9bVar.b)) {
                        c(w9bVar, currentTimeMillis, this.k);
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
