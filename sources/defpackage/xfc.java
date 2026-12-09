package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xfc implements RequestDelegate {
    public final byte a;
    public final fgc b;

    public xfc(fgc fgcVar, byte b) {
        this.a = b;
        this.b = fgcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final fgc fgcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fgc fgcVar2 = fgcVar;
                        switch (b2) {
                            case 0:
                                fgcVar2.p0(tLObject2, tL_error2);
                                return;
                            default:
                                fgcVar2.q0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.f3(new agc(fgcVar, tL_error, (byte) 0));
                return;
            case 2:
                bm.f3(new agc(fgcVar, tL_error, (byte) 1));
                return;
            case 3:
                bm.f3(new agc(fgcVar, tL_error, (byte) 2));
                return;
            default:
                fgcVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fgc fgcVar2 = fgcVar;
                        switch (b2) {
                            case 0:
                                fgcVar2.p0(tLObject2, tL_error2);
                                return;
                            default:
                                fgcVar2.q0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
