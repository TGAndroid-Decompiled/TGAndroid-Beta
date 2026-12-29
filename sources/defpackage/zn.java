package defpackage;

import android.graphics.RectF;
public final class zn {
    public final String a;
    public final Class b;
    public final int c;
    public final int d;
    public final int e;
    public final RectF f;
    public final boolean g;
    public final float h;
    public final float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public long n;
    public long o;
    public long p;
    public xn[] q;
    public Object r;

    public zn(String str, Class cls, int i, int i2, int i3, RectF rectF, boolean z) {
        this.a = str;
        this.b = cls;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = rectF;
        this.g = z;
        float f = 0.0f + rectF.left;
        this.h = f;
        float f2 = rectF.top;
        this.i = f2;
        this.j = f;
        this.k = f2;
        this.l = 1.0f;
        this.m = 1.0f;
    }

    public final boolean a(long j) {
        if (this.q != null) {
            if (j >= this.p) {
                return false;
            }
            return true;
        }
        long j2 = this.o;
        if (j2 <= 0 || j >= this.n + j2) {
            return false;
        }
        return true;
    }

    public final boolean b(zn znVar) {
        String str = this.a;
        Class cls = this.b;
        if (cls == null && znVar.b == null) {
            return str.equals(znVar.a);
        }
        if (cls != znVar.b) {
            return false;
        }
        return str.equals(znVar.a);
    }

    public final float c(long j) {
        float f;
        float f2;
        if (this.q != null) {
            long j2 = this.p;
            long j3 = this.n;
            long j4 = j2 - j3;
            if (j4 <= 0) {
                return 1.0f;
            }
            if (j <= j3) {
                return 0.0f;
            }
            if (j >= j2) {
                return 1.0f;
            }
            f = (float) (j - j3);
            f2 = (float) j4;
        } else {
            long j5 = this.o;
            if (j5 <= 0) {
                return 1.0f;
            }
            long j6 = this.n;
            if (j <= j6) {
                return 0.0f;
            }
            if (j >= j6 + j5) {
                return 1.0f;
            }
            f = (float) (j - j6);
            f2 = (float) j5;
        }
        return f / f2;
    }
}
