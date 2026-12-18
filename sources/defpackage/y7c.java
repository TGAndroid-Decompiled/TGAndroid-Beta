package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y7c implements RequestDelegate {
    public final byte a;
    public final f9c b;

    public y7c(f9c f9cVar, byte b) {
        this.a = b;
        this.b = f9cVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final f9c f9cVar = this.b;
        switch (b) {
            case 0:
                f9cVar.getClass();
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        f9c f9cVar2 = f9cVar;
                        switch (b2) {
                            case 0:
                                f9cVar2.i1(tLObject2);
                                return;
                            default:
                                f9cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        f9cVar2.b1 = tL_wallPaper;
                                        f9cVar2.o1(false);
                                        f9cVar2.w1();
                                        f9cVar2.Z0.add(0, f9cVar2.b1);
                                        d9c d9cVar = f9cVar2.V0;
                                        if (d9cVar != null) {
                                            d9cVar.f();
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
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        f9c f9cVar2 = f9cVar;
                        switch (b2) {
                            case 0:
                                f9cVar2.i1(tLObject2);
                                return;
                            default:
                                f9cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        f9cVar2.b1 = tL_wallPaper;
                                        f9cVar2.o1(false);
                                        f9cVar2.w1();
                                        f9cVar2.Z0.add(0, f9cVar2.b1);
                                        d9c d9cVar = f9cVar2.V0;
                                        if (d9cVar != null) {
                                            d9cVar.f();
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
