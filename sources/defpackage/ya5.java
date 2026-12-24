package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;
public final class ya5 implements Runnable {
    public final byte a;
    public final Object b;

    public ya5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        vy5 vy5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ls7) obj).dismiss();
                return;
            case 1:
                gc5 gc5Var = (gc5) obj;
                gc5Var.b.g3.O(true);
                gc5Var.Z(true);
                return;
            case 2:
                pc5 pc5Var = (pc5) obj;
                pc5Var.p = false;
                if (pc5Var.e != 0) {
                    pc5Var.n();
                    if (pc5Var.q) {
                        pc5Var.q = false;
                        pc5Var.c();
                        return;
                    }
                    if (pc5Var.e == 3) {
                        pc5Var.e();
                    } else {
                        pc5Var.d();
                    }
                    pc5Var.a.invalidate();
                    pc5Var.b.w();
                    return;
                }
                return;
            case 3:
                tf5 tf5Var = (tf5) obj;
                jg5 jg5Var = tf5Var.f;
                fe5 fe5Var = jg5Var.h1;
                gu5 gu5Var = tf5Var.d;
                if (gu5Var != null) {
                    fe5Var.L0 = gu5Var;
                    fe5Var.r1 = null;
                    fe5Var.s1 = null;
                    tf5Var.d = null;
                }
                TLRPC.Chat M0 = pk7.u1(jg5Var.j1.a).M0(Long.valueOf(-tf5Var.e));
                gu5 a = gu5.a(0, M0);
                gu5 a2 = gu5.a(1, M0);
                if (gu5.e(tf5Var.b) == null) {
                    a2 = gu5.e(tf5Var.c);
                }
                fe5Var.setCreateThumbFromParent(false);
                fe5Var.H(null, a, a2, true);
                tf5Var.c = null;
                tf5Var.b = null;
                bm.Z3(jg5Var.F1);
                tf5Var.a(1.0f);
                return;
            case 4:
                wb wbVar = ((xf5) obj).g;
                if (wbVar != null) {
                    wbVar.invalidate();
                    return;
                }
                return;
            case 5:
                ((lg5) obj).invalidate();
                return;
            case 6:
                vg5 vg5Var = (vg5) obj;
                GroupCallMessage groupCallMessage = vg5Var.I;
                if (groupCallMessage != null) {
                    vg5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    vg5Var.b.a(vg5Var.I.isSendError(), true);
                    return;
                }
                return;
            case 7:
                ((jh5) obj).requestLayout();
                return;
            case 8:
                ((qh5) obj).h(true);
                return;
            case 9:
                zh5 zh5Var = (zh5) obj;
                int i = zh5.W;
                ai5 ai5Var = zh5Var.V;
                xh5 xh5Var = ai5Var.b;
                if (xh5Var != null) {
                    if (xh5Var.a.contains(zh5Var) || ai5Var.b.c.contains(zh5Var)) {
                        ai5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ki5 ki5Var = (ki5) obj;
                ki5Var.Q0 = null;
                ki5Var.setVisibleParticipant(true);
                return;
            case 11:
                uj5 uj5Var = (uj5) obj;
                uj5Var.x = null;
                uj5Var.y = null;
                uj5Var.E = null;
                uj5Var.F = null;
                uj5Var.H = null;
                uj5Var.G = null;
                uj5Var.I = 0.0d;
                uj5Var.e0(false, true);
                uj5Var.d.n(null, null, uj5Var.r, null);
                uj5Var.f.setAnimation(uj5Var.Q);
                uj5Var.Q.I(0);
                return;
            case 12:
                xu2.u(null, 2131749050, j41.b0(((fk5) obj).c), 2131624000, 36);
                return;
            case 13:
                ul3 ul3Var = ((z7a) ((bm5) obj)).f0;
                if (!ul3Var.x0.canScrollVertically(-1)) {
                    ul3Var.w0.g1(0, 0);
                    return;
                }
                return;
            case 14:
                ((fn5) obj).b.a();
                return;
            case 15:
                jn0 jn0Var = (jn0) obj;
                Utilities.g.b(new ui4(jn0Var, new ArrayList(((ln5) jn0Var.c).f), ((ln5) jn0Var.c).r, (byte) 24));
                return;
            case 16:
                ((pr4) obj).w();
                return;
            case 17:
                HttpGetFileTask.b((HttpGetFileTask) obj);
                return;
            case 18:
                ((y73) obj).requestLayout();
                return;
            case 19:
                ((fu5) ((uk) obj).b).e(null);
                return;
            case 20:
                aw5 aw5Var = (aw5) obj;
                fd9 fd9Var = aw5Var.l1;
                if (aw5Var.n1) {
                    fd9Var.getAnimatedDrawable().G(0);
                    fd9Var.setAnimation(aw5Var.o1);
                    fd9Var.d();
                    return;
                }
                return;
            case 21:
                wy5 wy5Var = (wy5) obj;
                vy5 vy5Var2 = wy5Var.J;
                int i2 = p0c.X5;
                int v0 = p0c.v0(null, i2, false);
                int i3 = vy5.E;
                vy5Var2.a(2131231544, 17, v0, true);
                wy5Var.J.c();
                vy5 vy5Var3 = wy5Var.J;
                vy5Var3.b(vy5Var3.w, 23, true);
                wy5Var.J.d();
                Intro.a(p0c.v0(null, i2, false));
                return;
            case 22:
                long currentTimeMillis = System.currentTimeMillis();
                wy5 wy5Var2 = (wy5) ((uy5) obj).b;
                Intro.setPage(wy5Var2.I);
                Intro.setDate(((float) (currentTimeMillis - wy5Var2.K)) / 1000.0f);
                Intro.onDrawFrame(0);
                vy5 vy5Var4 = wy5Var2.J;
                if (vy5Var4 != null && vy5Var4.isAlive() && (eGLDisplay = (vy5Var = wy5Var2.J).c) != null && (eGLSurface = vy5Var.f) != null) {
                    try {
                        vy5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 23:
                wy5 wy5Var3 = (wy5) ((tv0) obj).c;
                wy5Var3.presentFragment(new cp6(), true);
                wy5Var3.N = true;
                return;
            case 24:
                ((vy5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 25:
                fz5 fz5Var = (fz5) obj;
                fz5Var.f.e.smoothScrollTo(0, fz5Var.getHeight());
                return;
            case 26:
                ((VideoFrame.I420Buffer) obj).release();
                return;
            case 27:
                ln4 ln4Var = (ln4) obj;
                s46 s46Var = (s46) ln4Var.c;
                if (s46Var == s46.b) {
                    ln4Var.a(s46.a, true);
                    return;
                } else if (s46Var == s46.c) {
                    ln4Var.a(s46.d, true);
                    return;
                } else {
                    return;
                }
            case 28:
                m56 m56Var = ((sm8) obj).C1;
                if (m56Var != null) {
                    m56Var.E0();
                    return;
                }
                return;
            default:
                ((r11) obj).b();
                return;
        }
    }
}
