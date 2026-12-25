package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wv1 implements Runnable {
    public final byte a;
    public final qh7 b;

    public wv1(epa epaVar, qh7 qh7Var) {
        this.a = (byte) 2;
        this.b = qh7Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                qh7Var.q = false;
                return;
            case 1:
                jmc.f(qh7Var);
                return;
            case 2:
                if (qh7Var != null && (message = qh7Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                i70 i70Var = (i70) d7c.Y4.remove(qh7Var);
                if (i70Var != null) {
                    i70Var.i = null;
                    return;
                }
                return;
            default:
                v28.f(qh7Var.K1).k(118, qh7Var);
                return;
        }
    }

    public wv1(qh7 qh7Var, byte b) {
        this.a = b;
        this.b = qh7Var;
    }
}
