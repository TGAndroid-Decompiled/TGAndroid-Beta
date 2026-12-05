package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wza implements Runnable {
    public final byte a;
    public final d2b b;
    public final TLRPC.TL_payments_paymentResult c;

    public wza(d2b d2bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                kh7.s1(d2bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                kh7.s1(d2bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
