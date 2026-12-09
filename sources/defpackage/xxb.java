package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xxb implements RequestDelegate {
    public final byte a;
    public final dzb b;

    public xxb(dzb dzbVar, byte b) {
        this.a = b;
        this.b = dzbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final dzb dzbVar = this.b;
        switch (b) {
            case 0:
                dzbVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        dzb dzbVar2 = dzbVar;
                        switch (b2) {
                            case 0:
                                dzbVar2.a1(tLObject2);
                                return;
                            default:
                                dzbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        dzbVar2.Y0 = tL_wallPaper;
                                        dzbVar2.g1(false);
                                        dzbVar2.o1();
                                        dzbVar2.W0.add(0, dzbVar2.Y0);
                                        bzb bzbVar = dzbVar2.S0;
                                        if (bzbVar != null) {
                                            bzbVar.f();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        dzb dzbVar2 = dzbVar;
                        switch (b2) {
                            case 0:
                                dzbVar2.a1(tLObject2);
                                return;
                            default:
                                dzbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        dzbVar2.Y0 = tL_wallPaper;
                                        dzbVar2.g1(false);
                                        dzbVar2.o1();
                                        dzbVar2.W0.add(0, dzbVar2.Y0);
                                        bzb bzbVar = dzbVar2.S0;
                                        if (bzbVar != null) {
                                            bzbVar.f();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
