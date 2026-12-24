package defpackage;

import android.graphics.Paint;
public final class wja {
    public final Paint[] a = new Paint[vu8.G(3).length];
    public k0c b;
    public float c;
    public float d;
    public float e;
    public float f;

    public wja(k0c k0cVar) {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(5);
                i++;
            } else {
                this.b = k0cVar;
                return;
            }
        }
    }

    public final void a(Paint paint, float f) {
        uja M0 = p0c.M0(this.b);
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
        t55 t55Var = M0.e;
        tja i = M0.i(1);
        if (uja.d(i)) {
            t55Var.b(i.i);
            s55 s55Var = i.h;
            if (s55Var == null) {
                s55Var = t55.s;
            }
            t55Var.d = s55Var;
            M0.e.d(paint, f3, f5, f6, f7, f * i.k);
            return;
        }
        i.c.d(paint, f3, f5, f6, f7, f);
    }

    public final Paint b(float f, int i) {
        Paint paint = this.a[vu8.F(i)];
        uja M0 = p0c.M0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = bm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = bm.q.y;
        }
        M0.a(i, paint, f3, f4, this.e, this.f, f);
        return paint;
    }

    public final void c(float f, float f2, float f3, float f4) {
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }
}
