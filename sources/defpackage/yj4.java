package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class yj4 implements Runnable {
    public final mk4 a;
    public final wj4[] b;
    public final TLRPC.Document c;
    public final tz5 d;
    public final Object e;
    public final int f;
    public final xj4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public yj4(mk4 mk4Var, wj4[] wj4VarArr, TLRPC.Document document, tz5 tz5Var, Object obj, int i, xj4 xj4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = mk4Var;
        this.b = wj4VarArr;
        this.c = document;
        this.d = tz5Var;
        this.e = obj;
        this.f = i;
        this.h = xj4Var;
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
        tz5 tz5Var = this.d;
        String str = null;
        if (document == null && tz5Var != null) {
            tL_fileLocationToBeDeprecated = tz5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && tz5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && tz5Var != null) {
            j = tz5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.b0(document, null, null, tL_fileLocationToBeDeprecated, tz5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
