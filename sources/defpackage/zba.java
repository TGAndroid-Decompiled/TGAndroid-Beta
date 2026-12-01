package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zba implements RequestDelegate {
    public final String a;
    public final bca b;

    public zba(bca bcaVar, String str) {
        this.b = bcaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new yba(this, this.a, (byte) 0));
    }
}
