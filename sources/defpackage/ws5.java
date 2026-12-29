package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
public final class ws5 implements wy {
    public final Context a;
    public final ky3 b;
    public final k93 c;
    public final vy d;
    public final boolean e;
    public final ScheduledExecutorService f;
    public q2a g;
    public byte h;
    public volatile byte i;

    public ws5(Context context, ky3 ky3Var, vy vyVar, k93 k93Var, boolean z) {
        boolean z2;
        if (ky3Var.d != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        wyh.q(z2);
        wyh.q(ky3Var.e != -2147483647);
        this.a = context;
        this.b = ky3Var;
        this.d = vyVar;
        this.c = k93Var;
        this.e = z;
        this.f = Executors.newSingleThreadScheduledExecutor();
        this.h = (byte) 0;
    }

    public final void a(final Bitmap bitmap, final et4 et4Var) {
        try {
            q2a q2aVar = this.g;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (q2aVar == null) {
                this.g = this.d.d(et4Var);
                this.f.schedule(new Runnable(this) {
                    public final ws5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        et4 et4Var2 = et4Var;
                        Bitmap bitmap2 = bitmap;
                        ws5 ws5Var = this.b;
                        switch (b) {
                            case 0:
                                ws5Var.a(bitmap2, et4Var2);
                                return;
                            default:
                                ws5Var.a(bitmap2, et4Var2);
                                return;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            ky3 ky3Var = this.b;
            int e = q2aVar.e(bitmap, new kv2(ky3Var.e, 0, ky3Var.d));
            if (e != 1) {
                if (e != 2) {
                    if (e == 3) {
                        this.i = (byte) 100;
                        return;
                    }
                    throw new IllegalStateException();
                }
                this.f.schedule(new Runnable(this) {
                    public final ws5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        et4 et4Var2 = et4Var;
                        Bitmap bitmap2 = bitmap;
                        ws5 ws5Var = this.b;
                        switch (b) {
                            case 0:
                                ws5Var.a(bitmap2, et4Var2);
                                return;
                            default:
                                ws5Var.a(bitmap2, et4Var2);
                                return;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            this.i = (byte) 100;
            this.g.f();
        } catch (cb4 e2) {
            this.d.a(e2);
        } catch (RuntimeException e3) {
            this.d.a(cb4.a(1000, e3));
        }
    }

    @Override
    public final int b(i50 i50Var) {
        if (this.h == 2) {
            i50Var.a = this.i;
        }
        return this.h;
    }

    @Override
    public final jv5 e() {
        return lj9.h;
    }

    @Override
    public final void release() {
        this.h = (byte) 0;
        this.f.shutdownNow();
    }

    @Override
    public final void start() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ws5.start():void");
    }
}
