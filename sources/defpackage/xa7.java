package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xa7 implements Runnable {
    public final byte a;
    public final ye7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public xa7(ye7 ye7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                ye7Var.D(j, tL_error.text);
                op7.f(ye7Var.currentAccount).k(337, Long.valueOf(j));
                return;
            default:
                ye7Var.D(j, tL_error.text);
                ye7Var.l1.remove(Long.valueOf(j));
                return;
        }
    }
}
