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
public final class wsc implements wk8 {
    public static wsc h;
    public zk8 a;
    public ra1 b;
    public long c;
    public boolean d;
    public final wqa e = new wqa(this, (byte) 16);
    public boolean f;

    public static void c() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (esc.m1 == null && vsc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        vsc vscVar = null;
        if (sharedInstance != null && z) {
            wsc wscVar = h;
            if (wscVar == null) {
                wscVar = new wsc();
                h = wscVar;
            }
            zk8 zk8Var = wscVar.a;
            if (zk8Var == null || !zk8Var.f()) {
                wscVar.a = ee3.b().h(wscVar);
            }
            zk8 zk8Var2 = wscVar.a;
            if (zk8Var2.c == 2) {
                zk8Var2.e();
                return;
            }
            if (esc.m1 == null) {
                vscVar = vsc.d();
            }
            zk8 zk8Var3 = wscVar.a;
            if (vscVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (vscVar == null || !vscVar.e) {
                z2 = false;
            }
            byte b = zk8Var3.c;
            if (b != 3) {
                zk8Var3.g = r5;
                zk8Var3.h = z2;
                if (b == 2) {
                    zk8Var3.d = r5;
                } else {
                    zk8Var3.c = r5;
                }
                zk8Var3.b.d();
            }
            wscVar.a.e();
            return;
        }
        wsc wscVar2 = h;
        if (wscVar2 != null) {
            h = null;
            zk8 zk8Var4 = wscVar2.a;
            if (zk8Var4 != null) {
                wscVar2.a = null;
                zk8Var4.h();
            }
        }
    }

    @Override
    public final boolean A(boolean z, float f, v5a v5aVar) {
        return false;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean B0() {
        return true;
    }

    @Override
    public final void D0(int i) {
        la1.b(i, false);
        pl.f3(new wua((byte) 14), 300L);
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        return new ra1(launchActivity);
    }

    @Override
    public final void G(View view) {
        pl.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        ra1 ra1Var = (ra1) view;
        ra1Var.f.b();
        ra1Var.a.d.e();
    }

    @Override
    public final void J(View view) {
        ra1 ra1Var;
        esc escVar = esc.m1;
        if (escVar != null && (ra1Var = this.b) == view && !this.f) {
            this.f = true;
            ra1Var.getClass();
            ra1Var.r = SystemClock.elapsedRealtime();
            ra1Var.b();
            escVar.k1 = this.b.a;
            escVar.l1 = true;
            escVar.y();
            try {
                ((WindowManager) escVar.b.getSystemService("window")).removeView(escVar.u0);
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override
    public final View K() {
        return null;
    }

    @Override
    public final boolean L() {
        esc escVar = esc.m1;
        if (escVar != null && escVar.d0.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int Q() {
        int i;
        if (!ra1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        ytc a = a();
        if (a != null && (i = a.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean T() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !sharedInstance.isHangingUp() && sharedInstance.getCallState() != 11 && sharedInstance.getCallState() != 10) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final qm8 Y() {
        return null;
    }

    public final ytc a() {
        ztc ztcVar;
        ra1 ra1Var = this.b;
        if (ra1Var != null) {
            ytc ytcVar = ra1Var.a.d;
            if (ytcVar.e > 0) {
                return ytcVar;
            }
        }
        esc escVar = esc.m1;
        if (escVar != null && (ztcVar = escVar.d0) != null) {
            return ztcVar.d;
        }
        vsc d = vsc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void c0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        esc escVar = esc.m1;
        if (escVar != null) {
            escVar.G0 = true;
            escVar.d0.d.e();
            escVar.e0.d.e();
            escVar.c0.e();
            escVar.b();
            escVar.u0.d();
            esc.m1 = null;
            c();
        }
        vsc.b();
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
    public final void j0(View view) {
        boolean z;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        } else {
            z = false;
        }
        la1.a = z;
        ra1 ra1Var = (ra1) view;
        this.b = ra1Var;
        ra1Var.b();
        this.c = la1.c();
        this.d = ra1.a(VoIPService.getSharedInstance());
        wqa wqaVar = this.e;
        pl.r(wqaVar);
        pl.f3(wqaVar, 500L);
        this.f = false;
        if (esc.m1 == null && vsc.d() != null) {
            vsc d = vsc.d();
            ztc ztcVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, ztcVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        la1.a = false;
        pl.r(this.e);
        this.b = null;
        esc escVar = esc.m1;
        if (escVar != null) {
            try {
                if (escVar.u0.getParent() == null) {
                    xrc xrcVar = escVar.u0;
                    xrcVar.getClass();
                    ((WindowManager) escVar.b.getSystemService("window")).addView(xrcVar, iuc.a());
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
            escVar.l1 = false;
            escVar.k1 = null;
            escVar.y();
            escVar.u0.invalidate();
        } else if (vsc.d() != null) {
            vsc d = vsc.d();
            fxb fxbVar = d.a;
            try {
                if (fxbVar.getParent() == null) {
                    d.c.addView(fxbVar, d.d);
                }
            } catch (Exception e2) {
                ef4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override
    public final int n0() {
        int i;
        if (!ra1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        ytc a = a();
        if (a != null && (i = a.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final float o0() {
        return 0.0f;
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void s0(int i, ArrayList arrayList) {
        la1.a(i, arrayList, false);
    }

    @Override
    public final boolean w0() {
        return true;
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void M(al8 al8Var) {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void R(float f) {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void l0() {
    }

    @Override
    public final void u0(Canvas canvas, int i, int i2) {
    }
}
