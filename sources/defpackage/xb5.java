package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;
public final class xb5 implements Runnable {
    public final byte a;
    public final Object b;

    public xb5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        iy5 iy5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yb5 yb5Var = (yb5) obj;
                yb5Var.b.h3.O(true);
                yb5Var.a0(true);
                return;
            case 1:
                gc5 gc5Var = (gc5) obj;
                gc5Var.p = false;
                if (gc5Var.e != 0) {
                    gc5Var.j();
                    if (gc5Var.q) {
                        gc5Var.q = false;
                        gc5Var.b();
                        return;
                    }
                    if (gc5Var.e == 3) {
                        gc5Var.d();
                    } else {
                        gc5Var.c();
                    }
                    gc5Var.a.invalidate();
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) gc5Var.b.a;
                    boolean z = ChatAttachAlertPhotoLayout.W1;
                    chatAttachAlertPhotoLayout.X0();
                    chatAttachAlertPhotoLayout.o();
                    return;
                }
                return;
            case 2:
                gf5 gf5Var = (gf5) obj;
                vf5 vf5Var = gf5Var.f;
                td5 td5Var = vf5Var.h1;
                tt5 tt5Var = gf5Var.d;
                if (tt5Var != null) {
                    td5Var.L0 = tt5Var;
                    td5Var.r1 = null;
                    td5Var.s1 = null;
                    gf5Var.d = null;
                }
                TLRPC.Chat M0 = mj7.s1(vf5Var.j1.a).M0(Long.valueOf(-gf5Var.e));
                tt5 a = tt5.a(0, M0);
                tt5 a2 = tt5.a(1, M0);
                if (tt5.e(gf5Var.b) == null) {
                    a2 = tt5.e(gf5Var.c);
                }
                td5Var.setCreateThumbFromParent(false);
                td5Var.H(null, a, a2, true);
                gf5Var.c = null;
                gf5Var.b = null;
                bm.Y3(vf5Var.F1);
                gf5Var.a(1.0f);
                return;
            case 3:
                wb wbVar = ((jf5) obj).g;
                if (wbVar != null) {
                    wbVar.invalidate();
                    return;
                }
                return;
            case 4:
                ((xf5) obj).invalidate();
                return;
            case 5:
                hg5 hg5Var = (hg5) obj;
                GroupCallMessage groupCallMessage = hg5Var.I;
                if (groupCallMessage != null) {
                    hg5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    hg5Var.b.a(hg5Var.I.isSendError(), true);
                    return;
                }
                return;
            case 6:
                ((wg5) obj).requestLayout();
                return;
            case 7:
                ((dh5) obj).h(true);
                return;
            case 8:
                mh5 mh5Var = (mh5) obj;
                int i = mh5.W;
                nh5 nh5Var = mh5Var.V;
                kh5 kh5Var = nh5Var.b;
                if (kh5Var != null) {
                    if (kh5Var.a.contains(mh5Var) || nh5Var.b.c.contains(mh5Var)) {
                        nh5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                xh5 xh5Var = (xh5) obj;
                xh5Var.Q0 = null;
                xh5Var.setVisibleParticipant(true);
                return;
            case 10:
                hj5 hj5Var = (hj5) obj;
                hj5Var.x = null;
                hj5Var.y = null;
                hj5Var.E = null;
                hj5Var.F = null;
                hj5Var.H = null;
                hj5Var.G = null;
                hj5Var.I = 0.0d;
                hj5Var.f0(false, true);
                hj5Var.d.n(null, null, hj5Var.r, null);
                hj5Var.f.setAnimation(hj5Var.Q);
                hj5Var.Q.I(0);
                return;
            case 11:
                zu2.u(null, 2131749099, m41.b0(((rj5) obj).c), 2131624000, 36);
                return;
            case 12:
                vl3 vl3Var = ((b6a) ((ol5) obj)).f0;
                if (!vl3Var.x0.canScrollVertically(-1)) {
                    vl3Var.w0.g1(0, 0);
                    return;
                }
                return;
            case 13:
                ((sm5) obj).b.a();
                return;
            case 14:
                ln0 ln0Var = (ln0) obj;
                Utilities.g.b(new pj4(ln0Var, new ArrayList(((ym5) ln0Var.c).f), ((ym5) ln0Var.c).r, (byte) 22));
                return;
            case 15:
                ((xl4) obj).w();
                return;
            case 16:
                HttpGetFileTask.b((HttpGetFileTask) obj);
                return;
            case 17:
                ((d83) obj).requestLayout();
                return;
            case 18:
                ((st5) ((uk) obj).b).e(null);
                return;
            case 19:
                ((ImageReceiver) obj).invalidate();
                return;
            case 20:
                ov5 ov5Var = (ov5) obj;
                hb9 hb9Var = ov5Var.l1;
                if (ov5Var.n1) {
                    hb9Var.getAnimatedDrawable().G(0);
                    hb9Var.setAnimation(ov5Var.o1);
                    hb9Var.d();
                    return;
                }
                return;
            case 21:
                jy5 jy5Var = (jy5) obj;
                iy5 iy5Var2 = jy5Var.J;
                int i2 = eyb.X5;
                int v0 = eyb.v0(null, i2, false);
                int i3 = iy5.E;
                iy5Var2.a(2131231542, 17, v0, true);
                jy5Var.J.c();
                iy5 iy5Var3 = jy5Var.J;
                iy5Var3.b(iy5Var3.w, 23, true);
                jy5Var.J.d();
                Intro.a(eyb.v0(null, i2, false));
                return;
            case 22:
                long currentTimeMillis = System.currentTimeMillis();
                jy5 jy5Var2 = (jy5) ((hy5) obj).b;
                Intro.setPage(jy5Var2.I);
                Intro.setDate(((float) (currentTimeMillis - jy5Var2.K)) / 1000.0f);
                Intro.onDrawFrame(0);
                iy5 iy5Var4 = jy5Var2.J;
                if (iy5Var4 != null && iy5Var4.isAlive() && (eGLDisplay = (iy5Var = jy5Var2.J).c) != null && (eGLSurface = iy5Var.f) != null) {
                    try {
                        iy5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 23:
                jy5 jy5Var3 = (jy5) ((xv0) obj).c;
                jy5Var3.presentFragment(new lo6(), true);
                jy5Var3.N = true;
                return;
            case 24:
                ((iy5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 25:
                sy5 sy5Var = (sy5) obj;
                sy5Var.f.e.smoothScrollTo(0, sy5Var.getHeight());
                return;
            case 26:
                ((VideoFrame.I420Buffer) obj).release();
                return;
            case 27:
                pn4 pn4Var = (pn4) obj;
                f46 f46Var = (f46) pn4Var.c;
                if (f46Var == f46.b) {
                    pn4Var.a(f46.a, true);
                    return;
                } else if (f46Var == f46.c) {
                    pn4Var.a(f46.d, true);
                    return;
                } else {
                    return;
                }
            case 28:
                y46 y46Var = ((zk8) obj).B1;
                if (y46Var != null) {
                    y46Var.D0();
                    return;
                }
                return;
            default:
                ((u11) obj).b();
                return;
        }
    }
}
