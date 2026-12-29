package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yj6 implements RequestDelegate {
    public final byte a;
    public final kk6 b;

    public yj6(kk6 kk6Var, byte b) {
        this.a = b;
        this.b = kk6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final kk6 kk6Var = this.b;
        switch (b) {
            case 0:
                kk6Var.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        psb psbVar = psb.boolFalse;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        kk6 kk6Var2 = kk6Var;
                        switch (b2) {
                            case 0:
                                kk6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    v41.e0(tL_error2);
                                    return;
                                } else if (mob.d(psbVar, tLObject2)) {
                                    mob.w(null, 2131743294, v41.b0(kk6Var2), null);
                                    return;
                                } else {
                                    kk6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    kk6Var2.b.b(false);
                                    v41.e0(tL_error2);
                                    return;
                                } else if (mob.d(psbVar, tLObject2)) {
                                    kk6Var2.b.b(false);
                                    mob.w(null, 2131743294, v41.b0(kk6Var2), null);
                                    return;
                                } else {
                                    kk6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        psb psbVar = psb.boolFalse;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        kk6 kk6Var2 = kk6Var;
                        switch (b2) {
                            case 0:
                                kk6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    v41.e0(tL_error2);
                                    return;
                                } else if (mob.d(psbVar, tLObject2)) {
                                    mob.w(null, 2131743294, v41.b0(kk6Var2), null);
                                    return;
                                } else {
                                    kk6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    kk6Var2.b.b(false);
                                    v41.e0(tL_error2);
                                    return;
                                } else if (mob.d(psbVar, tLObject2)) {
                                    kk6Var2.b.b(false);
                                    mob.w(null, 2131743294, v41.b0(kk6Var2), null);
                                    return;
                                } else {
                                    kk6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
