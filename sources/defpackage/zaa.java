package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zaa implements RequestDelegate {
    public final byte a;
    public final nca b;
    public final TLRPC.InputMedia c;
    public final yba d;

    public zaa(nca ncaVar, TLRPC.InputMedia inputMedia, yba ybaVar, byte b) {
        this.a = b;
        this.b = ncaVar;
        this.c = inputMedia;
        this.d = ybaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final nca ncaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final yba ybaVar = this.d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.nba.run():void");
                    }
                });
                return;
            default:
                final nca ncaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final yba ybaVar2 = this.d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.nba.run():void");
                    }
                });
                return;
        }
    }
}
