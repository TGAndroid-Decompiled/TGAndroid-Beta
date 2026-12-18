package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
public final class zg5 {
    public final bn9 a;
    public final yg5 b;
    public final bh5 c;
    public final ah5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public gn9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final xg5 v;
    public final ff5 w;

    public zg5(bn9 bn9Var, yg5 yg5Var, bh5 bh5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = Integer.MIN_VALUE;
        this.u = new int[2];
        this.v = new xg5(this, (byte) 0);
        this.w = new ff5(this, (byte) 2);
        this.a = bn9Var;
        this.b = yg5Var;
        this.c = bh5Var;
        this.d = new ah5(bn9Var, this);
    }

    public final void a(float f, float f2, int i, int i2) {
        this.r = true;
        try {
            this.b.v(f, f2, i, i2);
        } finally {
            this.r = false;
        }
    }

    public final boolean b(float r12, float r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zg5.b(float, float):boolean");
    }

    public final void c() {
        if (this.e != 0) {
            f();
            if (this.e == 3) {
                boolean z = false;
                this.e = (byte) 0;
                this.h = false;
                m();
                int i = this.j;
                if (i != this.f) {
                    z = true;
                }
                this.b.R(i, z);
            }
        }
    }

    public final void d() {
        int i;
        bh5 bh5Var = this.c;
        if (bh5Var.G > 0.0f) {
            i = bh5Var.w;
        } else {
            i = bh5Var.v;
        }
        if (i > this.g) {
            this.g = i;
            j();
        } else if (!this.h) {
            bn9 bn9Var = this.a;
            int[] iArr = this.m;
            if (bh5Var.h(bn9Var.getHeight(), iArr)) {
                int childCount = bn9Var.getChildCount();
                int i2 = Integer.MAX_VALUE;
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < childCount; i4++) {
                    int c = this.b.c(bn9Var.getChildAt(i4));
                    if (c >= 0) {
                        i2 = Math.min(i2, c);
                        i3 = Math.max(i3, c);
                    }
                }
                if (i2 > iArr[0] || i3 < iArr[1]) {
                    j();
                }
            }
        }
    }

    public final void e() {
        int i;
        int i2 = this.j;
        bh5 bh5Var = this.c;
        o(false, bh5Var.d[i2]);
        this.e = (byte) 3;
        this.g = this.j;
        if (bh5Var.c(0) == this.j) {
            i = 0;
        } else {
            i = 1;
        }
        float a = bh5Var.a(i);
        bn9 bn9Var = this.a;
        int[] iArr = this.m;
        if (bh5Var.h(bn9Var.getHeight(), iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            bh5Var.l(i, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, Integer.MIN_VALUE);
        }
        bn9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            ah5 ah5Var = this.d;
            if (ah5Var.e == 2) {
                ah5Var.e = (byte) 3;
                ah5Var.g = -1;
                ah5Var.f = -1;
            }
            bh5 bh5Var = this.c;
            this.j = bh5Var.j(bh5Var.B);
            this.e = (byte) 2;
            b = 2;
        }
        if (b == 2) {
            ValueAnimator valueAnimator = this.k;
            if (valueAnimator != null) {
                this.k = null;
                valueAnimator.cancel();
            }
            e();
        }
    }

    public final boolean g() {
        if (this.e != 0) {
            return true;
        }
        return false;
    }

    public final void h() {
        if (!this.r && this.e != 0) {
            this.o = true;
            boolean z = this.p;
            bn9 bn9Var = this.a;
            if (!z) {
                this.p = true;
                bn9Var.postOnAnimation(this.w);
            }
            bn9Var.invalidate();
        }
    }

    public final void i() {
        boolean z = false;
        this.h = false;
        if (this.e == 3) {
            this.e = (byte) 0;
            m();
            int i = this.j;
            if (i != this.f) {
                z = true;
            }
            this.b.R(i, z);
        }
    }

    public final void j() {
        this.h = true;
        bh5 bh5Var = this.c;
        int[] iArr = this.m;
        int i = 0;
        if (bh5Var.h(this.a.getHeight(), iArr)) {
            int i2 = (iArr[0] + iArr[1]) / 2;
            if (bh5Var.G > 0.0f) {
                i = 1;
            }
            float[] fArr = this.l;
            bh5Var.l(i, i2, fArr);
            a(bh5Var.a(i), fArr[1], this.g, i2);
            return;
        }
        a(bh5.i(bh5Var.a(0), bh5Var.a(1), bh5Var.G), 0.0f, this.g, Integer.MIN_VALUE);
    }

    public final void k() {
        Object obj;
        int m;
        int i;
        int i2;
        int i3;
        if (!this.o) {
            bh5 bh5Var = this.c;
            int i4 = Integer.MIN_VALUE;
            if (bh5Var.v >= 0) {
                if (bh5Var.G < 0.5f) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                int c = bh5Var.c(i2);
                if (i2 == 0) {
                    i3 = bh5Var.A;
                } else {
                    i3 = 0;
                }
                int k = bh5Var.k(c, (Math.max(0, (int) Math.floor((bh5Var.s - bh5Var.a(i2)) / bh5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((bh5Var.r - bh5Var.H) / bh5Var.E)) - i3)));
                if (bh5Var.j) {
                    if (k == 0) {
                        i4 = -1;
                    } else {
                        k--;
                    }
                }
                ?? r6 = bh5Var.k;
                if (k < r6) {
                    i4 = (-3) - k;
                } else {
                    int i5 = k - (r6 == true ? 1 : 0);
                    if (i5 >= 0 && i5 < bh5Var.l) {
                        i4 = i5;
                    }
                }
            }
            this.s = i4;
            if (i4 >= 0) {
                obj = this.b.k(i4);
            } else {
                obj = null;
            }
            this.t = obj;
            int i6 = this.s;
            for (int i7 = 0; i7 <= 1; i7++) {
                int c2 = bh5Var.c(i7);
                if (bh5Var.v < 0) {
                    m = -1;
                } else {
                    m = bh5Var.m(c2, i6);
                }
                if (m < 0) {
                    i = -1;
                } else {
                    i = m / c2;
                }
                this.u[i7] = i;
            }
        }
    }

    public final void l(int i) {
        this.e = (byte) 2;
        this.j = i;
        bh5 bh5Var = this.c;
        float log = (float) Math.log(bh5Var.B);
        float log2 = (float) Math.log(bh5Var.d[i]);
        float abs = Math.abs(log2 - log);
        if (abs < 0.002f) {
            e();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k = ofFloat;
        ofFloat.setDuration(Math.min(280.0f, (abs * 300.0f) + 160.0f));
        this.k.setInterpolator(new DecelerateInterpolator(1.5f));
        this.k.addUpdateListener(new m02(this, log, log2, (byte) 5));
        this.k.addListener(new g15(this, (byte) 5));
        this.k.start();
    }

    public final void m() {
        gn9 gn9Var = this.n;
        if (gn9Var != null) {
            gn9Var.a.unregisterObserver(this.v);
            this.n = null;
        }
        this.a.removeCallbacks(this.w);
        this.q = false;
        this.p = false;
        this.o = false;
        this.s = Integer.MIN_VALUE;
        this.t = null;
    }

    public final void n() {
        int i;
        float f;
        if (this.o && this.e != 0) {
            this.o = false;
            bh5 bh5Var = this.c;
            boolean z = bh5Var.j;
            boolean z2 = bh5Var.k;
            int i2 = bh5Var.m;
            yg5 yg5Var = this.b;
            yg5Var.M(bh5Var);
            if (bh5Var.l > 0 && bh5Var.j == z && bh5Var.k == z2 && bh5Var.m == i2) {
                int i3 = this.s;
                if (i3 >= 0) {
                    Object obj = this.t;
                    if (obj != null) {
                        i3 = yg5Var.K(obj);
                    } else {
                        i3 = Integer.MIN_VALUE;
                    }
                    if (i3 == Integer.MIN_VALUE) {
                        i3 = Math.min(this.s, bh5Var.l - 1);
                    }
                }
                int i4 = bh5Var.v;
                if (i4 >= 0) {
                    int i5 = bh5Var.w;
                    if (!bh5Var.o) {
                        int[] iArr = this.u;
                        if (iArr[0] >= 0 && iArr[1] >= 0) {
                            i = bh5Var.m(i4, i3);
                        } else {
                            i = -1;
                        }
                        if (i >= 0) {
                            int i6 = (i / i4) - iArr[0];
                            int m = (bh5Var.m(i5, i3) / i5) - iArr[1];
                            bh5Var.x -= bh5Var.n(i4) * i6;
                            bh5Var.y -= bh5Var.n(i5) * m;
                            bh5Var.z -= i6 - m;
                        }
                        float b = bh5Var.b(bh5Var.x, i4);
                        float b2 = bh5Var.b(bh5Var.y, i5);
                        if (b != bh5Var.x || b2 != bh5Var.y) {
                            bh5Var.x = b;
                            bh5Var.y = b2;
                            bh5Var.z = Math.round(((b - b2) * 2.0f) / (bh5Var.n(i5) + bh5Var.n(i4)));
                        }
                        if (bh5Var.t == i4) {
                            f = bh5Var.x;
                        } else {
                            f = bh5Var.y;
                        }
                        bh5Var.u = f;
                    }
                    bh5Var.o(bh5Var.B);
                }
                k();
                return;
            }
            this.q = true;
        }
    }

    public final void o(boolean z, float f) {
        n();
        this.c.o(f);
        k();
        if (z) {
            d();
        }
        this.a.invalidate();
        this.b.t();
    }

    public zg5(c0b c0bVar, yg5 yg5Var, int[] iArr) {
        this(c0bVar, yg5Var, new bh5(iArr));
    }
}
