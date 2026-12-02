package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class wkc {
    public final ar6 a;
    public final blc b;
    public final short c;
    public boolean d;
    public long g;
    public boolean i;
    public boolean l;
    public boolean m;
    public int e = 0;
    public long f = -9223372036854775807L;
    public long h = -9223372036854775807L;
    public float j = 1.0f;
    public rmb k = rmb.a;

    public wkc(Context context, ar6 ar6Var, long j) {
        this.a = ar6Var;
        this.c = (int) j;
        this.b = new blc(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.pz0 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wkc.a(long, long, long, long, boolean, boolean, long, long, pz0):int");
    }

    public final boolean b(boolean z) {
        if (z && (this.e == 3 || (this.m && !this.l))) {
            this.h = -9223372036854775807L;
            return true;
        } else if (this.h == -9223372036854775807L) {
            return false;
        } else {
            this.k.getClass();
            if (SystemClock.elapsedRealtime() < this.h) {
                return true;
            }
            this.h = -9223372036854775807L;
            return false;
        }
    }

    public final void c(boolean z) {
        long j;
        this.i = z;
        long j2 = this.c;
        if (j2 > 0) {
            this.k.getClass();
            j = SystemClock.elapsedRealtime() + j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
    }

    public final void d() {
        ykc ykcVar;
        this.d = true;
        this.k.getClass();
        this.g = hic.T(SystemClock.elapsedRealtime());
        blc blcVar = this.b;
        blcVar.d = true;
        blcVar.b();
        if (!blcVar.b) {
            DisplayManager displayManager = (DisplayManager) blcVar.a.getSystemService("display");
            ykc ykcVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        ykcVar = new alc(choreographer, displayManager);
                    } else {
                        ykcVar = new ykc(choreographer, displayManager);
                    }
                    ykcVar2 = ykcVar;
                } catch (RuntimeException e) {
                    bmd.g("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            blcVar.c = ykcVar2;
            blcVar.b = true;
        }
        ykc ykcVar3 = blcVar.c;
        if (ykcVar3 != null) {
            ykcVar3.a();
        }
        blcVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    knb.c();
                    return;
                }
            } else {
                this.e = 0;
            }
        } else {
            this.e = 1;
        }
        this.b.b();
    }

    public final void f(Surface surface) {
        boolean z;
        if (surface != null) {
            z = true;
        } else {
            z = false;
        }
        this.l = z;
        this.m = false;
        blc blcVar = this.b;
        if (blcVar.e != surface) {
            blcVar.a();
            blcVar.e = surface;
            blcVar.c(true);
        }
        this.e = Math.min(this.e, 1);
    }

    public final void g(float f) {
        boolean z;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        w2f.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        blc blcVar = this.b;
        blcVar.h = f;
        blcVar.c(false);
    }
}
