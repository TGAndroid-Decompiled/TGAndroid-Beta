package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wa7 implements RequestDelegate {
    public final byte a;
    public final cb7 b;

    public wa7(cb7 cb7Var, byte b) {
        this.a = b;
        this.b = cb7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final cb7 cb7Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cb7 cb7Var2 = cb7Var;
                        switch (b2) {
                            case 0:
                                cb7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                cb7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                cb7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cb7 cb7Var2 = cb7Var;
                        switch (b2) {
                            case 0:
                                cb7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                cb7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                cb7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cb7 cb7Var2 = cb7Var;
                        switch (b2) {
                            case 0:
                                cb7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                cb7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                cb7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
