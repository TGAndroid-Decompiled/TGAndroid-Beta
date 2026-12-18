package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xi7 implements RequestDelegate {
    public final byte a;
    public final ej7 b;

    public xi7(ej7 ej7Var, byte b) {
        this.a = b;
        this.b = ej7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ej7 ej7Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ej7 ej7Var2 = ej7Var;
                        switch (b2) {
                            case 0:
                                ej7Var2.n0(tLObject2, tL_error2);
                                return;
                            case 1:
                                ej7Var2.l0(tLObject2, tL_error2);
                                return;
                            default:
                                ej7Var2.m0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ej7 ej7Var2 = ej7Var;
                        switch (b2) {
                            case 0:
                                ej7Var2.n0(tLObject2, tL_error2);
                                return;
                            case 1:
                                ej7Var2.l0(tLObject2, tL_error2);
                                return;
                            default:
                                ej7Var2.m0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ej7 ej7Var2 = ej7Var;
                        switch (b2) {
                            case 0:
                                ej7Var2.n0(tLObject2, tL_error2);
                                return;
                            case 1:
                                ej7Var2.l0(tLObject2, tL_error2);
                                return;
                            default:
                                ej7Var2.m0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
