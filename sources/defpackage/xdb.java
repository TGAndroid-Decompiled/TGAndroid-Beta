package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xdb implements RequestDelegate {
    public final long a;
    public final xkc b;
    public final meb c;

    public xdb(meb mebVar, long j, xkc xkcVar) {
        this.c = mebVar;
        this.a = j;
        this.b = xkcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        am.f3(new x89(this, tLObject, this.a, this.b, (byte) 12));
    }
}
