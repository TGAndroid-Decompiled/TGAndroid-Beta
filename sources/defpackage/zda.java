package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zda implements RequestDelegate {
    public final String a;
    public final bea b;

    public zda(bea beaVar, String str) {
        this.b = beaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new r3a(this, this.a, (byte) 11));
    }
}
