package defpackage;

import org.telegram.tgnet.TLRPC;
public final class x1b implements Runnable {
    public final byte a;
    public final b3b b;
    public final TLRPC.TL_payments_paymentResult c;

    public x1b(b3b b3bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = b3bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        b3b b3bVar = this.b;
        switch (b) {
            case 0:
                yg7.s1(b3bVar.a).X3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                yg7.s1(b3bVar.a).X3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                yg7.s1(b3bVar.a).X3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                yg7.s1(b3bVar.a).X3(tL_payments_paymentResult.updates, false);
                return;
            default:
                yg7.s1(b3bVar.a).X3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
