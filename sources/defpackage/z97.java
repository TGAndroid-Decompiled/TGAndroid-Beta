package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class z97 implements RequestDelegate {
    public final byte a;
    public final da7 b;

    public z97(da7 da7Var, byte b) {
        this.a = b;
        this.b = da7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final da7 da7Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        da7 da7Var2 = da7Var;
                        switch (b2) {
                            case 0:
                                da7Var2.n0(jxbVar2, tLObject2);
                                return;
                            case 1:
                                da7Var2.l0(jxbVar2, tLObject2);
                                return;
                            default:
                                da7Var2.m0(jxbVar2, tLObject2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        da7 da7Var2 = da7Var;
                        switch (b2) {
                            case 0:
                                da7Var2.n0(jxbVar2, tLObject2);
                                return;
                            case 1:
                                da7Var2.l0(jxbVar2, tLObject2);
                                return;
                            default:
                                da7Var2.m0(jxbVar2, tLObject2);
                                return;
                        }
                    }
                });
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        da7 da7Var2 = da7Var;
                        switch (b2) {
                            case 0:
                                da7Var2.n0(jxbVar2, tLObject2);
                                return;
                            case 1:
                                da7Var2.l0(jxbVar2, tLObject2);
                                return;
                            default:
                                da7Var2.m0(jxbVar2, tLObject2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
