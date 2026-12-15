package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class wy9 implements Runnable {
    public final byte a;
    public final bz9 b;

    public wy9(bz9 bz9Var, byte b) {
        this.a = b;
        this.b = bz9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bz9 bz9Var = this.b;
        switch (b) {
            case 0:
                o0a o0aVar = bz9Var.V;
                if (o0aVar != null && bz9Var.X) {
                    bz9Var.X = false;
                    g11 g11Var = o0aVar.e;
                    Objects.requireNonNull(g11Var);
                    o0aVar.b.post(new p01(g11Var, (byte) 7));
                    return;
                } else if (!bz9Var.w && bz9Var.P != null && o0aVar == null) {
                    bz9Var.V = new o0a(bz9Var.e, bz9Var.f, bz9Var.k(), new az9(bz9Var));
                    p0a p0aVar = new p0a();
                    bz9Var.W = p0aVar;
                    yy9 yy9Var = bz9Var.Q;
                    if (yy9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = p0aVar.a;
                        if (!copyOnWriteArrayList.contains(yy9Var)) {
                            copyOnWriteArrayList.add(yy9Var);
                        }
                    }
                    bz9Var.V.l(bz9Var.W, null);
                    o0a o0aVar2 = bz9Var.V;
                    float f = bz9Var.H;
                    o0aVar2.getClass();
                    o0aVar2.b.post(new gu(o0aVar2, f, (byte) 5));
                    bz9Var.V.k(a.o());
                    o0a o0aVar3 = bz9Var.V;
                    o0aVar3.getClass();
                    o0aVar3.b.post(new fz9(o0aVar3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                bz9Var.C(true);
                return;
            default:
                bz9Var.C(true);
                return;
        }
    }
}
