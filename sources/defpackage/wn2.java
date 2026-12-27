package defpackage;

import java.util.ArrayList;
public final class wn2 extends raf {
    public final boolean l;
    public final ArrayList m;
    public final zvd n;
    public a67 o;
    public un2 p;
    public vn2 q;
    public long r;
    public long s;

    public wn2(x94 x94Var) {
        super((kj0) x94Var.d);
        this.o = new a67((z57) x94Var.e);
        this.l = x94Var.b;
        this.m = new ArrayList();
        this.n = new zvd();
    }

    @Override
    public final void A(awd awdVar) {
        if (this.q != null) {
            return;
        }
        C(awdVar);
    }

    public final void C(defpackage.awd r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wn2.C(awd):void");
    }

    @Override
    public final boolean a(l67 l67Var) {
        kj0 kj0Var = this.k;
        if (kj0Var.a(l67Var)) {
            if (!this.l && !kj0Var.i().e.equals(l67Var.e)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final c77 c(xc7 xc7Var, t63 t63Var, long j) {
        tn2 tn2Var = new tn2(this.k.c(xc7Var, t63Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(tn2Var);
        return tn2Var;
    }

    @Override
    public final void k() {
        vn2 vn2Var = this.q;
        if (vn2Var == null) {
            super.k();
            return;
        }
        throw vn2Var;
    }

    @Override
    public final void o(c77 c77Var) {
        ArrayList arrayList = this.m;
        i4h.q(arrayList.remove(c77Var));
        this.k.o(((tn2) c77Var).a);
        if (arrayList.isEmpty() && !this.o.e) {
            un2 un2Var = this.p;
            un2Var.getClass();
            C(un2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override
    public final void t(l67 l67Var) {
        un2 un2Var;
        un2 un2Var2;
        long j;
        boolean z = this.l;
        if (z) {
            a67 a67Var = this.o;
            this.o = l67Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (un2Var2 = this.p) != null && !this.o.e) {
                    long j2 = 0;
                    long j3 = un2Var2.e.m(0, this.n, 0L).k;
                    if (a67Var.f) {
                        j = -j3;
                    } else {
                        j = 0;
                    }
                    a67 a67Var2 = this.o;
                    if (a67Var2.f) {
                        j2 = j3;
                    }
                    long j4 = this.r;
                    long j5 = a67Var2.b;
                    long j6 = (((j + j2) + j5) - a67Var.b) + j4;
                    this.r = j6;
                    long j7 = a67Var2.d;
                    long j8 = Long.MIN_VALUE;
                    if (j7 != Long.MIN_VALUE) {
                        j8 = (j6 + j7) - j5;
                    }
                    this.s = j8;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((tn2) arrayList.get(i)).b(this.r, this.s);
                    }
                }
            }
        }
        un2 un2Var3 = this.p;
        super.t(l67Var);
        if (z && (un2Var = this.p) != null && un2Var == un2Var3) {
            C(un2Var.e);
        }
    }
}
