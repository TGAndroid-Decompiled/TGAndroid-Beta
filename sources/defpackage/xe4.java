package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xe4 implements RequestDelegate {
    public final byte a;
    public final mf4 b;

    public xe4(mf4 mf4Var, byte b) {
        this.a = b;
        this.b = mf4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mf4 mf4Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mf4 mf4Var2 = mf4Var;
                        switch (b2) {
                            case 0:
                                mf4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ls2.u(null, 2131750699, e31.b0(mf4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                mf4Var2.f0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                mf4Var.getClass();
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mf4 mf4Var2 = mf4Var;
                        switch (b2) {
                            case 0:
                                mf4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ls2.u(null, 2131750699, e31.b0(mf4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                mf4Var2.f0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
