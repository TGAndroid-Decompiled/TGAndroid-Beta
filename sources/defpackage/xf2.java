package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xf2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public xf2(i30 i30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = i30Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf2.run():void");
    }

    public xf2(gg2 gg2Var, TLObject tLObject, long j, boolean z, String str, kd kdVar) {
        this.e = gg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public xf2(d55 d55Var, long j, String str, boolean z, rfc rfcVar) {
        this.e = d55Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = rfcVar;
    }

    public xf2(nh7 nh7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = nh7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public xf2(Context context, String str, long j, boolean z, l11 l11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = l11Var;
    }
}
