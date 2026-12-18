package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xma implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final r18 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public xma(noa noaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, ug7 ug7Var, int i4) {
        this.a = (byte) 0;
        this.f = noaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = ug7Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xma.run():void");
    }

    public xma(qtb qtbVar, vsb vsbVar, int i, int i2, aqb aqbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = qtbVar;
        this.h = vsbVar;
        this.b = i;
        this.c = i2;
        this.n = aqbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
