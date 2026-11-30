package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class w9a implements RequestDelegate {
    public final byte a;
    public final kba b;
    public final TLRPC.InputMedia c;
    public final vaa d;

    public w9a(kba kbaVar, TLRPC.InputMedia inputMedia, vaa vaaVar, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = inputMedia;
        this.d = vaaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final kba kbaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final vaa vaaVar = this.d;
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.kaa.run():void");
                    }
                });
                return;
            default:
                final kba kbaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final vaa vaaVar2 = this.d;
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.kaa.run():void");
                    }
                });
                return;
        }
    }
}
