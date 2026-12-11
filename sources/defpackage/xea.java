package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xea implements RequestDelegate {
    public final String a;
    public final zea b;

    public xea(zea zeaVar, String str) {
        this.b = zeaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        am.f3(new nx9(this, this.a, (byte) 19));
    }
}
