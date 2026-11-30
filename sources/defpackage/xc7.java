package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xc7 implements Runnable {
    public final byte a;
    public final qe7 b;
    public final TLRPC.TL_error c;

    public xc7(qe7 qe7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = qe7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        qe7 qe7Var = this.b;
        switch (b) {
            case 0:
                qe7Var.b(tL_error);
                return;
            default:
                qe7Var.b(tL_error);
                return;
        }
    }
}
