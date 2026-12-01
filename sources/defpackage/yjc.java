package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class yjc {
    public final hq6 a;
    public final dkc b;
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
    public xlb k = xlb.a;

    public yjc(Context context, hq6 hq6Var, long j) {
        this.a = hq6Var;
        this.c = (int) j;
        this.b = new dkc(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.dz0 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yjc.a(long, long, long, long, boolean, boolean, long, long, dz0):int");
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
        akc akcVar;
        this.d = true;
        this.k.getClass();
        this.g = jhc.T(SystemClock.elapsedRealtime());
        dkc dkcVar = this.b;
        dkcVar.d = true;
        dkcVar.b();
        if (!dkcVar.b) {
            DisplayManager displayManager = (DisplayManager) dkcVar.a.getSystemService("display");
            akc akcVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        akcVar = new ckc(choreographer, displayManager);
                    } else {
                        akcVar = new akc(choreographer, displayManager);
                    }
                    akcVar2 = akcVar;
                } catch (RuntimeException e) {
                    ald.g("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            dkcVar.c = akcVar2;
            dkcVar.b = true;
        }
        akc akcVar3 = dkcVar.c;
        if (akcVar3 != null) {
            akcVar3.a();
        }
        dkcVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    qmb.c();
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
        dkc dkcVar = this.b;
        if (dkcVar.e != surface) {
            dkcVar.a();
            dkcVar.e = surface;
            dkcVar.c(true);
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
        x1f.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        dkc dkcVar = this.b;
        dkcVar.h = f;
        dkcVar.c(false);
    }
}
