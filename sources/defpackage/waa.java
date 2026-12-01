package defpackage;

import org.telegram.tgnet.TLRPC;
public final class waa implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final jr7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public waa(nca ncaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, a87 a87Var, int i4) {
        this.a = (byte) 0;
        this.f = ncaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = a87Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.waa.run():void");
    }

    public waa(ugb ugbVar, yfb yfbVar, int i, int i2, cdb cdbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = ugbVar;
        this.h = yfbVar;
        this.b = i;
        this.c = i2;
        this.n = cdbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
