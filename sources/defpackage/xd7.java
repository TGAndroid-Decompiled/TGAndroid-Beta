package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xd7 implements Runnable {
    public final byte a;
    public final qh7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public xd7(qh7 qh7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                qh7Var.D(j, tL_error.text);
                yt7.f(qh7Var.currentAccount).k(339, Long.valueOf(j));
                return;
            default:
                qh7Var.D(j, tL_error.text);
                qh7Var.n1.remove(Long.valueOf(j));
                return;
        }
    }
}
