package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class xu2 implements RequestDelegate {
    public final byte a;
    public final uv2 b;

    public xu2(uv2 uv2Var, byte b) {
        this.a = b;
        this.b = uv2Var;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final uv2 uv2Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        uv2 uv2Var2 = uv2Var;
                        switch (b2) {
                            case 0:
                                if (jxbVar2 == null) {
                                    uv2Var2.L = ((hkb) tLObject2).days;
                                    uv2Var2.K = (byte) 2;
                                } else {
                                    uv2Var2.K = (byte) 0;
                                }
                                uv2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                            default:
                                if (jxbVar2 == null) {
                                    uv2Var2.b0 = (qyb) tLObject2;
                                    uv2Var2.J = (byte) 2;
                                } else {
                                    uv2Var2.J = (byte) 0;
                                }
                                uv2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tLObject != null) {
                    vjd vjdVar = (vjd) tLObject;
                    if (vjdVar.message.length() != 0) {
                        pm.h3(new cf2(uv2Var, vjdVar, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        uv2 uv2Var2 = uv2Var;
                        switch (b2) {
                            case 0:
                                if (jxbVar2 == null) {
                                    uv2Var2.L = ((hkb) tLObject2).days;
                                    uv2Var2.K = (byte) 2;
                                } else {
                                    uv2Var2.K = (byte) 0;
                                }
                                uv2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                            default:
                                if (jxbVar2 == null) {
                                    uv2Var2.b0 = (qyb) tLObject2;
                                    uv2Var2.J = (byte) 2;
                                } else {
                                    uv2Var2.J = (byte) 0;
                                }
                                uv2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
