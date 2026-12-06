package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class zw9 implements Runnable {
    public final byte a;
    public final fx9 b;

    public zw9(fx9 fx9Var, byte b) {
        this.a = b;
        this.b = fx9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fx9 fx9Var = this.b;
        switch (b) {
            case 0:
                uy9 uy9Var = fx9Var.V;
                if (uy9Var != null && fx9Var.X) {
                    fx9Var.X = false;
                    b11 b11Var = uy9Var.e;
                    Objects.requireNonNull(b11Var);
                    uy9Var.b.post(new k01(b11Var, (byte) 7));
                    return;
                } else if (!fx9Var.w && fx9Var.P != null && uy9Var == null) {
                    fx9Var.V = new uy9(fx9Var.e, fx9Var.f, fx9Var.k(), new ex9(fx9Var));
                    vy9 vy9Var = new vy9();
                    fx9Var.W = vy9Var;
                    cx9 cx9Var = fx9Var.Q;
                    if (cx9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = vy9Var.a;
                        if (!copyOnWriteArrayList.contains(cx9Var)) {
                            copyOnWriteArrayList.add(cx9Var);
                        }
                    }
                    fx9Var.V.l(fx9Var.W, null);
                    uy9 uy9Var2 = fx9Var.V;
                    float f = fx9Var.H;
                    uy9Var2.getClass();
                    uy9Var2.b.post(new au(uy9Var2, f, (byte) 5));
                    fx9Var.V.k(a.o());
                    uy9 uy9Var3 = fx9Var.V;
                    uy9Var3.getClass();
                    uy9Var3.b.post(new jx9(uy9Var3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                fx9Var.C(true);
                return;
            default:
                fx9Var.C(true);
                return;
        }
    }
}
