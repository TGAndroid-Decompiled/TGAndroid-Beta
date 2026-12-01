package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yd7 implements Runnable {
    public final byte a;
    public final rf7 b;
    public final TLRPC.TL_error c;

    public yd7(rf7 rf7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = rf7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        rf7 rf7Var = this.b;
        switch (b) {
            case 0:
                rf7Var.b(tL_error);
                return;
            default:
                rf7Var.b(tL_error);
                return;
        }
    }
}
