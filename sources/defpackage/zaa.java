package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zaa implements RequestDelegate {
    public final String a;
    public final bba b;

    public zaa(bba bbaVar, String str) {
        this.b = bbaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hl.d3(new yaa(this, this.a, (byte) 0));
    }
}
