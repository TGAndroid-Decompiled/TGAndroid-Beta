package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class zy9 implements Runnable {
    public final byte a;
    public final ez9 b;

    public zy9(ez9 ez9Var, byte b) {
        this.a = b;
        this.b = ez9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ez9 ez9Var = this.b;
        switch (b) {
            case 0:
                r0a r0aVar = ez9Var.V;
                if (r0aVar != null && ez9Var.X) {
                    ez9Var.X = false;
                    g11 g11Var = r0aVar.e;
                    Objects.requireNonNull(g11Var);
                    r0aVar.b.post(new p01(g11Var, (byte) 7));
                    return;
                } else if (!ez9Var.w && ez9Var.P != null && r0aVar == null) {
                    ez9Var.V = new r0a(ez9Var.e, ez9Var.f, ez9Var.k(), new dz9(ez9Var));
                    s0a s0aVar = new s0a();
                    ez9Var.W = s0aVar;
                    bz9 bz9Var = ez9Var.Q;
                    if (bz9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = s0aVar.a;
                        if (!copyOnWriteArrayList.contains(bz9Var)) {
                            copyOnWriteArrayList.add(bz9Var);
                        }
                    }
                    ez9Var.V.l(ez9Var.W, null);
                    r0a r0aVar2 = ez9Var.V;
                    float f = ez9Var.H;
                    r0aVar2.getClass();
                    r0aVar2.b.post(new gu(r0aVar2, f, (byte) 5));
                    ez9Var.V.k(a.o());
                    r0a r0aVar3 = ez9Var.V;
                    r0aVar3.getClass();
                    r0aVar3.b.post(new iz9(r0aVar3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                ez9Var.C(true);
                return;
            default:
                ez9Var.C(true);
                return;
        }
    }
}
