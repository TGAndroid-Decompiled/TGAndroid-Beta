package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yc7 implements RequestDelegate {
    public final byte a;
    public final dd7 b;

    public yc7(dd7 dd7Var, byte b) {
        this.a = b;
        this.b = dd7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final dd7 dd7Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dd7 dd7Var2 = dd7Var;
                        switch (b2) {
                            case 0:
                                dd7Var2.o0(tLObject2, tL_error2);
                                return;
                            case 1:
                                dd7Var2.m0(tLObject2, tL_error2);
                                return;
                            default:
                                dd7Var2.n0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dd7 dd7Var2 = dd7Var;
                        switch (b2) {
                            case 0:
                                dd7Var2.o0(tLObject2, tL_error2);
                                return;
                            case 1:
                                dd7Var2.m0(tLObject2, tL_error2);
                                return;
                            default:
                                dd7Var2.n0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dd7 dd7Var2 = dd7Var;
                        switch (b2) {
                            case 0:
                                dd7Var2.o0(tLObject2, tL_error2);
                                return;
                            case 1:
                                dd7Var2.m0(tLObject2, tL_error2);
                                return;
                            default:
                                dd7Var2.n0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
