package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xdb implements Runnable {
    public final byte a;
    public final afb b;
    public final TLRPC.TL_payments_paymentResult c;

    public xdb(afb afbVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = afbVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        afb afbVar = this.b;
        switch (b) {
            case 0:
                ep7.s1(afbVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                ep7.s1(afbVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                ep7.s1(afbVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                ep7.s1(afbVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                ep7.s1(afbVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
