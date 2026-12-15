package defpackage;

import android.text.Layout;
public final class zgc {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public jvb r;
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

    public final void a(zgc zgcVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (zgcVar != null) {
            if (!this.c && zgcVar.c) {
                this.b = zgcVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = zgcVar.h;
            }
            if (this.i == -1) {
                this.i = zgcVar.i;
            }
            if (this.a == null && (str = zgcVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = zgcVar.f;
            }
            if (this.g == -1) {
                this.g = zgcVar.g;
            }
            if (this.n == -1) {
                this.n = zgcVar.n;
            }
            if (this.o == null && (alignment2 = zgcVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = zgcVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = zgcVar.q;
            }
            if (this.j == -1) {
                this.j = zgcVar.j;
                this.k = zgcVar.k;
            }
            if (this.r == null) {
                this.r = zgcVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = zgcVar.s;
            }
            if (this.t == null) {
                this.t = zgcVar.t;
            }
            if (this.u == null) {
                this.u = zgcVar.u;
            }
            if (this.v == null) {
                this.v = zgcVar.v;
            }
            if (!this.e && zgcVar.e) {
                this.d = zgcVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = zgcVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
