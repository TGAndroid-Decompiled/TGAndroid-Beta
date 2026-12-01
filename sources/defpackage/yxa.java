package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yxa implements RequestDelegate {
    public final byte a;
    public final xza b;

    public yxa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final xza xzaVar = this.b;
        switch (b) {
            case 0:
                xzaVar.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        xza xzaVar2 = xzaVar;
                        switch (b2) {
                            case 0:
                                iwa iwaVar = xzaVar2.o3;
                                xzaVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(xzaVar2.a).j4(paymentForm.users, false);
                                    xzaVar2.m3 = paymentForm;
                                    gl.r(iwaVar);
                                    gl.d3(iwaVar);
                                    return;
                                }
                                h31 Z = xzaVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                xzaVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(xzaVar2.a).j4(paymentForm2.users, false);
                                    xzaVar2.m3 = paymentForm2;
                                    xzaVar2.Z1();
                                    return;
                                }
                                h31 Z2 = xzaVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        xza xzaVar2 = xzaVar;
                        switch (b2) {
                            case 0:
                                iwa iwaVar = xzaVar2.o3;
                                xzaVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(xzaVar2.a).j4(paymentForm.users, false);
                                    xzaVar2.m3 = paymentForm;
                                    gl.r(iwaVar);
                                    gl.d3(iwaVar);
                                    return;
                                }
                                h31 Z = xzaVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                xzaVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(xzaVar2.a).j4(paymentForm2.users, false);
                                    xzaVar2.m3 = paymentForm2;
                                    xzaVar2.Z1();
                                    return;
                                }
                                h31 Z2 = xzaVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
