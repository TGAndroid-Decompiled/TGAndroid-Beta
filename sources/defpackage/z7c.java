package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class z7c {
    public boolean A;
    public te9 B;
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
    public te9 m;
    public te9 n;
    public te9 o;
    public int p;
    public te9 q;
    public te9 r;
    public int s;
    public int t;
    public int u;
    public te9 v;
    public y7c w;
    public boolean x;
    public te9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public z7c() {
        is5 is5Var = ks5.b;
        te9 te9Var = te9.e;
        this.m = te9Var;
        this.n = te9Var;
        this.o = te9Var;
        this.p = 0;
        this.q = te9Var;
        this.r = te9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = te9Var;
        this.w = y7c.d;
        this.x = false;
        this.y = te9Var;
        this.z = 0;
        this.A = true;
        this.B = te9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static te9 e(String[] strArr) {
        hs5 p = ks5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(hic.U(str));
        }
        return p.f();
    }

    public void a(x7c x7cVar) {
        this.H.put(x7cVar.a, x7cVar);
    }

    public a8c b() {
        return new a8c(this);
    }

    public z7c c() {
        this.H.clear();
        return this;
    }

    public final void d(a8c a8cVar) {
        this.a = a8cVar.a;
        this.b = a8cVar.b;
        this.c = a8cVar.c;
        this.d = a8cVar.d;
        this.e = a8cVar.e;
        this.f = a8cVar.f;
        this.g = a8cVar.g;
        this.h = a8cVar.h;
        this.i = a8cVar.i;
        this.j = a8cVar.j;
        this.k = a8cVar.k;
        this.l = a8cVar.l;
        this.n = a8cVar.n;
        this.m = a8cVar.m;
        this.o = a8cVar.o;
        this.p = a8cVar.p;
        this.q = a8cVar.q;
        this.s = a8cVar.s;
        this.r = a8cVar.r;
        this.t = a8cVar.t;
        this.u = a8cVar.u;
        this.v = a8cVar.v;
        this.w = a8cVar.w;
        this.x = a8cVar.x;
        this.y = a8cVar.y;
        this.z = a8cVar.A;
        this.A = a8cVar.B;
        this.B = a8cVar.z;
        this.C = a8cVar.C;
        this.D = a8cVar.D;
        this.E = a8cVar.E;
        this.F = a8cVar.F;
        this.G = a8cVar.G;
        this.I = new HashSet(a8cVar.I);
        this.H = new HashMap(a8cVar.H);
    }
}
