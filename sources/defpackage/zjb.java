package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class zjb extends AnimatorListenerAdapter {
    public final byte a;
    public final qkb b;

    public zjb(qkb qkbVar, byte b) {
        this.a = b;
        this.b = qkbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        bf8 x;
        ua9 ua9Var;
        byte b = this.a;
        qkb qkbVar = this.b;
        bf8 bf8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                nkb nkbVar = qkbVar.w0;
                fkb fkbVar = qkbVar.w;
                if (fkbVar != null) {
                    fkbVar.a(true);
                }
                qkbVar.l();
                qkbVar.M0.e();
                tm9 tm9Var = qkbVar.x1;
                if (tm9Var != null) {
                    tm9Var.b();
                    nm.F2(qkbVar.x1);
                    qkbVar.x1 = null;
                }
                ImageReceiver imageReceiver = nkbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.t0(true, true);
                    nkbVar.b = null;
                }
                ImageReceiver imageReceiver2 = nkbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    nkbVar.c.t0(true, true);
                }
                if (nkbVar.d != null && (x = qkbVar.x()) != null && (ua9Var = x.S0.d) != null) {
                    ua9 ua9Var2 = nkbVar.d;
                    ua9Var2.getClass();
                    ua9Var2.c = ua9Var.c;
                    ua9Var2.f = ua9Var.f;
                    ua9Var2.b = ua9Var.b;
                    ua9Var2.a = System.currentTimeMillis();
                    ua9Var2.c();
                }
                d50 d50Var = qkbVar.J0;
                if (d50Var != null) {
                    d50Var.m();
                }
                SurfaceView surfaceView = qkbVar.G0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                qkbVar.M();
                try {
                    nm.h3(new ghb(this, (byte) 6));
                } catch (Exception unused) {
                }
                qkbVar.q0 = false;
                qkbVar.d = false;
                le8 le8Var = qkbVar.r1;
                if (le8Var != null) {
                    le8Var.run();
                    qkbVar.r1 = null;
                    return;
                }
                return;
            case 1:
                qkbVar.L = null;
                qkbVar.d0 = 0.0f;
                qkbVar.h0 = 0.0f;
                gkb gkbVar = qkbVar.r0;
                if (gkbVar != null) {
                    bf8Var = gkbVar.getCurrentPeerView();
                }
                if (bf8Var != null) {
                    bf8Var.invalidate();
                    return;
                }
                return;
            default:
                nkb nkbVar2 = qkbVar.w0;
                qkbVar.Y = 1.0f;
                qkbVar.l();
                qkb.A1 = false;
                fkb fkbVar2 = qkbVar.w;
                if (fkbVar2 != null) {
                    fkbVar2.a(true);
                }
                ekb ekbVar = qkbVar.s;
                if (ekbVar != null) {
                    ekbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = nkbVar2.b;
                if (imageReceiver3 != null && !qkbVar.d) {
                    imageReceiver3.t0(true, true);
                    nkbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = nkbVar2.c;
                if (imageReceiver4 != null && !qkbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    nkbVar2.c.t0(true, true);
                    nkbVar2.c = null;
                }
                bf8 x2 = qkbVar.x();
                if (x2 != null) {
                    x2.W0(false);
                }
                sg6 sg6Var = qkbVar.E0;
                if (sg6Var != null) {
                    sg6Var.F((1.0f - qkbVar.Z) * qkbVar.Y);
                }
                if (qkbVar.z1) {
                    qkbVar.z1 = false;
                    qkbVar.n();
                    nm.i3(new le8(qkbVar, (byte) 1), 30L);
                } else if (!fna.S) {
                    if (qkbVar.x1 == null && qkbVar.w != null) {
                        tm9 tm9Var2 = new tm9(qkbVar.w.getContext(), qkbVar.s);
                        qkbVar.x1 = tm9Var2;
                        tm9Var2.setAlpha(0.0f);
                        qkbVar.w.addView(qkbVar.x1);
                    }
                    tm9 tm9Var3 = qkbVar.x1;
                    if (tm9Var3 != null) {
                        tm9Var3.setOnClickListener(new dja(this, (byte) 23));
                        qkbVar.x1.animate().alpha(1.0f).setDuration(150L).setListener(new jkb(this, (byte) 1)).start();
                    }
                    fna.H(true);
                }
                qkbVar.U();
                qkbVar.M0.e();
                return;
        }
    }
}
