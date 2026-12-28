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
public final class wg6 implements um8 {
    public static wg6 H;
    public xm8 a;
    public sg6 b;
    public qkb c;
    public vg6 d;
    public vm8 e;
    public yg6 f;
    public tg6 h;
    public VideoSink n;
    public vz9 r;
    public boolean s;
    public final ug6 w = new ug6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(sg6 sg6Var) {
        xm8 xm8Var;
        wg6 wg6Var = H;
        if (sg6Var != null && wg6Var != null && wg6Var.b == sg6Var && (xm8Var = wg6Var.a) != null && xm8Var.f() && wg6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View C(LaunchActivity launchActivity) {
        int i;
        sg6 sg6Var = this.b;
        if (sg6Var != null) {
            i = sg6Var.e;
        } else {
            i = b6f.w0;
        }
        return new tg6(launchActivity, i);
    }

    @Override
    public final void D(View view) {
        if (view == this.h) {
            vg6 vg6Var = this.d;
            if (vg6Var != null) {
                vg6Var.a = null;
            }
            this.h = null;
        }
        tg6 tg6Var = (tg6) view;
        die dieVar = tg6Var.c;
        if (dieVar != null) {
            dieVar.e();
        }
        tg6Var.y = false;
        tg6Var.f(false, false);
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void F(View view) {
        tg6 tg6Var;
        sg6 sg6Var = this.b;
        if (sg6Var != null && view == (tg6Var = this.h)) {
            if (sg6Var instanceof ty9) {
                this.r = ((ty9) sg6Var).X;
                this.s = true;
                tg6Var.a(sg6Var);
            } else {
                ny9 ny9Var = (ny9) sg6Var;
                this.n = ny9Var.e0;
                f().a = this.h.getSink();
                ny9Var.L(f());
            }
            this.b.F(1.0f);
            e(true);
        }
    }

    @Override
    public final View G() {
        return null;
    }

    @Override
    public final boolean H() {
        sg6 sg6Var;
        qkb qkbVar = this.c;
        if (qkbVar != null && !qkbVar.K0 && (sg6Var = this.b) != null && qkbVar.E0 == sg6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void I(ym8 ym8Var) {
        sg6 sg6Var = this.b;
        if (sg6Var == null) {
            return;
        }
        if (sg6Var instanceof ty9) {
            ty9 ty9Var = (ty9) sg6Var;
            this.r = ty9Var.X;
            this.s = true;
            yg6 yg6Var = new yg6(ym8Var);
            this.f = yg6Var;
            ty9Var.L(yg6Var);
            return;
        }
        ny9 ny9Var = (ny9) sg6Var;
        this.e = new vm8(ym8Var);
        f().a = this.e;
        this.n = ny9Var.e0;
        ny9Var.L(f());
    }

    @Override
    public final int J() {
        return 0;
    }

    @Override
    public final int L() {
        die dieVar;
        int i;
        tg6 tg6Var;
        sg6 sg6Var = this.b;
        if (sg6Var instanceof ty9) {
            int i2 = ((ty9) sg6Var).Z;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        vg6 vg6Var = this.d;
        if (vg6Var != null && vg6Var.b > 0) {
            return this.d.b;
        }
        qkb qkbVar = this.c;
        if (qkbVar != null && (tg6Var = qkbVar.H0) != null) {
            dieVar = tg6Var.c;
        } else {
            dieVar = null;
        }
        if (dieVar != null && (i = dieVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean P() {
        sg6 sg6Var = this.b;
        if (sg6Var != null && !sg6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Q() {
        return true;
    }

    @Override
    public final po8 S() {
        return null;
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final void U() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        sg6 sg6Var = this.b;
        qkb qkbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        c(null);
        vg6 vg6Var = this.d;
        if (vg6Var != null) {
            vg6Var.a = null;
        }
        vm8 vm8Var = this.e;
        if (vm8Var != null) {
            vm8Var.a();
            this.e = null;
        }
        if (z && qkbVar != null) {
            e(false);
            if ((sg6Var instanceof ny9) && (videoSink = this.n) != null) {
                ((ny9) sg6Var).L(videoSink);
            }
            if ((sg6Var instanceof ty9) && this.s) {
                ((ty9) sg6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            yg6 yg6Var = this.f;
            if (yg6Var != null) {
                ym8 ym8Var = yg6Var.a;
                SurfaceTexture surfaceTexture = ym8Var.a;
                ym8Var.a = null;
                this.f = null;
                yg6Var.c(surfaceTexture);
            }
            this.c = null;
            qkbVar.o(false);
            return;
        }
        this.c = null;
        if (sg6Var != null && !sg6Var.w && (qkbVar == null || qkbVar.E0 != sg6Var)) {
            if (!sg6Var.n && sg6Var != sg6.Q) {
                sg6Var.h();
            } else {
                sg6Var.d();
            }
        }
        yg6 yg6Var2 = this.f;
        if (yg6Var2 != null) {
            ym8 ym8Var2 = yg6Var2.a;
            SurfaceTexture surfaceTexture2 = ym8Var2.a;
            ym8Var2.a = null;
            this.f = null;
            yg6Var2.c(surfaceTexture2);
        }
    }

    @Override
    public final void X(View view) {
        this.h = (tg6) view;
    }

    @Override
    public final void Y() {
        LaunchActivity launchActivity;
        sg6 sg6Var = this.b;
        if (sg6Var != null) {
            int i = sg6Var.e;
            if (!sg6Var.w) {
                if (i != b6f.w0 && (launchActivity = LaunchActivity.N1) != null) {
                    launchActivity.P0(i);
                }
                e T = LaunchActivity.T();
                TL_stories.StoryItem t = gj7.w1(i).S1().t(sg6Var.c, sg6Var.b);
                if (t == null) {
                    t = sg6Var.a;
                }
                if (T != null && t != null && T.getContext() != null) {
                    T.getOrCreateStoryViewer().E(i, T.getContext(), t, null);
                    return;
                }
                xm8 xm8Var = this.a;
                if (xm8Var != null) {
                    xm8Var.b();
                    return;
                }
                return;
            }
        }
        xm8 xm8Var2 = this.a;
        if (xm8Var2 != null) {
            xm8Var2.b();
        }
    }

    @Override
    public final int Z() {
        die dieVar;
        int i;
        tg6 tg6Var;
        sg6 sg6Var = this.b;
        if (sg6Var instanceof ty9) {
            int i2 = ((ty9) sg6Var).a0;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        vg6 vg6Var = this.d;
        if (vg6Var != null && vg6Var.c > 0) {
            return this.d.c;
        }
        qkb qkbVar = this.c;
        if (qkbVar != null && (tg6Var = qkbVar.H0) != null) {
            dieVar = tg6Var.c;
        } else {
            dieVar = null;
        }
        if (dieVar != null && (i = dieVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final yw9 a0() {
        return null;
    }

    @Override
    public final void b() {
        if (!this.y) {
            this.y = true;
            sg6 sg6Var = this.b;
            if (sg6Var != null) {
                sg6Var.F(0.0f);
            }
        }
    }

    @Override
    public final float b0() {
        return 0.0f;
    }

    public final void c(sg6 sg6Var) {
        sg6 sg6Var2 = this.b;
        if (sg6Var2 != sg6Var) {
            if (sg6Var2 instanceof ty9) {
                ((ty9) sg6Var2).b0 = null;
            }
            this.b = sg6Var;
            if (sg6Var instanceof ty9) {
                ((ty9) sg6Var).b0 = new ug6(this, (byte) 0);
            }
        }
    }

    public final void e(boolean z) {
        ekb ekbVar;
        int i;
        qkb qkbVar = this.c;
        if (qkbVar != null && (ekbVar = qkbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            ekbVar.setVisibility(i);
        }
    }

    public final vg6 f() {
        vg6 vg6Var = this.d;
        if (vg6Var == null) {
            vg6 vg6Var2 = new vg6(this);
            this.d = vg6Var2;
            return vg6Var2;
        }
        return vg6Var;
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
    public final void i() {
        if (this.y) {
            this.y = false;
            sg6 sg6Var = this.b;
            if (sg6Var != null) {
                sg6Var.F(1.0f);
            }
        }
    }

    @Override
    public final boolean i0() {
        return false;
    }

    @Override
    public final boolean j0() {
        return true;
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
        e(false);
        if (view == this.h) {
            vg6 vg6Var = this.d;
            if (vg6Var != null) {
                vg6Var.a = null;
            }
            sg6 sg6Var = this.b;
            if ((sg6Var instanceof ny9) && (videoSink = this.n) != null) {
                ((ny9) sg6Var).L(videoSink);
            }
            sg6 sg6Var2 = this.b;
            if ((sg6Var2 instanceof ty9) && this.s) {
                ((ty9) sg6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final int q() {
        return 0;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            sg6 sg6Var = this.b;
            if ((sg6Var instanceof ty9) && this.s) {
                ((ty9) sg6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            yg6 yg6Var = this.f;
            this.f = null;
            if (yg6Var != null) {
                yg6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        vm8 vm8Var = this.e;
        this.e = null;
        vg6 vg6Var = this.d;
        if (vg6Var != null) {
            vg6Var.a = null;
        }
        sg6 sg6Var2 = this.b;
        if ((sg6Var2 instanceof ny9) && (videoSink = this.n) != null) {
            ((ny9) sg6Var2).L(videoSink);
        }
        this.n = null;
        if (vm8Var != null) {
            vm8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final boolean x(boolean z, float f, j7a j7aVar) {
        return false;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void K() {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void l0(int i) {
    }

    @Override
    public final void d0(int i, ArrayList arrayList) {
    }

    @Override
    public final void h0(Canvas canvas, int i, int i2) {
    }
}
