package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class w8a implements RequestDelegate {
    public final byte a;
    public final jaa b;
    public final TLRPC.InputMedia c;
    public final v9a d;

    public w8a(jaa jaaVar, TLRPC.InputMedia inputMedia, v9a v9aVar, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = inputMedia;
        this.d = v9aVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final jaa jaaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final v9a v9aVar = this.d;
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.k9a.run():void");
                    }
                });
                return;
            default:
                final jaa jaaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final v9a v9aVar2 = this.d;
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.k9a.run():void");
                    }
                });
                return;
        }
    }
}
