package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y9c implements RequestDelegate {
    public final byte a;
    public final gac b;

    public y9c(gac gacVar, byte b) {
        this.a = b;
        this.b = gacVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final gac gacVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gac gacVar2 = gacVar;
                        switch (b2) {
                            case 0:
                                gacVar2.n0(tLObject2, tL_error2);
                                return;
                            default:
                                gacVar2.o0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                gl.d3(new bac(gacVar, tL_error, (byte) 0));
                return;
            case 2:
                gl.d3(new bac(gacVar, tL_error, (byte) 1));
                return;
            case 3:
                gl.d3(new bac(gacVar, tL_error, (byte) 2));
                return;
            default:
                gacVar.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gac gacVar2 = gacVar;
                        switch (b2) {
                            case 0:
                                gacVar2.n0(tLObject2, tL_error2);
                                return;
                            default:
                                gacVar2.o0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
