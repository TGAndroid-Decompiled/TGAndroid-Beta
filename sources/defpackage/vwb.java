package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vwb implements RequestDelegate {
    public final byte a;
    public final cyb b;

    public vwb(cyb cybVar, byte b) {
        this.a = b;
        this.b = cybVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final cyb cybVar = this.b;
        switch (b) {
            case 0:
                cybVar.getClass();
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        cyb cybVar2 = cybVar;
                        switch (b2) {
                            case 0:
                                cybVar2.a1(tLObject2);
                                return;
                            default:
                                cybVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        cybVar2.Y0 = tL_wallPaper;
                                        cybVar2.g1(false);
                                        cybVar2.o1();
                                        cybVar2.W0.add(0, cybVar2.Y0);
                                        ayb aybVar = cybVar2.S0;
                                        if (aybVar != null) {
                                            aybVar.f();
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
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        cyb cybVar2 = cybVar;
                        switch (b2) {
                            case 0:
                                cybVar2.a1(tLObject2);
                                return;
                            default:
                                cybVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        cybVar2.Y0 = tL_wallPaper;
                                        cybVar2.g1(false);
                                        cybVar2.o1();
                                        cybVar2.W0.add(0, cybVar2.Y0);
                                        ayb aybVar = cybVar2.S0;
                                        if (aybVar != null) {
                                            aybVar.f();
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
