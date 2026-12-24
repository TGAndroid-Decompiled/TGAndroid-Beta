package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yga implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final tw7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public yga(pia piaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, fc7 fc7Var, int i4) {
        this.a = (byte) 0;
        this.f = piaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = fc7Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yga.run():void");
    }

    public yga(xnb xnbVar, bnb bnbVar, int i, int i2, hkb hkbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = xnbVar;
        this.h = bnbVar;
        this.b = i;
        this.c = i2;
        this.n = hkbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
