package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class waa implements RequestDelegate {
    public final byte a;
    public final kca b;
    public final TLRPC.InputMedia c;
    public final vba d;

    public waa(kca kcaVar, TLRPC.InputMedia inputMedia, vba vbaVar, byte b) {
        this.a = b;
        this.b = kcaVar;
        this.c = inputMedia;
        this.d = vbaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final kca kcaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final vba vbaVar = this.d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.kba.run():void");
                    }
                });
                return;
            default:
                final kca kcaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final vba vbaVar2 = this.d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.kba.run():void");
                    }
                });
                return;
        }
    }
}
