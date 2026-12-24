package defpackage;

import org.telegram.tgnet.TLRPC;
public final class x7b implements Runnable {
    public final byte a;
    public final a9b b;
    public final TLRPC.TL_payments_paymentResult c;

    public x7b(a9b a9bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = a9bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        a9b a9bVar = this.b;
        switch (b) {
            case 0:
                pk7.u1(a9bVar.a).b4(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                pk7.u1(a9bVar.a).b4(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                pk7.u1(a9bVar.a).b4(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                pk7.u1(a9bVar.a).b4(tL_payments_paymentResult.updates, false);
                return;
            default:
                pk7.u1(a9bVar.a).b4(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
