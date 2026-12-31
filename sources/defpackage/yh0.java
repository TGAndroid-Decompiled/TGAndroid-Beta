package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class yh0 implements s25 {
    public final aue a;
    public q25 b = new Object();
    public r25 c = new wii((byte) 14);
    public p25 d = new fz((byte) 12);
    public Executor e = mq3.a;
    public int f = -1;
    public int g = -1;

    public yh0(int i, boolean z) {
        this.a = new aue(i, z);
    }

    public ypa a(int i, int i2) {
        return new ypa(i, i2);
    }

    @Override
    public final void b() {
        this.c.k();
    }

    @Override
    public void c(m25 m25Var, t25 t25Var, long j) {
        try {
            int i = this.f;
            int i2 = t25Var.c;
            int i3 = t25Var.d;
            aue aueVar = this.a;
            if (i != i2 || this.g != i3 || !((hy5) aueVar.e()).hasNext()) {
                int i4 = t25Var.c;
                this.f = i4;
                this.g = i3;
                ypa a = a(i4, i3);
                aueVar.c(m25Var, a.a, a.b);
            }
            t25 f = aueVar.f();
            wng.n(f.b, f.c, f.d);
            if (i()) {
                wng.f();
            }
            h(t25Var.a, j);
            this.b.E(t25Var);
            this.c.F(f, j);
        } catch (kmf | v25 e) {
            this.e.execute(new e20(this, e, (byte) 8));
        }
    }

    @Override
    public void d(t25 t25Var) {
        aue aueVar = this.a;
        ArrayDeque arrayDeque = aueVar.b;
        if (!arrayDeque.contains(t25Var)) {
            return;
        }
        a7i.q(arrayDeque.contains(t25Var));
        arrayDeque.remove(t25Var);
        aueVar.a.add(t25Var);
        this.b.C();
    }

    @Override
    public final void e(Executor executor, ye3 ye3Var) {
        this.e = executor;
        this.d = ye3Var;
    }

    @Override
    public final void f(f17 f17Var) {
        this.c = f17Var;
    }

    @Override
    public void flush() {
        aue aueVar = this.a;
        ArrayDeque arrayDeque = aueVar.a;
        ArrayDeque arrayDeque2 = aueVar.b;
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        this.b.t0();
        for (int i = 0; i < aueVar.c; i++) {
            this.b.C();
        }
    }

    @Override
    public final void g(q25 q25Var) {
        this.b = q25Var;
        for (int i = 0; i < this.a.d(); i++) {
            q25Var.C();
        }
    }

    public abstract void h(int i, long j);

    public boolean i() {
        return true;
    }
}
