package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ye4 implements RequestDelegate {
    public final byte a;
    public final nf4 b;

    public ye4(nf4 nf4Var, byte b) {
        this.a = b;
        this.b = nf4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nf4 nf4Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nf4 nf4Var2 = nf4Var;
                        switch (b2) {
                            case 0:
                                nf4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ht2.v(null, 2131750675, d41.b0(nf4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                nf4Var2.g0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                nf4Var.getClass();
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nf4 nf4Var2 = nf4Var;
                        switch (b2) {
                            case 0:
                                nf4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ht2.v(null, 2131750675, d41.b0(nf4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                nf4Var2.g0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
