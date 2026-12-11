package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wdb implements RequestDelegate {
    public final long a;
    public final g76 b;
    public final meb c;

    public wdb(meb mebVar, long j, g76 g76Var) {
        this.c = mebVar;
        this.a = j;
        this.b = g76Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        am.f3(new x89(this, tLObject, this.a, this.b, (byte) 11));
    }
}
