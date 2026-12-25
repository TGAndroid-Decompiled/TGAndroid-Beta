package defpackage;

import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.Pair;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class wj3 implements qzc {
    public final boolean a;
    public final at4 b;
    public final ScheduledExecutorService c;
    public final ri d;
    public final byte e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public wj3(boolean z, at4 at4Var, ScheduledExecutorService scheduledExecutorService, ri riVar, int i, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = at4Var;
        this.c = scheduledExecutorService;
        this.d = riVar;
        this.e = i;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    @Override
    public final szc a(Context context, rq2 rq2Var, boolean z, nl2 nl2Var) {
        return c(context, rq2Var, z, gv3.a, nl2Var);
    }

    public final DefaultVideoFrameProcessor$Factory$Builder b() {
        ?? obj = new Object();
        obj.a = this.c;
        obj.b = this.b;
        obj.c = this.d;
        obj.d = this.e;
        obj.e = this.f;
        obj.f = !this.a;
        obj.g = this.g;
        obj.h = this.h;
        return obj;
    }

    public final yj3 c(final Context context, final rq2 rq2Var, final boolean z, final Executor executor, final rzc rzcVar) {
        boolean z2;
        ScheduledExecutorService scheduledExecutorService;
        final boolean z3;
        ScheduledExecutorService scheduledExecutorService2 = this.c;
        if (scheduledExecutorService2 == null) {
            String str = swc.a;
            scheduledExecutorService = Executors.newSingleThreadExecutor(new iw2("Effect:DefaultVideoFrameProcessor:GlThread", (byte) 1));
            z2 = true;
        } else {
            z2 = false;
            scheduledExecutorService = scheduledExecutorService2;
        }
        final ozc ozcVar = new ozc(scheduledExecutorService, z2, new qj3(rzcVar, (byte) 1));
        l95 l95Var = this.b;
        if (l95Var != null && scheduledExecutorService2 != null) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (l95Var == null) {
            l95Var = new zl2((byte) 22);
        }
        final l95 l95Var2 = l95Var;
        try {
            return (yj3) scheduledExecutorService.submit(new Callable() {
                @Override
                public final Object call() {
                    int[] iArr;
                    Pair create;
                    qr9 qr9Var;
                    l95 l95Var3 = l95Var2;
                    wj3 wj3Var = wj3.this;
                    boolean z4 = wj3Var.f;
                    ri riVar = wj3Var.d;
                    byte b = wj3Var.e;
                    boolean z5 = wj3Var.a;
                    boolean z6 = wj3Var.g;
                    boolean z7 = wj3Var.h;
                    int i = yj3.z;
                    EGLDisplay p = i1e.p();
                    rq2 rq2Var2 = rq2Var;
                    boolean h = rq2.h(rq2Var2);
                    if (h) {
                        iArr = i1e.b;
                    } else {
                        iArr = i1e.a;
                    }
                    try {
                        EGLContext n = l95Var3.n(p, 3, iArr);
                        create = Pair.create(n, l95Var3.D(n, p));
                    } catch (u95 unused) {
                        EGLContext n2 = l95Var3.n(p, 2, iArr);
                        create = Pair.create(n2, l95Var3.D(n2, p));
                    }
                    qq2 a = rq2Var2.a();
                    a.c = 1;
                    a.e = null;
                    rq2 a2 = a.a();
                    if (!h) {
                        a2 = rq2Var2;
                    }
                    rzc rzcVar2 = rzcVar;
                    qj3 qj3Var = new qj3(rzcVar2, (byte) 0);
                    Pair pair = create;
                    Context context2 = context;
                    ozc ozcVar2 = ozcVar;
                    Executor executor2 = executor;
                    w26 w26Var = new w26(context2, a2, l95Var3, ozcVar2, executor2, qj3Var, z5, z6, z7);
                    boolean z8 = z;
                    qq4 qq4Var = new qq4(context2, p, (EGLContext) pair.first, (EGLSurface) pair.second, rq2Var2, ozcVar2, executor2, rzcVar2, riVar, b, z8);
                    if (z4) {
                        qr9Var = new qr9(context2, h);
                    } else {
                        qr9Var = null;
                    }
                    return new yj3(context2, l95Var3, z3, p, w26Var, ozcVar2, rzcVar2, executor2, qq4Var, z8, rq2Var2, qr9Var);
                }
            }).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new jzc(e);
        } catch (ExecutionException e2) {
            throw new jzc(e2);
        }
    }
}
