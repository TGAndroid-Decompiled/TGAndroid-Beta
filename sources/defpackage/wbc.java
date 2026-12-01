package defpackage;

import android.text.Layout;
public final class wbc {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public kqb r;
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

    public final void a(wbc wbcVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (wbcVar != null) {
            if (!this.c && wbcVar.c) {
                this.b = wbcVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = wbcVar.h;
            }
            if (this.i == -1) {
                this.i = wbcVar.i;
            }
            if (this.a == null && (str = wbcVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = wbcVar.f;
            }
            if (this.g == -1) {
                this.g = wbcVar.g;
            }
            if (this.n == -1) {
                this.n = wbcVar.n;
            }
            if (this.o == null && (alignment2 = wbcVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = wbcVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = wbcVar.q;
            }
            if (this.j == -1) {
                this.j = wbcVar.j;
                this.k = wbcVar.k;
            }
            if (this.r == null) {
                this.r = wbcVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = wbcVar.s;
            }
            if (this.t == null) {
                this.t = wbcVar.t;
            }
            if (this.u == null) {
                this.u = wbcVar.u;
            }
            if (this.v == null) {
                this.v = wbcVar.v;
            }
            if (!this.e && wbcVar.e) {
                this.d = wbcVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = wbcVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
