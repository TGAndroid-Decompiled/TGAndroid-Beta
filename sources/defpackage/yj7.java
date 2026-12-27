package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yj7 implements RequestDelegate {
    public final byte a;
    public final gk7 b;

    public yj7(gk7 gk7Var, byte b) {
        this.a = b;
        this.b = gk7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final gk7 gk7Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gk7 gk7Var2 = gk7Var;
                        switch (b2) {
                            case 0:
                                gk7Var2.o0(tLObject2, tL_error2);
                                return;
                            case 1:
                                gk7Var2.m0(tLObject2, tL_error2);
                                return;
                            default:
                                gk7Var2.n0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gk7 gk7Var2 = gk7Var;
                        switch (b2) {
                            case 0:
                                gk7Var2.o0(tLObject2, tL_error2);
                                return;
                            case 1:
                                gk7Var2.m0(tLObject2, tL_error2);
                                return;
                            default:
                                gk7Var2.n0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gk7 gk7Var2 = gk7Var;
                        switch (b2) {
                            case 0:
                                gk7Var2.o0(tLObject2, tL_error2);
                                return;
                            case 1:
                                gk7Var2.m0(tLObject2, tL_error2);
                                return;
                            default:
                                gk7Var2.n0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
