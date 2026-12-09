package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoSink;
public final class wf6 implements km8 {
    public static wf6 E;
    public nm8 a;
    public sf6 b;
    public zkb c;
    public vf6 d;
    public lm8 e;
    public yf6 f;
    public tf6 h;
    public VideoSink n;
    public oz9 r;
    public boolean s;
    public final uf6 w = new uf6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(sf6 sf6Var) {
        nm8 nm8Var;
        wf6 wf6Var = E;
        if (sf6Var != null && wf6Var != null && wf6Var.b == sf6Var && (nm8Var = wf6Var.a) != null && nm8Var.f() && wf6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean B() {
        return false;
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
        return false;
    }

    @Override
    public final void N(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View O(LaunchActivity launchActivity) {
        int i;
        sf6 sf6Var = this.b;
        if (sf6Var != null) {
            i = sf6Var.e;
        } else {
            i = njc.t0;
        }
        return new tf6(launchActivity, i);
    }

    @Override
    public final void P(View view) {
        if (view == this.h) {
            vf6 vf6Var = this.d;
            if (vf6Var != null) {
                vf6Var.a = null;
            }
            this.h = null;
        }
        tf6 tf6Var = (tf6) view;
        pvb pvbVar = tf6Var.c;
        if (pvbVar != null) {
            pvbVar.e();
        }
        tf6Var.y = false;
        tf6Var.f(false, false);
    }

    @Override
    public final void S(View view) {
        tf6 tf6Var;
        sf6 sf6Var = this.b;
        if (sf6Var != null && view == (tf6Var = this.h)) {
            if (sf6Var instanceof jy9) {
                this.r = ((jy9) sf6Var).U;
                this.s = true;
                tf6Var.a(sf6Var);
            } else {
                cy9 cy9Var = (cy9) sf6Var;
                this.n = cy9Var.b0;
                e().a = this.h.getSink();
                cy9Var.L(e());
            }
            this.b.F(1.0f);
            d(true);
        }
    }

    @Override
    public final View T() {
        return null;
    }

    @Override
    public final boolean U() {
        sf6 sf6Var;
        zkb zkbVar = this.c;
        if (zkbVar != null && !zkbVar.H0 && (sf6Var = this.b) != null && zkbVar.B0 == sf6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void V(om8 om8Var) {
        sf6 sf6Var = this.b;
        if (sf6Var == null) {
            return;
        }
        if (sf6Var instanceof jy9) {
            jy9 jy9Var = (jy9) sf6Var;
            this.r = jy9Var.U;
            this.s = true;
            yf6 yf6Var = new yf6(om8Var);
            this.f = yf6Var;
            jy9Var.L(yf6Var);
            return;
        }
        cy9 cy9Var = (cy9) sf6Var;
        this.e = new lm8(om8Var);
        e().a = this.e;
        this.n = cy9Var.b0;
        cy9Var.L(e());
    }

    @Override
    public final int W() {
        return 0;
    }

    @Override
    public final int Z() {
        pvb pvbVar;
        int i;
        tf6 tf6Var;
        sf6 sf6Var = this.b;
        if (sf6Var instanceof jy9) {
            int i2 = ((jy9) sf6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        vf6 vf6Var = this.d;
        if (vf6Var != null && vf6Var.b > 0) {
            return this.d.b;
        }
        zkb zkbVar = this.c;
        if (zkbVar != null && (tf6Var = zkbVar.E0) != null) {
            pvbVar = tf6Var.c;
        } else {
            pvbVar = null;
        }
        if (pvbVar != null && (i = pvbVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final void b() {
        if (!this.y) {
            this.y = true;
            sf6 sf6Var = this.b;
            if (sf6Var != null) {
                sf6Var.F(0.0f);
            }
        }
    }

    public final void c(sf6 sf6Var) {
        sf6 sf6Var2 = this.b;
        if (sf6Var2 != sf6Var) {
            if (sf6Var2 instanceof jy9) {
                ((jy9) sf6Var2).Y = null;
            }
            this.b = sf6Var;
            if (sf6Var instanceof jy9) {
                ((jy9) sf6Var).Y = new uf6(this, (byte) 0);
            }
        }
    }

    public final void d(boolean z) {
        nkb nkbVar;
        int i;
        zkb zkbVar = this.c;
        if (zkbVar != null && (nkbVar = zkbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            nkbVar.setVisibility(i);
        }
    }

    @Override
    public final boolean d0() {
        sf6 sf6Var = this.b;
        if (sf6Var != null && !sf6Var.w) {
            return true;
        }
        return false;
    }

    public final vf6 e() {
        vf6 vf6Var = this.d;
        if (vf6Var == null) {
            vf6 vf6Var2 = new vf6(this);
            this.d = vf6Var2;
            return vf6Var2;
        }
        return vf6Var;
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final boolean g() {
        return !this.y;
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
    public final void i() {
        if (this.y) {
            this.y = false;
            sf6 sf6Var = this.b;
            if (sf6Var != null) {
                sf6Var.F(1.0f);
            }
        }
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
        VideoSink videoSink;
        d(false);
        if (view == this.h) {
            vf6 vf6Var = this.d;
            if (vf6Var != null) {
                vf6Var.a = null;
            }
            sf6 sf6Var = this.b;
            if ((sf6Var instanceof cy9) && (videoSink = this.n) != null) {
                ((cy9) sf6Var).L(videoSink);
            }
            sf6 sf6Var2 = this.b;
            if ((sf6Var2 instanceof jy9) && this.s) {
                ((jy9) sf6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final void m0() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        sf6 sf6Var = this.b;
        zkb zkbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        c(null);
        vf6 vf6Var = this.d;
        if (vf6Var != null) {
            vf6Var.a = null;
        }
        lm8 lm8Var = this.e;
        if (lm8Var != null) {
            lm8Var.a();
            this.e = null;
        }
        if (z && zkbVar != null) {
            d(false);
            if ((sf6Var instanceof cy9) && (videoSink = this.n) != null) {
                ((cy9) sf6Var).L(videoSink);
            }
            if ((sf6Var instanceof jy9) && this.s) {
                ((jy9) sf6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            yf6 yf6Var = this.f;
            if (yf6Var != null) {
                om8 om8Var = yf6Var.a;
                SurfaceTexture surfaceTexture = om8Var.a;
                om8Var.a = null;
                this.f = null;
                yf6Var.c(surfaceTexture);
            }
            this.c = null;
            zkbVar.o(false);
            return;
        }
        this.c = null;
        if (sf6Var != null && !sf6Var.w && (zkbVar == null || zkbVar.B0 != sf6Var)) {
            if (!sf6Var.n && sf6Var != sf6.N) {
                sf6Var.h();
            } else {
                sf6Var.d();
            }
        }
        yf6 yf6Var2 = this.f;
        if (yf6Var2 != null) {
            om8 om8Var2 = yf6Var2.a;
            SurfaceTexture surfaceTexture2 = om8Var2.a;
            om8Var2.a = null;
            this.f = null;
            yf6Var2.c(surfaceTexture2);
        }
    }

    @Override
    public final int q() {
        return 0;
    }

    @Override
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            sf6 sf6Var = this.b;
            if ((sf6Var instanceof jy9) && this.s) {
                ((jy9) sf6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            yf6 yf6Var = this.f;
            this.f = null;
            if (yf6Var != null) {
                yf6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        lm8 lm8Var = this.e;
        this.e = null;
        vf6 vf6Var = this.d;
        if (vf6Var != null) {
            vf6Var.a = null;
        }
        sf6 sf6Var2 = this.b;
        if ((sf6Var2 instanceof cy9) && (videoSink = this.n) != null) {
            ((cy9) sf6Var2).L(videoSink);
        }
        this.n = null;
        if (lm8Var != null) {
            lm8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final void t0(View view) {
        this.h = (tf6) view;
    }

    @Override
    public final void v0() {
        LaunchActivity launchActivity;
        sf6 sf6Var = this.b;
        if (sf6Var != null) {
            int i = sf6Var.e;
            if (!sf6Var.w) {
                if (i != njc.t0 && (launchActivity = LaunchActivity.H1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = xi7.s1(i).O1().t(sf6Var.c, sf6Var.b);
                if (t == null) {
                    t = sf6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                nm8 nm8Var = this.a;
                if (nm8Var != null) {
                    nm8Var.b();
                    return;
                }
                return;
            }
        }
        nm8 nm8Var2 = this.a;
        if (nm8Var2 != null) {
            nm8Var2.b();
        }
    }

    @Override
    public final int x0() {
        pvb pvbVar;
        int i;
        tf6 tf6Var;
        sf6 sf6Var = this.b;
        if (sf6Var instanceof jy9) {
            int i2 = ((jy9) sf6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        vf6 vf6Var = this.d;
        if (vf6Var != null && vf6Var.c > 0) {
            return this.d.c;
        }
        zkb zkbVar = this.c;
        if (zkbVar != null && (tf6Var = zkbVar.E0) != null) {
            pvbVar = tf6Var.c;
        } else {
            pvbVar = null;
        }
        if (pvbVar != null && (i = pvbVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final float y0() {
        return 0.0f;
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void L0(int i) {
    }

    @Override
    public final void a0(float f) {
    }

    @Override
    public final void f(long j) {
    }

    @Override
    public final void B0(int i, ArrayList arrayList) {
    }

    @Override
    public final void D0(Canvas canvas, int i, int i2) {
    }
}
