package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wob implements RequestDelegate {
    public final long a;
    public final qhe b;
    public final npb c;

    public wob(npb npbVar, long j, qhe qheVar) {
        this.c = npbVar;
        this.a = j;
        this.b = qheVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new ni9(this, tLObject, this.a, this.b, (byte) 12));
    }
}
