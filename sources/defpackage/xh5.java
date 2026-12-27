package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
public final class xh5 {
    public final oo9 a;
    public final wh5 b;
    public final zh5 c;
    public final yh5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public to9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final vh5 v;
    public final lb5 w;

    public xh5(oo9 oo9Var, wh5 wh5Var, zh5 zh5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = Integer.MIN_VALUE;
        this.u = new int[2];
        this.v = new vh5(this, (byte) 0);
        this.w = new lb5(this, (byte) 8);
        this.a = oo9Var;
        this.b = wh5Var;
        this.c = zh5Var;
        this.d = new yh5(oo9Var, this);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh5.b(float, float):boolean");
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
                this.b.N(i, z);
            }
        }
    }

    public final void d() {
        int i;
        zh5 zh5Var = this.c;
        if (zh5Var.G > 0.0f) {
            i = zh5Var.w;
        } else {
            i = zh5Var.v;
        }
        if (i > this.g) {
            this.g = i;
            j();
        } else if (!this.h) {
            oo9 oo9Var = this.a;
            int[] iArr = this.m;
            if (zh5Var.h(oo9Var.getHeight(), iArr)) {
                int childCount = oo9Var.getChildCount();
                int i2 = Integer.MAX_VALUE;
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < childCount; i4++) {
                    int c = this.b.c(oo9Var.getChildAt(i4));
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
        zh5 zh5Var = this.c;
        o(false, zh5Var.d[i2]);
        this.e = (byte) 3;
        this.g = this.j;
        if (zh5Var.c(0) == this.j) {
            i = 0;
        } else {
            i = 1;
        }
        float a = zh5Var.a(i);
        oo9 oo9Var = this.a;
        int[] iArr = this.m;
        if (zh5Var.h(oo9Var.getHeight(), iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            zh5Var.l(i, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, Integer.MIN_VALUE);
        }
        oo9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            yh5 yh5Var = this.d;
            if (yh5Var.e == 2) {
                yh5Var.e = (byte) 3;
                yh5Var.g = -1;
                yh5Var.f = -1;
            }
            zh5 zh5Var = this.c;
            this.j = zh5Var.j(zh5Var.B);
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
            oo9 oo9Var = this.a;
            if (!z) {
                this.p = true;
                oo9Var.postOnAnimation(this.w);
            }
            oo9Var.invalidate();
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
            this.b.N(i, z);
        }
    }

    public final void j() {
        this.h = true;
        zh5 zh5Var = this.c;
        int[] iArr = this.m;
        int i = 0;
        if (zh5Var.h(this.a.getHeight(), iArr)) {
            int i2 = (iArr[0] + iArr[1]) / 2;
            if (zh5Var.G > 0.0f) {
                i = 1;
            }
            float[] fArr = this.l;
            zh5Var.l(i, i2, fArr);
            a(zh5Var.a(i), fArr[1], this.g, i2);
            return;
        }
        a(zh5.i(zh5Var.a(0), zh5Var.a(1), zh5Var.G), 0.0f, this.g, Integer.MIN_VALUE);
    }

    public final void k() {
        Object obj;
        int m;
        int i;
        int i2;
        int i3;
        if (!this.o) {
            zh5 zh5Var = this.c;
            int i4 = Integer.MIN_VALUE;
            if (zh5Var.v >= 0) {
                if (zh5Var.G < 0.5f) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                int c = zh5Var.c(i2);
                if (i2 == 0) {
                    i3 = zh5Var.A;
                } else {
                    i3 = 0;
                }
                int k = zh5Var.k(c, (Math.max(0, (int) Math.floor((zh5Var.s - zh5Var.a(i2)) / zh5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((zh5Var.r - zh5Var.H) / zh5Var.E)) - i3)));
                if (zh5Var.j) {
                    if (k == 0) {
                        i4 = -1;
                    } else {
                        k--;
                    }
                }
                ?? r6 = zh5Var.k;
                if (k < r6) {
                    i4 = (-3) - k;
                } else {
                    int i5 = k - (r6 == true ? 1 : 0);
                    if (i5 >= 0 && i5 < zh5Var.l) {
                        i4 = i5;
                    }
                }
            }
            this.s = i4;
            if (i4 >= 0) {
                obj = this.b.i(i4);
            } else {
                obj = null;
            }
            this.t = obj;
            int i6 = this.s;
            for (int i7 = 0; i7 <= 1; i7++) {
                int c2 = zh5Var.c(i7);
                if (zh5Var.v < 0) {
                    m = -1;
                } else {
                    m = zh5Var.m(c2, i6);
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
        zh5 zh5Var = this.c;
        float log = (float) Math.log(zh5Var.B);
        float log2 = (float) Math.log(zh5Var.d[i]);
        float abs = Math.abs(log2 - log);
        if (abs < 0.002f) {
            e();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k = ofFloat;
        ofFloat.setDuration(Math.min(280.0f, (abs * 300.0f) + 160.0f));
        this.k.setInterpolator(new DecelerateInterpolator(1.5f));
        this.k.addUpdateListener(new d12(this, log, log2, (byte) 5));
        this.k.addListener(new jo4(this, (byte) 7));
        this.k.start();
    }

    public final void m() {
        to9 to9Var = this.n;
        if (to9Var != null) {
            to9Var.a.unregisterObserver(this.v);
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
            zh5 zh5Var = this.c;
            boolean z = zh5Var.j;
            boolean z2 = zh5Var.k;
            int i2 = zh5Var.m;
            wh5 wh5Var = this.b;
            wh5Var.G(zh5Var);
            if (zh5Var.l > 0 && zh5Var.j == z && zh5Var.k == z2 && zh5Var.m == i2) {
                int i3 = this.s;
                if (i3 >= 0) {
                    Object obj = this.t;
                    if (obj != null) {
                        i3 = wh5Var.E(obj);
                    } else {
                        i3 = Integer.MIN_VALUE;
                    }
                    if (i3 == Integer.MIN_VALUE) {
                        i3 = Math.min(this.s, zh5Var.l - 1);
                    }
                }
                int i4 = zh5Var.v;
                if (i4 >= 0) {
                    int i5 = zh5Var.w;
                    if (!zh5Var.o) {
                        int[] iArr = this.u;
                        if (iArr[0] >= 0 && iArr[1] >= 0) {
                            i = zh5Var.m(i4, i3);
                        } else {
                            i = -1;
                        }
                        if (i >= 0) {
                            int i6 = (i / i4) - iArr[0];
                            int m = (zh5Var.m(i5, i3) / i5) - iArr[1];
                            zh5Var.x -= zh5Var.n(i4) * i6;
                            zh5Var.y -= zh5Var.n(i5) * m;
                            zh5Var.z -= i6 - m;
                        }
                        float b = zh5Var.b(zh5Var.x, i4);
                        float b2 = zh5Var.b(zh5Var.y, i5);
                        if (b != zh5Var.x || b2 != zh5Var.y) {
                            zh5Var.x = b;
                            zh5Var.y = b2;
                            zh5Var.z = Math.round(((b - b2) * 2.0f) / (zh5Var.n(i5) + zh5Var.n(i4)));
                        }
                        if (zh5Var.t == i4) {
                            f = zh5Var.x;
                        } else {
                            f = zh5Var.y;
                        }
                        zh5Var.u = f;
                    }
                    zh5Var.o(zh5Var.B);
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
        this.b.s();
    }

    public xh5(i1b i1bVar, wh5 wh5Var, int[] iArr) {
        this(i1bVar, wh5Var, new zh5(iArr));
    }
}
