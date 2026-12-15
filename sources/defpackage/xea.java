package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xea implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final kv7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public xea(nga ngaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, xa7 xa7Var, int i4) {
        this.a = (byte) 0;
        this.f = ngaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = xa7Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xea.run():void");
    }

    public xea(nlb nlbVar, rkb rkbVar, int i, int i2, whb whbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = nlbVar;
        this.h = rkbVar;
        this.b = i;
        this.c = i2;
        this.n = whbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
