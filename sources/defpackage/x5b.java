package defpackage;

import org.telegram.tgnet.TLRPC;
public final class x5b implements Runnable {
    public final byte a;
    public final a7b b;
    public final TLRPC.TL_payments_paymentResult c;

    public x5b(a7b a7bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = a7bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        a7b a7bVar = this.b;
        switch (b) {
            case 0:
                ij7.s1(a7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                ij7.s1(a7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                ij7.s1(a7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                ij7.s1(a7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                ij7.s1(a7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
