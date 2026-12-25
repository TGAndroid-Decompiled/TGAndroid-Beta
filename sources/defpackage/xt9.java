package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class xt9 implements r28 {
    public final int a;
    public final long b;
    public final qfb c;
    public final ot9 d;
    public pe5 e;
    public final st9 f = new st9(this, (byte) 6);
    public tt9 h;
    public boolean n;

    public xt9(int i, long j) {
        this.a = i;
        this.b = j;
        qfb qfbVar = new qfb(i, 0L, false);
        this.c = qfbVar;
        qfbVar.p = j;
        ot9 ot9Var = new ot9(i, j, new bi7(this, (byte) 29));
        ot9Var.y = true;
        this.d = ot9Var;
    }

    public final void a() {
        if (this.n) {
            return;
        }
        v28.f(this.a).b(this, v28.M3);
        this.c.a();
        this.d.q(false);
        if (cq7.w1(this.a).r4.B0.f) {
            pe5 D = c.F(this.a).D();
            this.e = D;
            st9 st9Var = this.f;
            ArrayList arrayList = D.d;
            if (!arrayList.contains(st9Var)) {
                arrayList.add(st9Var);
            }
            this.e.f();
        }
        this.n = true;
    }

    public final void b() {
        if (!this.n) {
            return;
        }
        v28.f(this.a).n(this, v28.M3);
        this.c.f();
        this.d.i();
        pe5 pe5Var = this.e;
        if (pe5Var != null) {
            pe5Var.d.remove(this.f);
            this.e = null;
        }
        this.n = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tt9 tt9Var;
        if (i == v28.M3 && objArr[1] == this.c && (tt9Var = this.h) != null) {
            tt9Var.run();
        }
    }
}
