package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wpa implements RequestDelegate {
    public final Runnable a;
    public final xpa b;

    public wpa(xpa xpaVar, Runnable runnable) {
        this.b = xpaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new dd9(this, tLObject, this.a, (byte) 27));
    }
}
