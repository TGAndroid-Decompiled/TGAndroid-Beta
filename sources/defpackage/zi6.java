package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zi6 implements RequestDelegate {
    public final byte a;
    public final mj6 b;

    public zi6(mj6 mj6Var, byte b) {
        this.a = b;
        this.b = mj6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mj6 mj6Var = this.b;
        switch (b) {
            case 0:
                mj6Var.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mj6 mj6Var2 = mj6Var;
                        switch (b2) {
                            case 0:
                                mj6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    j4c.x(null, 2131743437, m41.b0(mj6Var2), null);
                                    return;
                                } else {
                                    mj6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    mj6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    mj6Var2.b.b(false);
                                    j4c.x(null, 2131743437, m41.b0(mj6Var2), null);
                                    return;
                                } else {
                                    mj6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mj6 mj6Var2 = mj6Var;
                        switch (b2) {
                            case 0:
                                mj6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    j4c.x(null, 2131743437, m41.b0(mj6Var2), null);
                                    return;
                                } else {
                                    mj6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    mj6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    mj6Var2.b.b(false);
                                    j4c.x(null, 2131743437, m41.b0(mj6Var2), null);
                                    return;
                                } else {
                                    mj6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
