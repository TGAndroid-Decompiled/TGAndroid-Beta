package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wcb implements RequestDelegate {
    public final long a;
    public final d46 b;
    public final mdb c;

    public wcb(mdb mdbVar, long j, d46 d46Var) {
        this.c = mdbVar;
        this.a = j;
        this.b = d46Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new s79(this, tLObject, this.a, this.b, (byte) 11));
    }
}
