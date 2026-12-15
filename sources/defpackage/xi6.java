package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xi6 implements RequestDelegate {
    public final byte a;
    public final kj6 b;

    public xi6(kj6 kj6Var, byte b) {
        this.a = b;
        this.b = kj6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final kj6 kj6Var = this.b;
        switch (b) {
            case 0:
                kj6Var.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        kj6 kj6Var2 = kj6Var;
                        switch (b2) {
                            case 0:
                                kj6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    c4c.x(null, 2131743437, m41.b0(kj6Var2), null);
                                    return;
                                } else {
                                    kj6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    kj6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    kj6Var2.b.b(false);
                                    c4c.x(null, 2131743437, m41.b0(kj6Var2), null);
                                    return;
                                } else {
                                    kj6Var2.finishFragment();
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
                        kj6 kj6Var2 = kj6Var;
                        switch (b2) {
                            case 0:
                                kj6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    c4c.x(null, 2131743437, m41.b0(kj6Var2), null);
                                    return;
                                } else {
                                    kj6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    kj6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    kj6Var2.b.b(false);
                                    c4c.x(null, 2131743437, m41.b0(kj6Var2), null);
                                    return;
                                } else {
                                    kj6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
