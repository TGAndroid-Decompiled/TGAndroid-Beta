package defpackage;

import android.text.Layout;
public final class zec {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public otb r;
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

    public final void a(zec zecVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (zecVar != null) {
            if (!this.c && zecVar.c) {
                this.b = zecVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = zecVar.h;
            }
            if (this.i == -1) {
                this.i = zecVar.i;
            }
            if (this.a == null && (str = zecVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = zecVar.f;
            }
            if (this.g == -1) {
                this.g = zecVar.g;
            }
            if (this.n == -1) {
                this.n = zecVar.n;
            }
            if (this.o == null && (alignment2 = zecVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = zecVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = zecVar.q;
            }
            if (this.j == -1) {
                this.j = zecVar.j;
                this.k = zecVar.k;
            }
            if (this.r == null) {
                this.r = zecVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = zecVar.s;
            }
            if (this.t == null) {
                this.t = zecVar.t;
            }
            if (this.u == null) {
                this.u = zecVar.u;
            }
            if (this.v == null) {
                this.v = zecVar.v;
            }
            if (!this.e && zecVar.e) {
                this.d = zecVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = zecVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
