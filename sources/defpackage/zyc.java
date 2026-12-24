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
public final class zyc implements wo8 {
    public static zyc h;
    public zo8 a;
    public bb1 b;
    public long c;
    public boolean d;
    public final uva e = new uva(this, (byte) 16);
    public boolean f;

    public static void b() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (hyc.m1 == null && yyc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        yyc yycVar = null;
        if (sharedInstance != null && z) {
            zyc zycVar = h;
            if (zycVar == null) {
                zycVar = new zyc();
                h = zycVar;
            }
            zo8 zo8Var = zycVar.a;
            if (zo8Var == null || !zo8Var.f()) {
                zycVar.a = xe3.c().k(zycVar);
            }
            zo8 zo8Var2 = zycVar.a;
            if (zo8Var2.c == 2) {
                zo8Var2.e();
                return;
            }
            if (hyc.m1 == null) {
                yycVar = yyc.d();
            }
            zo8 zo8Var3 = zycVar.a;
            if (yycVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (yycVar == null || !yycVar.e) {
                z2 = false;
            }
            byte b = zo8Var3.c;
            if (b != 3) {
                zo8Var3.g = r5;
                zo8Var3.h = z2;
                if (b == 2) {
                    zo8Var3.d = r5;
                } else {
                    zo8Var3.c = r5;
                }
                zo8Var3.b.d();
            }
            zycVar.a.e();
            return;
        }
        zyc zycVar2 = h;
        if (zycVar2 != null) {
            h = null;
            zo8 zo8Var4 = zycVar2.a;
            if (zo8Var4 != null) {
                zycVar2.a = null;
                zo8Var4.h();
            }
        }
    }

    @Override
    public final boolean C() {
        return true;
    }

    @Override
    public final boolean E(boolean z, float f, y9a y9aVar) {
        return false;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View J(LaunchActivity launchActivity) {
        return new bb1(launchActivity);
    }

    @Override
    public final void L(View view) {
        bm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        bb1 bb1Var = (bb1) view;
        bb1Var.f.b();
        bb1Var.a.d.e();
    }

    @Override
    public final void M(View view) {
        bb1 bb1Var;
        hyc hycVar = hyc.m1;
        if (hycVar != null && (bb1Var = this.b) == view && !this.f) {
            this.f = true;
            bb1Var.getClass();
            bb1Var.r = SystemClock.elapsedRealtime();
            bb1Var.b();
            hycVar.k1 = this.b.a;
            hycVar.l1 = true;
            hycVar.y();
            try {
                ((WindowManager) hycVar.b.getSystemService("window")).removeView(hycVar.u0);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final View O() {
        return null;
    }

    @Override
    public final boolean P() {
        hyc hycVar = hyc.m1;
        if (hycVar != null && hycVar.d0.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    @Override
    public final int S() {
        return 0;
    }

    @Override
    public final int X() {
        int i;
        if (!bb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        b0d a = a();
        if (a != null && (i = a.e) > 0) {
            return i;
        }
        return 9;
    }

    public final b0d a() {
        c0d c0dVar;
        bb1 bb1Var = this.b;
        if (bb1Var != null) {
            b0d b0dVar = bb1Var.a.d;
            if (b0dVar.e > 0) {
                return b0dVar;
            }
        }
        hyc hycVar = hyc.m1;
        if (hycVar != null && (c0dVar = hycVar.d0) != null) {
            return c0dVar.d;
        }
        yyc d = yyc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override
    public final boolean a0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !sharedInstance.isHangingUp() && sharedInstance.getCallState() != 11 && sharedInstance.getCallState() != 10) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final qq8 d0() {
        return null;
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final void g0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        hyc hycVar = hyc.m1;
        if (hycVar != null) {
            hycVar.G0 = true;
            hycVar.d0.d.e();
            hycVar.e0.d.e();
            hycVar.c0.e();
            hycVar.b();
            hycVar.u0.d();
            hyc.m1 = null;
            b();
        }
        yyc.b();
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void h0(View view) {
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
        uva uvaVar = this.e;
        bm.r(uvaVar);
        bm.h3(uvaVar, 500L);
        this.f = false;
        if (hyc.m1 == null && yyc.d() != null) {
            yyc d = yyc.d();
            c0d c0dVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, c0dVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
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
        va1.a = false;
        bm.r(this.e);
        this.b = null;
        hyc hycVar = hyc.m1;
        if (hycVar != null) {
            try {
                if (hycVar.u0.getParent() == null) {
                    ayc aycVar = hycVar.u0;
                    aycVar.getClass();
                    ((WindowManager) hycVar.b.getSystemService("window")).addView(aycVar, m0d.a());
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
            hycVar.l1 = false;
            hycVar.k1 = null;
            hycVar.y();
            hycVar.u0.invalidate();
        } else if (yyc.d() != null) {
            yyc d = yyc.d();
            n2c n2cVar = d.a;
            try {
                if (n2cVar.getParent() == null) {
                    d.c.addView(n2cVar, d.d);
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override
    public final int n() {
        return 10;
    }

    @Override
    public final int n0() {
        int i;
        if (!bb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        b0d a = a();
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
    public final void p(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void q0(int i, ArrayList arrayList) {
        va1.a(i, arrayList, false);
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final boolean w0() {
        return true;
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final void z0(int i) {
        va1.b(i, false);
        bm.h3(new g4b((byte) 13), 300L);
    }

    @Override
    public final void V() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void R(ap8 ap8Var) {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void s0(Canvas canvas, int i, int i2) {
    }
}
