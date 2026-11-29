package defpackage;

import java.util.Collections;
public final class yi0 implements Runnable {
    public final byte a;
    public final dj0 b;

    public yi0(dj0 dj0Var, byte b) {
        this.a = b;
        this.b = dj0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dj0 dj0Var = this.b;
        switch (b) {
            case 0:
                dj0Var.getClass();
                try {
                    dj0Var.o(Collections.singletonList(dj0.k), new zi0(dj0Var, (byte) 0));
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            default:
                dj0Var.q();
                return;
        }
    }
}
