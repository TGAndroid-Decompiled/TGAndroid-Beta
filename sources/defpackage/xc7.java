package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xc7 implements Runnable {
    public final byte a;
    public final zg7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public xc7(zg7 zg7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                zg7Var.D(j, tL_error.text);
                es7.f(zg7Var.currentAccount).k(337, Long.valueOf(j));
                return;
            default:
                zg7Var.D(j, tL_error.text);
                zg7Var.l1.remove(Long.valueOf(j));
                return;
        }
    }
}
