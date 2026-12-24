package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class zmc {
    public boolean A;
    public zq9 B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public HashMap H;
    public HashSet I;
    public int e;
    public int f;
    public int g;
    public int h;
    public zq9 m;
    public zq9 n;
    public zq9 o;
    public int p;
    public zq9 q;
    public zq9 r;
    public int s;
    public int t;
    public int u;
    public zq9 v;
    public ymc w;
    public boolean x;
    public zq9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public zmc() {
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        this.m = zq9Var;
        this.n = zq9Var;
        this.o = zq9Var;
        this.p = 0;
        this.q = zq9Var;
        this.r = zq9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = zq9Var;
        this.w = ymc.d;
        this.x = false;
        this.y = zq9Var;
        this.z = 0;
        this.A = true;
        this.B = zq9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static zq9 e(String[] strArr) {
        z06 p = b16.p();
        for (String str : strArr) {
            str.getClass();
            p.c(ayc.Y(str));
        }
        return p.g();
    }

    public void a(xmc xmcVar) {
        this.H.put(xmcVar.a, xmcVar);
    }

    public anc b() {
        return new anc(this);
    }

    public zmc c() {
        this.H.clear();
        return this;
    }

    public final void d(anc ancVar) {
        this.a = ancVar.a;
        this.b = ancVar.b;
        this.c = ancVar.c;
        this.d = ancVar.d;
        this.e = ancVar.e;
        this.f = ancVar.f;
        this.g = ancVar.g;
        this.h = ancVar.h;
        this.i = ancVar.i;
        this.j = ancVar.j;
        this.k = ancVar.k;
        this.l = ancVar.l;
        this.n = ancVar.n;
        this.m = ancVar.m;
        this.o = ancVar.o;
        this.p = ancVar.p;
        this.q = ancVar.q;
        this.s = ancVar.s;
        this.r = ancVar.r;
        this.t = ancVar.t;
        this.u = ancVar.u;
        this.v = ancVar.v;
        this.w = ancVar.w;
        this.x = ancVar.x;
        this.y = ancVar.y;
        this.z = ancVar.A;
        this.A = ancVar.B;
        this.B = ancVar.z;
        this.C = ancVar.C;
        this.D = ancVar.D;
        this.E = ancVar.E;
        this.F = ancVar.F;
        this.G = ancVar.G;
        this.I = new HashSet(ancVar.I);
        this.H = new HashMap(ancVar.H);
    }
}
