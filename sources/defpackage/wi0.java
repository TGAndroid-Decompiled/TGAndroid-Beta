package defpackage;

import java.util.Collections;
public final class wi0 implements Runnable {
    public final byte a;
    public final bj0 b;

    public wi0(bj0 bj0Var, byte b) {
        this.a = b;
        this.b = bj0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bj0 bj0Var = this.b;
        switch (b) {
            case 0:
                bj0Var.getClass();
                try {
                    bj0Var.o(Collections.singletonList(bj0.k), new xi0(bj0Var, (byte) 0));
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            default:
                bj0Var.q();
                return;
        }
    }
}
