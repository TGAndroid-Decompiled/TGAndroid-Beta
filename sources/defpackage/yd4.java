package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class yd4 implements Runnable {
    public final le4 a;
    public final wd4[] b;
    public final TLRPC.Document c;
    public final tq5 d;
    public final Object e;
    public final int f;
    public final xd4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public yd4(le4 le4Var, wd4[] wd4VarArr, TLRPC.Document document, tq5 tq5Var, Object obj, int i, xd4 xd4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = le4Var;
        this.b = wd4VarArr;
        this.c = document;
        this.d = tq5Var;
        this.e = obj;
        this.f = i;
        this.h = xd4Var;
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
        tq5 tq5Var = this.d;
        String str = null;
        if (document == null && tq5Var != null) {
            tL_fileLocationToBeDeprecated = tq5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && tq5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && tq5Var != null) {
            j = tq5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.b0(document, null, null, tL_fileLocationToBeDeprecated, tq5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
