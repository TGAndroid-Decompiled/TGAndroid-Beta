package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class woc {
    public final rt6 a;
    public final bpc b;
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
    public pqb k = pqb.a;

    public woc(Context context, rt6 rt6Var, long j) {
        this.a = rt6Var;
        this.c = (int) j;
        this.b = new bpc(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.a01 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.woc.a(long, long, long, long, boolean, boolean, long, long, a01):int");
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
        yoc yocVar;
        this.d = true;
        this.k.getClass();
        this.g = gmc.T(SystemClock.elapsedRealtime());
        bpc bpcVar = this.b;
        bpcVar.d = true;
        bpcVar.b();
        if (!bpcVar.b) {
            DisplayManager displayManager = (DisplayManager) bpcVar.a.getSystemService("display");
            yoc yocVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        yocVar = new apc(choreographer, displayManager);
                    } else {
                        yocVar = new yoc(choreographer, displayManager);
                    }
                    yocVar2 = yocVar;
                } catch (RuntimeException e) {
                    zpd.g("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            bpcVar.c = yocVar2;
            bpcVar.b = true;
        }
        yoc yocVar3 = bpcVar.c;
        if (yocVar3 != null) {
            yocVar3.a();
        }
        bpcVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    irb.a();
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
        bpc bpcVar = this.b;
        if (bpcVar.e != surface) {
            bpcVar.a();
            bpcVar.e = surface;
            bpcVar.c(true);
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
        a7f.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        bpc bpcVar = this.b;
        bpcVar.h = f;
        bpcVar.c(false);
    }
}
