package defpackage;

import android.text.Layout;
public final class xrc {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public p5c r;
    public String t;
    public String u;
    public String v;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(xrc xrcVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (xrcVar != null) {
            if (!this.c && xrcVar.c) {
                this.b = xrcVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = xrcVar.h;
            }
            if (this.i == -1) {
                this.i = xrcVar.i;
            }
            if (this.a == null && (str = xrcVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = xrcVar.f;
            }
            if (this.g == -1) {
                this.g = xrcVar.g;
            }
            if (this.n == -1) {
                this.n = xrcVar.n;
            }
            if (this.o == null && (alignment2 = xrcVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = xrcVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = xrcVar.q;
            }
            if (this.j == -1) {
                this.j = xrcVar.j;
                this.k = xrcVar.k;
            }
            if (this.r == null) {
                this.r = xrcVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = xrcVar.s;
            }
            if (this.t == null) {
                this.t = xrcVar.t;
            }
            if (this.u == null) {
                this.u = xrcVar.u;
            }
            if (this.v == null) {
                this.v = xrcVar.v;
            }
            if (!this.e && xrcVar.e) {
                this.d = xrcVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = xrcVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
