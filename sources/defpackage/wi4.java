package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class wi4 implements Runnable {
    public final kj4 a;
    public final ui4[] b;
    public final TLRPC.Document c;
    public final qy5 d;
    public final Object e;
    public final int f;
    public final vi4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public wi4(kj4 kj4Var, ui4[] ui4VarArr, TLRPC.Document document, qy5 qy5Var, Object obj, int i, vi4 vi4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = kj4Var;
        this.b = ui4VarArr;
        this.c = document;
        this.d = qy5Var;
        this.e = obj;
        this.f = i;
        this.h = vi4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override
    public final void run() {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        long j;
        TLRPC.Document document = this.c;
        qy5 qy5Var = this.d;
        String str = null;
        if (document == null && qy5Var != null) {
            tL_fileLocationToBeDeprecated = qy5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && qy5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && qy5Var != null) {
            j = qy5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, qy5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
