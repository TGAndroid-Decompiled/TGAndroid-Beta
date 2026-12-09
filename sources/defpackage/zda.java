package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zda implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final zu7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public zda(qfa qfaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, pa7 pa7Var, int i4) {
        this.a = (byte) 0;
        this.f = qfaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = pa7Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zda.run():void");
    }

    public zda(gkb gkbVar, kjb kjbVar, int i, int i2, pgb pgbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = gkbVar;
        this.h = kjbVar;
        this.b = i;
        this.c = i2;
        this.n = pgbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
