package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yg7 implements Runnable {
    public final byte a;
    public final pk7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public yg7(pk7 pk7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                pk7Var.D(j, tL_error.text);
                xw7.f(pk7Var.currentAccount).k(342, Long.valueOf(j));
                return;
            default:
                pk7Var.D(j, tL_error.text);
                pk7Var.n1.remove(Long.valueOf(j));
                return;
        }
    }
}
