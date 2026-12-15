package defpackage;

import android.graphics.Paint;
public final class yha {
    public final Paint[] a = new Paint[dt8.G(3).length];
    public ayb b;
    public float c;
    public float d;
    public float e;
    public float f;

    public yha(ayb aybVar) {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(5);
                i++;
            } else {
                this.b = aybVar;
                return;
            }
        }
    }

    public final void a(Paint paint, float f) {
        wha L0 = eyb.L0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = bm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = bm.q.y;
        }
        float f5 = f4;
        float f6 = this.e;
        float f7 = this.f;
        i55 i55Var = L0.e;
        vha i = L0.i(1);
        if (wha.d(i)) {
            i55Var.c(i.i);
            h55 h55Var = i.h;
            if (h55Var == null) {
                h55Var = i55.x;
            }
            i55Var.d = h55Var;
            L0.e.t(paint, f3, f5, f6, f7, f * i.k);
            return;
        }
        i.c.t(paint, f3, f5, f6, f7, f);
    }

    public final Paint b(float f, int i) {
        Paint paint = this.a[dt8.F(i)];
        wha L0 = eyb.L0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = bm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = bm.q.y;
        }
        L0.a(i, paint, f3, f4, this.e, this.f, f);
        return paint;
    }

    public final void c(float f, float f2, float f3, float f4) {
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }
}
