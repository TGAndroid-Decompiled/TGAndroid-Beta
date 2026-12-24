package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ym7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public ym7(pq7 pq7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.D(j, tL_error.text);
                j38.f(pq7Var.currentAccount).k(343, Long.valueOf(j));
                return;
            default:
                pq7Var.D(j, tL_error.text);
                pq7Var.q1.remove(Long.valueOf(j));
                return;
        }
    }
}
