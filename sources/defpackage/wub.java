package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class wub extends AnimatorListenerAdapter {
    public final byte a;
    public final nvb b;

    public wub(nvb nvbVar, byte b) {
        this.a = b;
        this.b = nvbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        jm8 w;
        aj9 aj9Var;
        byte b = this.a;
        nvb nvbVar = this.b;
        jm8 jm8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                kvb kvbVar = nvbVar.w0;
                cvb cvbVar = nvbVar.w;
                if (cvbVar != null) {
                    cvbVar.a(true);
                }
                nvbVar.l();
                nvbVar.M0.e();
                ev9 ev9Var = nvbVar.x1;
                if (ev9Var != null) {
                    ev9Var.b();
                    cn.F2(nvbVar.x1);
                    nvbVar.x1 = null;
                }
                ImageReceiver imageReceiver = kvbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.u0(true, true);
                    kvbVar.b = null;
                }
                ImageReceiver imageReceiver2 = kvbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    kvbVar.c.u0(true, true);
                }
                if (kvbVar.d != null && (w = nvbVar.w()) != null && (aj9Var = w.S0.d) != null) {
                    aj9 aj9Var2 = kvbVar.d;
                    aj9Var2.getClass();
                    aj9Var2.c = aj9Var.c;
                    aj9Var2.f = aj9Var.f;
                    aj9Var2.b = aj9Var.b;
                    aj9Var2.a = System.currentTimeMillis();
                    aj9Var2.c();
                }
                u50 u50Var = nvbVar.J0;
                if (u50Var != null) {
                    u50Var.m();
                }
                SurfaceView surfaceView = nvbVar.G0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                nvbVar.M();
                try {
                    cn.g3(new tsb(this, (byte) 5));
                } catch (Exception unused) {
                }
                nvbVar.q0 = false;
                nvbVar.d = false;
                tl8 tl8Var = nvbVar.r1;
                if (tl8Var != null) {
                    tl8Var.run();
                    nvbVar.r1 = null;
                    return;
                }
                return;
            case 1:
                nvbVar.L = null;
                nvbVar.d0 = 0.0f;
                nvbVar.h0 = 0.0f;
                dvb dvbVar = nvbVar.r0;
                if (dvbVar != null) {
                    jm8Var = dvbVar.getCurrentPeerView();
                }
                if (jm8Var != null) {
                    jm8Var.invalidate();
                    return;
                }
                return;
            default:
                kvb kvbVar2 = nvbVar.w0;
                nvbVar.Y = 1.0f;
                nvbVar.l();
                nvb.A1 = false;
                cvb cvbVar2 = nvbVar.w;
                if (cvbVar2 != null) {
                    cvbVar2.a(true);
                }
                bvb bvbVar = nvbVar.s;
                if (bvbVar != null) {
                    bvbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = kvbVar2.b;
                if (imageReceiver3 != null && !nvbVar.d) {
                    imageReceiver3.u0(true, true);
                    kvbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = kvbVar2.c;
                if (imageReceiver4 != null && !nvbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    kvbVar2.c.u0(true, true);
                    kvbVar2.c = null;
                }
                jm8 w2 = nvbVar.w();
                if (w2 != null) {
                    w2.W0(false);
                }
                cn6 cn6Var = nvbVar.E0;
                if (cn6Var != null) {
                    cn6Var.F((1.0f - nvbVar.Z) * nvbVar.Y);
                }
                if (nvbVar.z1) {
                    nvbVar.z1 = false;
                    nvbVar.n();
                    cn.h3(new tl8(nvbVar, (byte) 1), 30L);
                } else if (!xwa.S) {
                    if (nvbVar.x1 == null && nvbVar.w != null) {
                        ev9 ev9Var2 = new ev9(nvbVar.w.getContext(), nvbVar.s);
                        nvbVar.x1 = ev9Var2;
                        ev9Var2.setAlpha(0.0f);
                        nvbVar.w.addView(nvbVar.x1);
                    }
                    ev9 ev9Var3 = nvbVar.x1;
                    if (ev9Var3 != null) {
                        ev9Var3.setOnClickListener(new usa(this, (byte) 23));
                        nvbVar.x1.animate().alpha(1.0f).setDuration(150L).setListener(new gvb(this, (byte) 1)).start();
                    }
                    xwa.H(true);
                }
                nvbVar.U();
                nvbVar.M0.e();
                return;
        }
    }
}
