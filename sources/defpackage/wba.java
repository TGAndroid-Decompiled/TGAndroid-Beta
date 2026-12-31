package defpackage;
public final class wba implements sy {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final qq4 d;
    public final qq4 e;
    public boolean f;
    public boolean g;
    public final yba h;

    public wba(yba ybaVar, long j) {
        boolean z;
        boolean z2;
        this.h = ybaVar;
        this.a = j;
        boolean z3 = false;
        if (!ybaVar.y && !ybaVar.b.contains(1)) {
            z = false;
        } else {
            z = true;
        }
        this.b = z;
        if (!ybaVar.z && !ybaVar.b.contains(2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.c = z2;
        a7i.q((z || z2) ? true : z3);
        pq4 pq4Var = new pq4();
        pq4Var.s = rj7.n("audio/raw");
        this.d = new qq4(pq4Var);
        pq4 pq4Var2 = new pq4();
        pq4Var2.s = rj7.n("audio/raw");
        pq4Var2.O = 44100;
        pq4Var2.M = 2;
        pq4Var2.P = 2;
        this.e = new qq4(pq4Var2);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wba.a():void");
    }

    @Override
    public final int b(d50 d50Var) {
        boolean z;
        boolean z2 = true;
        if (this.b && !this.f) {
            z = true;
        } else {
            z = false;
        }
        if (!this.c || this.g) {
            z2 = false;
        }
        if (z) {
            if (z2) {
                d50Var.a = 0;
                return 2;
            }
        } else if (!z2) {
            d50Var.a = 99;
            return 2;
        }
        d50Var.a = 50;
        return 2;
    }

    @Override
    public final zr5 e() {
        return be9.h;
    }

    @Override
    public final void start() {
        int i;
        long j = this.a;
        yba ybaVar = this.h;
        ybaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        if (z2 && z) {
            i = 2;
        } else {
            i = 1;
        }
        ybaVar.c(i);
        if (z2) {
            ybaVar.g(2, this.d);
        }
        if (z) {
            ybaVar.g(2, yba.B);
        }
        a();
    }

    @Override
    public final void release() {
    }
}
