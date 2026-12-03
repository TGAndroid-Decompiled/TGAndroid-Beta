package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xa7 implements RequestDelegate {
    public final byte a;
    public final db7 b;

    public xa7(db7 db7Var, byte b) {
        this.a = b;
        this.b = db7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final db7 db7Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        db7 db7Var2 = db7Var;
                        switch (b2) {
                            case 0:
                                db7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                db7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                db7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        db7 db7Var2 = db7Var;
                        switch (b2) {
                            case 0:
                                db7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                db7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                db7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        db7 db7Var2 = db7Var;
                        switch (b2) {
                            case 0:
                                db7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                db7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                db7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
