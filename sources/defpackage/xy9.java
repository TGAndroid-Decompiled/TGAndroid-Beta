package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class xy9 implements Runnable {
    public final byte a;
    public final cz9 b;

    public xy9(cz9 cz9Var, byte b) {
        this.a = b;
        this.b = cz9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cz9 cz9Var = this.b;
        switch (b) {
            case 0:
                p0a p0aVar = cz9Var.V;
                if (p0aVar != null && cz9Var.X) {
                    cz9Var.X = false;
                    g11 g11Var = p0aVar.e;
                    Objects.requireNonNull(g11Var);
                    p0aVar.b.post(new p01(g11Var, (byte) 7));
                    return;
                } else if (!cz9Var.w && cz9Var.P != null && p0aVar == null) {
                    cz9Var.V = new p0a(cz9Var.e, cz9Var.f, cz9Var.k(), new bz9(cz9Var));
                    q0a q0aVar = new q0a();
                    cz9Var.W = q0aVar;
                    zy9 zy9Var = cz9Var.Q;
                    if (zy9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = q0aVar.a;
                        if (!copyOnWriteArrayList.contains(zy9Var)) {
                            copyOnWriteArrayList.add(zy9Var);
                        }
                    }
                    cz9Var.V.l(cz9Var.W, null);
                    p0a p0aVar2 = cz9Var.V;
                    float f = cz9Var.H;
                    p0aVar2.getClass();
                    p0aVar2.b.post(new gu(p0aVar2, f, (byte) 5));
                    cz9Var.V.k(a.o());
                    p0a p0aVar3 = cz9Var.V;
                    p0aVar3.getClass();
                    p0aVar3.b.post(new gz9(p0aVar3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                cz9Var.C(true);
                return;
            default:
                cz9Var.C(true);
                return;
        }
    }
}
