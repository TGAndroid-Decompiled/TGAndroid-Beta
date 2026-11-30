package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zrb implements RequestDelegate {
    public final byte a;
    public final ftb b;

    public zrb(ftb ftbVar, byte b) {
        this.a = b;
        this.b = ftbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ftb ftbVar = this.b;
        switch (b) {
            case 0:
                ftbVar.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ftb ftbVar2 = ftbVar;
                        switch (b2) {
                            case 0:
                                ftbVar2.Z0(tLObject2);
                                return;
                            default:
                                ftbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        ftbVar2.Y0 = tL_wallPaper;
                                        ftbVar2.f1(false);
                                        ftbVar2.n1();
                                        ftbVar2.W0.add(0, ftbVar2.Y0);
                                        dtb dtbVar = ftbVar2.S0;
                                        if (dtbVar != null) {
                                            dtbVar.f();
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
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ftb ftbVar2 = ftbVar;
                        switch (b2) {
                            case 0:
                                ftbVar2.Z0(tLObject2);
                                return;
                            default:
                                ftbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        ftbVar2.Y0 = tL_wallPaper;
                                        ftbVar2.f1(false);
                                        ftbVar2.n1();
                                        ftbVar2.W0.add(0, ftbVar2.Y0);
                                        dtb dtbVar = ftbVar2.S0;
                                        if (dtbVar != null) {
                                            dtbVar.f();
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
