package defpackage;

import java.util.Collections;
public final class xj0 implements Runnable {
    public final byte a;
    public final ck0 b;

    public xj0(ck0 ck0Var, byte b) {
        this.a = b;
        this.b = ck0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ck0 ck0Var = this.b;
        switch (b) {
            case 0:
                ck0Var.getClass();
                try {
                    ck0Var.o(Collections.singletonList(ck0.k), new yj0(ck0Var, (byte) 0));
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                ck0Var.q();
                return;
        }
    }
}
