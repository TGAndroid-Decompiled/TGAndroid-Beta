package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class xi0 implements n95 {
    public final oqd a;
    public l95 b = new ceh((byte) 14);
    public m95 c = new ihh((byte) 14);
    public k95 d = new yz((byte) 12);
    public Executor e = cv3.a;
    public int f = -1;
    public int g = -1;

    public xi0(int i, boolean z) {
        this.a = new oqd(i, z);
    }

    public w5b a(int i, int i2) {
        return new w5b(i, i2);
    }

    @Override
    public final void b() {
        this.c.h();
    }

    @Override
    public void c(h95 h95Var, o95 o95Var, long j) {
        try {
            int i = this.f;
            int i2 = o95Var.c;
            int i3 = o95Var.d;
            oqd oqdVar = this.a;
            if (i != i2 || this.g != i3 || !((j76) oqdVar.e()).hasNext()) {
                int i4 = o95Var.c;
                this.f = i4;
                this.g = i3;
                w5b a = a(i4, i3);
                oqdVar.c(h95Var, a.a, a.b);
            }
            o95 f = oqdVar.f();
            ylf.n(f.b, f.c, f.d);
            if (i()) {
                ylf.f();
            }
            h(o95Var.a, j);
            this.b.M(o95Var);
            this.c.H0(f, j);
        } catch (ake | q95 e) {
            this.e.execute(new y20(this, e, (byte) 8));
        }
    }

    @Override
    public void d(o95 o95Var) {
        oqd oqdVar = this.a;
        ArrayDeque arrayDeque = oqdVar.b;
        if (!arrayDeque.contains(o95Var)) {
            return;
        }
        i4h.q(arrayDeque.contains(o95Var));
        arrayDeque.remove(o95Var);
        oqdVar.a.add(o95Var);
        this.b.C();
    }

    @Override
    public final void e(Executor executor, jj3 jj3Var) {
        this.e = executor;
        this.d = jj3Var;
    }

    @Override
    public final void f(ta7 ta7Var) {
        this.c = ta7Var;
    }

    @Override
    public void flush() {
        oqd oqdVar = this.a;
        ArrayDeque arrayDeque = oqdVar.a;
        ArrayDeque arrayDeque2 = oqdVar.b;
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        this.b.N0();
        for (int i = 0; i < oqdVar.c; i++) {
            this.b.C();
        }
    }

    @Override
    public final void g(l95 l95Var) {
        this.b = l95Var;
        for (int i = 0; i < this.a.d(); i++) {
            l95Var.C();
        }
    }

    public abstract void h(int i, long j);

    public boolean i() {
        return true;
    }
}
