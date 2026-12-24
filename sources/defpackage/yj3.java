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
public final class yj3 implements c1d {
    public final boolean a;
    public final ct4 b;
    public final ScheduledExecutorService c;
    public final ri d;
    public final byte e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public yj3(boolean z, ct4 ct4Var, ScheduledExecutorService scheduledExecutorService, ri riVar, int i, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = ct4Var;
        this.c = scheduledExecutorService;
        this.d = riVar;
        this.e = i;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    @Override
    public final e1d a(Context context, tq2 tq2Var, boolean z, pl2 pl2Var) {
        return c(context, tq2Var, z, iv3.a, pl2Var);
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

    public final ak3 c(final Context context, final tq2 tq2Var, final boolean z, final Executor executor, final d1d d1dVar) {
        boolean z2;
        ScheduledExecutorService scheduledExecutorService;
        final boolean z3;
        ScheduledExecutorService scheduledExecutorService2 = this.c;
        if (scheduledExecutorService2 == null) {
            String str = ayc.a;
            scheduledExecutorService = Executors.newSingleThreadExecutor(new kw2("Effect:DefaultVideoFrameProcessor:GlThread", (byte) 1));
            z2 = true;
        } else {
            z2 = false;
            scheduledExecutorService = scheduledExecutorService2;
        }
        final a1d a1dVar = new a1d(scheduledExecutorService, z2, new sj3(d1dVar, (byte) 1));
        n95 n95Var = this.b;
        if (n95Var != null && scheduledExecutorService2 != null) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (n95Var == null) {
            n95Var = new bm2((byte) 22);
        }
        final n95 n95Var2 = n95Var;
        try {
            return (ak3) scheduledExecutorService.submit(new Callable() {
                @Override
                public final Object call() {
                    int[] iArr;
                    Pair create;
                    qs9 qs9Var;
                    n95 n95Var3 = n95Var2;
                    yj3 yj3Var = yj3.this;
                    boolean z4 = yj3Var.f;
                    ri riVar = yj3Var.d;
                    byte b = yj3Var.e;
                    boolean z5 = yj3Var.a;
                    boolean z6 = yj3Var.g;
                    boolean z7 = yj3Var.h;
                    int i = ak3.z;
                    EGLDisplay p = q2e.p();
                    tq2 tq2Var2 = tq2Var;
                    boolean h = tq2.h(tq2Var2);
                    if (h) {
                        iArr = q2e.b;
                    } else {
                        iArr = q2e.a;
                    }
                    try {
                        EGLContext n = n95Var3.n(p, 3, iArr);
                        create = Pair.create(n, n95Var3.D(n, p));
                    } catch (w95 unused) {
                        EGLContext n2 = n95Var3.n(p, 2, iArr);
                        create = Pair.create(n2, n95Var3.D(n2, p));
                    }
                    sq2 a = tq2Var2.a();
                    a.c = 1;
                    a.e = null;
                    tq2 a2 = a.a();
                    if (!h) {
                        a2 = tq2Var2;
                    }
                    d1d d1dVar2 = d1dVar;
                    sj3 sj3Var = new sj3(d1dVar2, (byte) 0);
                    Pair pair = create;
                    Context context2 = context;
                    a1d a1dVar2 = a1dVar;
                    Executor executor2 = executor;
                    a36 a36Var = new a36(context2, a2, n95Var3, a1dVar2, executor2, sj3Var, z5, z6, z7);
                    boolean z8 = z;
                    sq4 sq4Var = new sq4(context2, p, (EGLContext) pair.first, (EGLSurface) pair.second, tq2Var2, a1dVar2, executor2, d1dVar2, riVar, b, z8);
                    if (z4) {
                        qs9Var = new qs9(context2, h);
                    } else {
                        qs9Var = null;
                    }
                    return new ak3(context2, n95Var3, z3, p, a36Var, a1dVar2, d1dVar2, executor2, sq4Var, z8, tq2Var2, qs9Var);
                }
            }).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new v0d(e);
        } catch (ExecutionException e2) {
            throw new v0d(e2);
        }
    }
}
