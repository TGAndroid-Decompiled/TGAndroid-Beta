package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class wgb extends AnimatorListenerAdapter {
    public final byte a;
    public final nhb b;

    public wgb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        xa8 w;
        w69 w69Var;
        byte b = this.a;
        nhb nhbVar = this.b;
        xa8 xa8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                khb khbVar = nhbVar.t0;
                chb chbVar = nhbVar.w;
                if (chbVar != null) {
                    chbVar.a(true);
                }
                nhbVar.l();
                nhbVar.J0.e();
                mj9 mj9Var = nhbVar.u1;
                if (mj9Var != null) {
                    mj9Var.b();
                    gl.C2(nhbVar.u1);
                    nhbVar.u1 = null;
                }
                ImageReceiver imageReceiver = khbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    khbVar.b = null;
                }
                ImageReceiver imageReceiver2 = khbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    khbVar.c.v0(true, true);
                }
                if (khbVar.d != null && (w = nhbVar.w()) != null && (w69Var = w.e1.d) != null) {
                    w69 w69Var2 = khbVar.d;
                    w69Var2.getClass();
                    w69Var2.c = w69Var.c;
                    w69Var2.f = w69Var.f;
                    w69Var2.b = w69Var.b;
                    w69Var2.a = System.currentTimeMillis();
                    w69Var2.c();
                }
                m30 m30Var = nhbVar.G0;
                if (m30Var != null) {
                    m30Var.m();
                }
                SurfaceView surfaceView = nhbVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                nhbVar.M();
                try {
                    gl.d3(new ubb(this, (byte) 11));
                } catch (Exception unused) {
                }
                nhbVar.n0 = false;
                nhbVar.d = false;
                fa8 fa8Var = nhbVar.o1;
                if (fa8Var != null) {
                    fa8Var.run();
                    nhbVar.o1 = null;
                    return;
                }
                return;
            case 1:
                nhbVar.I = null;
                nhbVar.a0 = 0.0f;
                nhbVar.e0 = 0.0f;
                dhb dhbVar = nhbVar.o0;
                if (dhbVar != null) {
                    xa8Var = dhbVar.getCurrentPeerView();
                }
                if (xa8Var != null) {
                    xa8Var.invalidate();
                    return;
                }
                return;
            default:
                khb khbVar2 = nhbVar.t0;
                nhbVar.V = 1.0f;
                nhbVar.l();
                nhb.x1 = false;
                chb chbVar2 = nhbVar.w;
                if (chbVar2 != null) {
                    chbVar2.a(true);
                }
                bhb bhbVar = nhbVar.s;
                if (bhbVar != null) {
                    bhbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = khbVar2.b;
                if (imageReceiver3 != null && !nhbVar.d) {
                    imageReceiver3.v0(true, true);
                    khbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = khbVar2.c;
                if (imageReceiver4 != null && !nhbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    khbVar2.c.v0(true, true);
                    khbVar2.c = null;
                }
                xa8 w2 = nhbVar.w();
                if (w2 != null) {
                    w2.c1(false);
                }
                dd6 dd6Var = nhbVar.B0;
                if (dd6Var != null) {
                    dd6Var.F((1.0f - nhbVar.W) * nhbVar.V);
                }
                if (nhbVar.w1) {
                    nhbVar.w1 = false;
                    nhbVar.m();
                    gl.e3(new fa8(nhbVar, (byte) 1), 30L);
                } else if (!vja.T) {
                    if (nhbVar.u1 == null && nhbVar.w != null) {
                        mj9 mj9Var2 = new mj9(nhbVar.w.getContext(), nhbVar.s);
                        nhbVar.u1 = mj9Var2;
                        mj9Var2.setAlpha(0.0f);
                        nhbVar.w.addView(nhbVar.u1);
                    }
                    mj9 mj9Var3 = nhbVar.u1;
                    if (mj9Var3 != null) {
                        mj9Var3.setOnClickListener(new mxa(this, (byte) 14));
                        nhbVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new ghb(this, (byte) 1)).start();
                    }
                    vja.F(true);
                }
                nhbVar.U();
                nhbVar.J0.e();
                return;
        }
    }
}
