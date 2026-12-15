package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yg2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public yg2(p30 p30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = p30Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg2.run():void");
    }

    public yg2(hh2 hh2Var, TLObject tLObject, long j, boolean z, String str, vc vcVar) {
        this.e = hh2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public yg2(n95 n95Var, long j, String str, boolean z, qmc qmcVar) {
        this.e = n95Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = qmcVar;
    }

    public yg2(wl7 wl7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = wl7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public yg2(Context context, String str, long j, boolean z, u11 u11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = u11Var;
    }
}
