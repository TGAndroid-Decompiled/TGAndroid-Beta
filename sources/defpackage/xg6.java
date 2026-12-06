package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xg6 implements RequestDelegate {
    public final byte a;
    public final kh6 b;

    public xg6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                kh6Var.getClass();
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        kh6 kh6Var2 = kh6Var;
                        switch (b2) {
                            case 0:
                                kh6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    h41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    pvb.x(null, 2131743476, h41.b0(kh6Var2), null);
                                    return;
                                } else {
                                    kh6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    kh6Var2.b.b(false);
                                    h41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    kh6Var2.b.b(false);
                                    pvb.x(null, 2131743476, h41.b0(kh6Var2), null);
                                    return;
                                } else {
                                    kh6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        kh6 kh6Var2 = kh6Var;
                        switch (b2) {
                            case 0:
                                kh6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    h41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    pvb.x(null, 2131743476, h41.b0(kh6Var2), null);
                                    return;
                                } else {
                                    kh6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    kh6Var2.b.b(false);
                                    h41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    kh6Var2.b.b(false);
                                    pvb.x(null, 2131743476, h41.b0(kh6Var2), null);
                                    return;
                                } else {
                                    kh6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
