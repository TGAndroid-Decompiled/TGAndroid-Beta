package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xcb implements RequestDelegate {
    public final long a;
    public final fkc b;
    public final mdb c;

    public xcb(mdb mdbVar, long j, fkc fkcVar) {
        this.c = mdbVar;
        this.a = j;
        this.b = fkcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new s79(this, tLObject, this.a, this.b, (byte) 12));
    }
}
