package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.View;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class xnc implements lg8 {
    public static xnc h;
    public og8 a;
    public s91 b;
    public long c;
    public boolean d;
    public final pxa e = new pxa(this, (byte) 13);
    public boolean f;

    public static void c() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (enc.m1 == null && wnc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        wnc wncVar = null;
        if (sharedInstance != null && z) {
            xnc xncVar = h;
            if (xncVar == null) {
                xncVar = new xnc();
                h = xncVar;
            }
            og8 og8Var = xncVar.a;
            if (og8Var == null || !og8Var.f()) {
                xncVar.a = oc3.b().k(xncVar);
            }
            og8 og8Var2 = xncVar.a;
            if (og8Var2.c == 2) {
                og8Var2.e();
                return;
            }
            if (enc.m1 == null) {
                wncVar = wnc.d();
            }
            og8 og8Var3 = xncVar.a;
            if (wncVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (wncVar == null || !wncVar.e) {
                z2 = false;
            }
            byte b = og8Var3.c;
            if (b != 3) {
                og8Var3.g = r5;
                og8Var3.h = z2;
                if (b == 2) {
                    og8Var3.d = r5;
                } else {
                    og8Var3.c = r5;
                }
                og8Var3.b.d();
            }
            xncVar.a.e();
            return;
        }
        xnc xncVar2 = h;
        if (xncVar2 != null) {
            h = null;
            og8 og8Var4 = xncVar2.a;
            if (og8Var4 != null) {
                xncVar2.a = null;
                og8Var4.h();
            }
        }
    }

    @Override
    public final boolean A0() {
        return true;
    }

    @Override
    public final boolean E() {
        return true;
    }

    @Override
    public final boolean E0() {
        return true;
    }

    @Override
    public final boolean G(boolean z, float f, n1a n1aVar) {
        return false;
    }

    @Override
    public final void G0(int i) {
        m91.b(i, false);
        gl.e3(new bva((byte) 11), 300L);
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void J(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View K(LaunchActivity launchActivity) {
        return new s91(launchActivity);
    }

    @Override
    public final void L(View view) {
        gl.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        s91 s91Var = (s91) view;
        s91Var.f.b();
        s91Var.a.d.e();
    }

    @Override
    public final void N(View view) {
        s91 s91Var;
        enc encVar = enc.m1;
        if (encVar != null && (s91Var = this.b) == view && !this.f) {
            this.f = true;
            s91Var.getClass();
            s91Var.r = SystemClock.elapsedRealtime();
            s91Var.b();
            encVar.k1 = this.b.a;
            encVar.l1 = true;
            encVar.y();
            try {
                ((WindowManager) encVar.b.getSystemService("window")).removeView(encVar.u0);
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override
    public final View P() {
        return null;
    }

    @Override
    public final boolean Q() {
        enc encVar = enc.m1;
        if (encVar != null && encVar.d0.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    @Override
    public final int S() {
        return 0;
    }

    @Override
    public final int U() {
        int i;
        if (!s91.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        zoc a = a();
        if (a != null && (i = a.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean X() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !sharedInstance.isHangingUp() && sharedInstance.getCallState() != 11 && sharedInstance.getCallState() != 10) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    public final zoc a() {
        apc apcVar;
        s91 s91Var = this.b;
        if (s91Var != null) {
            zoc zocVar = s91Var.a.d;
            if (zocVar.e > 0) {
                return zocVar;
            }
        }
        enc encVar = enc.m1;
        if (encVar != null && (apcVar = encVar.d0) != null) {
            return apcVar.d;
        }
        wnc d = wnc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override
    public final fi8 a0() {
        return null;
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final void g0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        enc encVar = enc.m1;
        if (encVar != null) {
            encVar.G0 = true;
            encVar.d0.d.e();
            encVar.e0.d.e();
            encVar.c0.e();
            encVar.b();
            encVar.u0.d();
            enc.m1 = null;
            c();
        }
        wnc.b();
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        m91.a = false;
        gl.r(this.e);
        this.b = null;
        enc encVar = enc.m1;
        if (encVar != null) {
            try {
                if (encVar.u0.getParent() == null) {
                    xmc xmcVar = encVar.u0;
                    xmcVar.getClass();
                    ((WindowManager) encVar.b.getSystemService("window")).addView(xmcVar, jpc.a());
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
            encVar.l1 = false;
            encVar.k1 = null;
            encVar.y();
            encVar.u0.invalidate();
        } else if (wnc.d() != null) {
            wnc d = wnc.d();
            isb isbVar = d.a;
            try {
                if (isbVar.getParent() == null) {
                    d.c.addView(isbVar, d.d);
                }
            } catch (Exception e2) {
                yc4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override
    public final void o0(View view) {
        boolean z;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        } else {
            z = false;
        }
        m91.a = z;
        s91 s91Var = (s91) view;
        this.b = s91Var;
        s91Var.b();
        this.c = m91.c();
        this.d = s91.a(VoIPService.getSharedInstance());
        pxa pxaVar = this.e;
        gl.r(pxaVar);
        gl.e3(pxaVar, 500L);
        this.f = false;
        if (enc.m1 == null && wnc.d() != null) {
            wnc d = wnc.d();
            apc apcVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, apcVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override
    public final int q() {
        return 10;
    }

    @Override
    public final int q0() {
        int i;
        if (!s91.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        zoc a = a();
        if (a != null && (i = a.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final float r0() {
        return 0.0f;
    }

    @Override
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void u0(int i, ArrayList arrayList) {
        m91.a(i, arrayList, false);
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final void T() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void R(pg8 pg8Var) {
    }

    @Override
    public final void V(float f) {
    }

    @Override
    public final void g(long j) {
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
