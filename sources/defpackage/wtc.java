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
public final class wtc implements km8 {
    public static wtc h;
    public nm8 a;
    public bb1 b;
    public long c;
    public boolean d;
    public final fsa e = new fsa(this, (byte) 15);
    public boolean f;

    public static void c() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (etc.m1 == null && vtc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        vtc vtcVar = null;
        if (sharedInstance != null && z) {
            wtc wtcVar = h;
            if (wtcVar == null) {
                wtcVar = new wtc();
                h = wtcVar;
            }
            nm8 nm8Var = wtcVar.a;
            if (nm8Var == null || !nm8Var.f()) {
                wtcVar.a = pe3.b().h(wtcVar);
            }
            nm8 nm8Var2 = wtcVar.a;
            if (nm8Var2.c == 2) {
                nm8Var2.e();
                return;
            }
            if (etc.m1 == null) {
                vtcVar = vtc.d();
            }
            nm8 nm8Var3 = wtcVar.a;
            if (vtcVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (vtcVar == null || !vtcVar.e) {
                z2 = false;
            }
            byte b = nm8Var3.c;
            if (b != 3) {
                nm8Var3.g = r5;
                nm8Var3.h = z2;
                if (b == 2) {
                    nm8Var3.d = r5;
                } else {
                    nm8Var3.c = r5;
                }
                nm8Var3.b.d();
            }
            wtcVar.a.e();
            return;
        }
        wtc wtcVar2 = h;
        if (wtcVar2 != null) {
            h = null;
            nm8 nm8Var4 = wtcVar2.a;
            if (nm8Var4 != null) {
                wtcVar2.a = null;
                nm8Var4.h();
            }
        }
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void B0(int i, ArrayList arrayList) {
        va1.a(i, arrayList, false);
    }

    @Override
    public final boolean H0() {
        return true;
    }

    @Override
    public final boolean I() {
        return true;
    }

    @Override
    public final boolean J(boolean z, float f, z6a z6aVar) {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean K0() {
        return true;
    }

    @Override
    public final void L0(int i) {
        va1.b(i, false);
        bm.g3(new mta((byte) 15), 300L);
    }

    @Override
    public final void N(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View O(LaunchActivity launchActivity) {
        return new bb1(launchActivity);
    }

    @Override
    public final void P(View view) {
        bm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        bb1 bb1Var = (bb1) view;
        bb1Var.f.b();
        bb1Var.a.d.e();
    }

    @Override
    public final void S(View view) {
        bb1 bb1Var;
        etc etcVar = etc.m1;
        if (etcVar != null && (bb1Var = this.b) == view && !this.f) {
            this.f = true;
            bb1Var.getClass();
            bb1Var.r = SystemClock.elapsedRealtime();
            bb1Var.b();
            etcVar.k1 = this.b.a;
            etcVar.l1 = true;
            etcVar.y();
            try {
                ((WindowManager) etcVar.b.getSystemService("window")).removeView(etcVar.u0);
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    @Override
    public final View T() {
        return null;
    }

    @Override
    public final boolean U() {
        etc etcVar = etc.m1;
        if (etcVar != null && etcVar.d0.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    @Override
    public final int W() {
        return 0;
    }

    @Override
    public final int Z() {
        int i;
        if (!bb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        xuc a = a();
        if (a != null && (i = a.e) > 0) {
            return i;
        }
        return 9;
    }

    public final xuc a() {
        yuc yucVar;
        bb1 bb1Var = this.b;
        if (bb1Var != null) {
            xuc xucVar = bb1Var.a.d;
            if (xucVar.e > 0) {
                return xucVar;
            }
        }
        etc etcVar = etc.m1;
        if (etcVar != null && (yucVar = etcVar.d0) != null) {
            return yucVar.d;
        }
        vtc d = vtc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override
    public final boolean d0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !sharedInstance.isHangingUp() && sharedInstance.getCallState() != 11 && sharedInstance.getCallState() != 10) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final eo8 h0() {
        return null;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final boolean k0() {
        return false;
    }

    @Override
    public final void l(View view) {
        va1.a = false;
        bm.r(this.e);
        this.b = null;
        etc etcVar = etc.m1;
        if (etcVar != null) {
            try {
                if (etcVar.u0.getParent() == null) {
                    xsc xscVar = etcVar.u0;
                    xscVar.getClass();
                    ((WindowManager) etcVar.b.getSystemService("window")).addView(xscVar, hvc.a());
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
            etcVar.l1 = false;
            etcVar.k1 = null;
            etcVar.y();
            etcVar.u0.invalidate();
        } else if (vtc.d() != null) {
            vtc d = vtc.d();
            gyb gybVar = d.a;
            try {
                if (gybVar.getParent() == null) {
                    d.c.addView(gybVar, d.d);
                }
            } catch (Exception e2) {
                mf4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override
    public final void m0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        etc etcVar = etc.m1;
        if (etcVar != null) {
            etcVar.G0 = true;
            etcVar.d0.d.e();
            etcVar.e0.d.e();
            etcVar.c0.e();
            etcVar.b();
            etcVar.u0.d();
            etc.m1 = null;
            c();
        }
        vtc.b();
    }

    @Override
    public final int q() {
        return 10;
    }

    @Override
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void t0(View view) {
        boolean z;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        } else {
            z = false;
        }
        va1.a = z;
        bb1 bb1Var = (bb1) view;
        this.b = bb1Var;
        bb1Var.b();
        this.c = va1.c();
        this.d = bb1.a(VoIPService.getSharedInstance());
        fsa fsaVar = this.e;
        bm.r(fsaVar);
        bm.g3(fsaVar, 500L);
        this.f = false;
        if (etc.m1 == null && vtc.d() != null) {
            vtc d = vtc.d();
            yuc yucVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, yucVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    @Override
    public final int x0() {
        int i;
        if (!bb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        xuc a = a();
        if (a != null && (i = a.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final float y0() {
        return 0.0f;
    }

    @Override
    public final void V(om8 om8Var) {
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void a0(float f) {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void f(long j) {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void v0() {
    }

    @Override
    public final void D0(Canvas canvas, int i, int i2) {
    }
}
