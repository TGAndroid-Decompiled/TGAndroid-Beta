package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z65 implements Runnable {
    public final byte a = 0;
    public final pic b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public z65(c75 c75Var, String str, l65 l65Var, long j, long j2, pic picVar) {
        this.e = c75Var;
        this.f = str;
        this.h = l65Var;
        this.c = j;
        this.d = j2;
        this.b = picVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z65.run():void");
    }

    public z65(p0b p0bVar, pic picVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = p0bVar;
        this.b = picVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
