package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xaa implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final kr7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public xaa(oca ocaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, z77 z77Var, int i4) {
        this.a = (byte) 0;
        this.f = ocaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = z77Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xaa.run():void");
    }

    public xaa(vgb vgbVar, zfb zfbVar, int i, int i2, ddb ddbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = vgbVar;
        this.h = zfbVar;
        this.b = i;
        this.c = i2;
        this.n = ddbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
