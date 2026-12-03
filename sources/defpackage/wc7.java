package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wc7 implements Runnable {
    public final byte a;
    public final yg7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public wc7(yg7 yg7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                yg7Var.D(j, tL_error.text);
                ds7.f(yg7Var.currentAccount).k(337, Long.valueOf(j));
                return;
            default:
                yg7Var.D(j, tL_error.text);
                yg7Var.l1.remove(Long.valueOf(j));
                return;
        }
    }
}
