package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class woa implements RequestDelegate {
    public final Runnable a;
    public final xoa b;

    public woa(xoa xoaVar, Runnable runnable) {
        this.b = xoaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new ig9(this, tLObject, this.a, (byte) 26));
    }
}
