package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y9a implements RequestDelegate {
    public final String a;
    public final aaa b;

    public y9a(aaa aaaVar, String str) {
        this.b = aaaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hm.c3(new op9(this, this.a, (byte) 27));
    }
}
