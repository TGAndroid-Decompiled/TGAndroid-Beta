package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xca implements RequestDelegate {
    public final byte a;
    public final kea b;
    public final TLRPC.InputMedia c;
    public final wda d;

    public xca(kea keaVar, TLRPC.InputMedia inputMedia, wda wdaVar, byte b) {
        this.a = b;
        this.b = keaVar;
        this.c = inputMedia;
        this.d = wdaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final kea keaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final wda wdaVar = this.d;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.lda.run():void");
                    }
                });
                return;
            default:
                final kea keaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final wda wdaVar2 = this.d;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.lda.run():void");
                    }
                });
                return;
        }
    }
}
