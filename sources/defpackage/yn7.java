package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class yn7 implements ma4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public oa4 F;
    public xn7[] G;
    public long[][] H;
    public int I;
    public final dnb a;
    public final int b;
    public final boolean c;
    public final z58 d;
    public final z58 e;
    public final z58 f;
    public final z58 g;
    public final ArrayDeque h;
    public final d7a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public mh9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public z58 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public yn7(dnb dnbVar, int i) {
        boolean z;
        byte b;
        this.a = dnbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        au5 au5Var = cu5.b;
        this.m = mh9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new d7a();
        this.j = new ArrayList();
        this.g = new z58(16);
        this.h = new ArrayDeque();
        this.d = new z58(yod.a);
        this.e = new z58(6);
        this.f = new z58();
        this.s = -1;
        this.F = oa4.v;
        this.G = new xn7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.na4 r44, defpackage.e31 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yn7.b(na4, e31):int");
    }

    @Override
    public final boolean c(na4 na4Var) {
        mh9 mh9Var;
        ewa a = yqd.a(na4Var, false);
        if (a != null) {
            mh9Var = cu5.u(a);
        } else {
            au5 au5Var = cu5.b;
            mh9Var = mh9.e;
        }
        this.m = mh9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        xn7[] xn7VarArr;
        this.h.clear();
        this.q = 0;
        this.s = -1;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = false;
        this.B = false;
        this.C = 0;
        this.D = 0;
        this.k.clear();
        this.l.clear();
        if (j == 0) {
            if (this.n != 3) {
                this.n = (byte) 0;
                this.q = 0;
                return;
            }
            d7a d7aVar = this.i;
            d7aVar.a.clear();
            d7aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (xn7 xn7Var : this.G) {
            kac kacVar = xn7Var.b;
            int a = kacVar.a(j2);
            if (a == -1) {
                a = kacVar.b(j2);
            }
            xn7Var.g = a;
            sec secVar = xn7Var.d;
            if (secVar != null) {
                secVar.b = false;
                secVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(oa4 oa4Var) {
        if ((this.b & 16) == 0) {
            oa4Var = new hl4(oa4Var, this.a);
        }
        this.F = oa4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yn7.g(long):void");
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
