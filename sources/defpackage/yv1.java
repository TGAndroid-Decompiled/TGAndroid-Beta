package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yv1 implements Runnable {
    public final byte a;
    public final fi7 b;

    public yv1(eqa eqaVar, fi7 fi7Var) {
        this.a = (byte) 2;
        this.b = fi7Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        fi7 fi7Var = this.b;
        switch (b) {
            case 0:
                fi7Var.q = false;
                return;
            case 1:
                rnc.f(fi7Var);
                return;
            case 2:
                if (fi7Var != null && (message = fi7Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                i70 i70Var = (i70) l8c.Y4.remove(fi7Var);
                if (i70Var != null) {
                    i70Var.i = null;
                    return;
                }
                return;
            default:
                j38.f(fi7Var.K1).k(118, fi7Var);
                return;
        }
    }

    public yv1(fi7 fi7Var, byte b) {
        this.a = b;
        this.b = fi7Var;
    }
}
