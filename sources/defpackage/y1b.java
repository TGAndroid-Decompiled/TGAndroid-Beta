package defpackage;

import org.telegram.tgnet.TLRPC;
public final class y1b implements Runnable {
    public final byte a;
    public final c3b b;
    public final TLRPC.TL_payments_paymentResult c;

    public y1b(c3b c3bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                zg7.s1(c3bVar.a).X3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                zg7.s1(c3bVar.a).X3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                zg7.s1(c3bVar.a).X3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                zg7.s1(c3bVar.a).X3(tL_payments_paymentResult.updates, false);
                return;
            default:
                zg7.s1(c3bVar.a).X3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
