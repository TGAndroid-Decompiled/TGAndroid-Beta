package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wi2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public wi2(y40 y40Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = y40Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi2.run():void");
    }

    public wi2(fj2 fj2Var, TLObject tLObject, long j, boolean z, String str, wd wdVar) {
        this.e = fj2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public wi2(hf5 hf5Var, long j, String str, boolean z, qhe qheVar) {
        this.e = hf5Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = qheVar;
    }

    public wi2(at7 at7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = at7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public wi2(Context context, String str, long j, boolean z, f31 f31Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = f31Var;
    }
}
