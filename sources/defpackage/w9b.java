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
public final class w9b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public fs6 l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public w9b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new v9b(this));
        }
        int M = nm.M(10.0f);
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
        paint.setColor(yle.q1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            fs6 fs6Var = new fs6(i2, (byte) 3);
            this.l = fs6Var;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < fs6Var.b; i5++) {
                fs6.b(0.0f, 0.0f, width, height, i5, (float[]) fs6Var.d);
            }
            this.m = t4.b(createBitmap);
            return;
        }
        this.l = null;
        this.m = null;
    }

    public final void a(Canvas canvas, int i) {
        b(canvas, i, 1.0f);
    }

    public final void b(Canvas canvas, int i, float f) {
        if (!tuh.e(131072)) {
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
                v9b v9bVar = (v9b) arrayList.get(i3);
                float f3 = v9bVar.i * v9bVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                fs6 fs6Var = this.l;
                float f6 = v9bVar.a;
                float f7 = v9bVar.b;
                fs6.b(f6 - f4, f7 - f5, f4 + f6, f5 + f7, i3, (float[]) fs6Var.c);
                this.l.x(i3, so2.p(i, (int) (Utilities.l(v9bVar.h * f) * 255.0f)));
            }
            t4.c(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                v9b v9bVar2 = (v9b) arrayList.get(i4);
                float f8 = v9bVar2.h * f;
                w9b w9bVar = v9bVar2.j;
                Paint paint = w9bVar.f;
                Rect rect = w9bVar.g;
                Bitmap bitmap2 = w9bVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) oq1.f((bitmap2.getWidth() / f2) * v9bVar2.i, v9bVar2.e, f8, v9bVar2.a), (int) oq1.f((bitmap2.getHeight() / f2) * v9bVar2.i, v9bVar2.e, f8, v9bVar2.b), (int) h50.y((bitmap2.getWidth() / f2) * v9bVar2.i, v9bVar2.e, f8, v9bVar2.a), (int) h50.y((bitmap2.getHeight() / f9) * v9bVar2.i, v9bVar2.e, f8, v9bVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, w9bVar.f);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(v9b v9bVar, long j, boolean z) {
        long j2;
        v9bVar.f = j;
        c5g c5gVar = Utilities.c;
        v9bVar.g = nm.Y1(c5gVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            v9bVar.f -= Utilities.l(c5gVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        v9bVar.a = nm.V1(rectF.left, rectF.right, c5gVar.nextFloat());
        v9bVar.b = nm.V1(rectF.top, rectF.bottom, c5gVar.nextFloat());
        if (this.a == 0) {
            v9bVar.c = nm.M(nm.V1(-7.0f, -18.0f, c5gVar.nextFloat()));
            v9bVar.d = nm.M(nm.V1(-2.0f, 2.0f, c5gVar.nextFloat()));
        } else {
            v9bVar.c = rectF.centerX() - v9bVar.a;
            v9bVar.d = rectF.centerY() - v9bVar.b;
            float f = v9bVar.c;
            float f2 = v9bVar.d;
            float M = nm.M(nm.V1(1.0f, 4.0f, c5gVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            v9bVar.c *= M;
            v9bVar.d *= M;
        }
        v9bVar.i = nm.V1(0.4f, 1.0f, c5gVar.nextFloat());
        v9bVar.e = nm.V1(0.8f, 1.2f, c5gVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (tuh.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                v9b v9bVar = (v9b) arrayList.get(i);
                long j = v9bVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - v9bVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(v9bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                v9bVar.a = (v9bVar.c * min) + v9bVar.a;
                v9bVar.b = (v9bVar.d * min) + v9bVar.b;
                float f2 = 4.0f * f;
                v9bVar.h = f2 - (f * f2);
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
                    v9b v9bVar = (v9b) arrayList.get(i);
                    if (!this.c.contains((int) v9bVar.a, (int) v9bVar.b)) {
                        c(v9bVar, currentTimeMillis, this.k);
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
