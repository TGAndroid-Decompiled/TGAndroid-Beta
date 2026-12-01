package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xxa implements RequestDelegate {
    public final byte a;
    public final wza b;

    public xxa(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        wza wzaVar2 = wzaVar;
                        switch (b2) {
                            case 0:
                                hwa hwaVar = wzaVar2.o3;
                                wzaVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(wzaVar2.a).j4(paymentForm.users, false);
                                    wzaVar2.m3 = paymentForm;
                                    gl.r(hwaVar);
                                    gl.d3(hwaVar);
                                    return;
                                }
                                h31 Z = wzaVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                wzaVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(wzaVar2.a).j4(paymentForm2.users, false);
                                    wzaVar2.m3 = paymentForm2;
                                    wzaVar2.Z1();
                                    return;
                                }
                                h31 Z2 = wzaVar2.j().Z(tL_error2);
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
                        wza wzaVar2 = wzaVar;
                        switch (b2) {
                            case 0:
                                hwa hwaVar = wzaVar2.o3;
                                wzaVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(wzaVar2.a).j4(paymentForm.users, false);
                                    wzaVar2.m3 = paymentForm;
                                    gl.r(hwaVar);
                                    gl.d3(hwaVar);
                                    return;
                                }
                                h31 Z = wzaVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                wzaVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(wzaVar2.a).j4(paymentForm2.users, false);
                                    wzaVar2.m3 = paymentForm2;
                                    wzaVar2.Z1();
                                    return;
                                }
                                h31 Z2 = wzaVar2.j().Z(tL_error2);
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
