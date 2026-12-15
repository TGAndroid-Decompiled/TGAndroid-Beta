package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class zlb extends AnimatorListenerAdapter {
    public final byte a;
    public final qmb b;

    public zlb(qmb qmbVar, byte b) {
        this.a = b;
        this.b = qmbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ff8 w;
        jb9 jb9Var;
        byte b = this.a;
        qmb qmbVar = this.b;
        ff8 ff8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                nmb nmbVar = qmbVar.t0;
                fmb fmbVar = qmbVar.w;
                if (fmbVar != null) {
                    fmbVar.a(true);
                }
                qmbVar.l();
                qmbVar.J0.e();
                nn9 nn9Var = qmbVar.u1;
                if (nn9Var != null) {
                    nn9Var.b();
                    bm.E2(qmbVar.u1);
                    qmbVar.u1 = null;
                }
                ImageReceiver imageReceiver = nmbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    nmbVar.b = null;
                }
                ImageReceiver imageReceiver2 = nmbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    nmbVar.c.v0(true, true);
                }
                if (nmbVar.d != null && (w = qmbVar.w()) != null && (jb9Var = w.P0.d) != null) {
                    jb9 jb9Var2 = nmbVar.d;
                    jb9Var2.getClass();
                    jb9Var2.c = jb9Var.c;
                    jb9Var2.f = jb9Var.f;
                    jb9Var2.b = jb9Var.b;
                    jb9Var2.a = System.currentTimeMillis();
                    jb9Var2.c();
                }
                k40 k40Var = qmbVar.G0;
                if (k40Var != null) {
                    k40Var.m();
                }
                SurfaceView surfaceView = qmbVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                qmbVar.M();
                try {
                    bm.f3(new y8b(this, (byte) 24));
                } catch (Exception unused) {
                }
                qmbVar.n0 = false;
                qmbVar.d = false;
                oe8 oe8Var = qmbVar.o1;
                if (oe8Var != null) {
                    oe8Var.run();
                    qmbVar.o1 = null;
                    return;
                }
                return;
            case 1:
                qmbVar.I = null;
                qmbVar.a0 = 0.0f;
                qmbVar.e0 = 0.0f;
                gmb gmbVar = qmbVar.o0;
                if (gmbVar != null) {
                    ff8Var = gmbVar.getCurrentPeerView();
                }
                if (ff8Var != null) {
                    ff8Var.invalidate();
                    return;
                }
                return;
            default:
                nmb nmbVar2 = qmbVar.t0;
                qmbVar.V = 1.0f;
                qmbVar.l();
                qmb.x1 = false;
                fmb fmbVar2 = qmbVar.w;
                if (fmbVar2 != null) {
                    fmbVar2.a(true);
                }
                emb embVar = qmbVar.s;
                if (embVar != null) {
                    embVar.invalidate();
                }
                ImageReceiver imageReceiver3 = nmbVar2.b;
                if (imageReceiver3 != null && !qmbVar.d) {
                    imageReceiver3.v0(true, true);
                    nmbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = nmbVar2.c;
                if (imageReceiver4 != null && !qmbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    nmbVar2.c.v0(true, true);
                    nmbVar2.c = null;
                }
                ff8 w2 = qmbVar.w();
                if (w2 != null) {
                    w2.W0(false);
                }
                qg6 qg6Var = qmbVar.B0;
                if (qg6Var != null) {
                    qg6Var.F((1.0f - qmbVar.W) * qmbVar.V);
                }
                if (qmbVar.w1) {
                    qmbVar.w1 = false;
                    qmbVar.m();
                    bm.g3(new oe8(qmbVar, (byte) 1), 30L);
                } else if (!hoa.T) {
                    if (qmbVar.u1 == null && qmbVar.w != null) {
                        nn9 nn9Var2 = new nn9(qmbVar.w.getContext(), qmbVar.s);
                        qmbVar.u1 = nn9Var2;
                        nn9Var2.setAlpha(0.0f);
                        qmbVar.w.addView(qmbVar.u1);
                    }
                    nn9 nn9Var3 = qmbVar.u1;
                    if (nn9Var3 != null) {
                        nn9Var3.setOnClickListener(new nra(this, (byte) 19));
                        qmbVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new jmb(this, (byte) 1)).start();
                    }
                    hoa.F(true);
                }
                qmbVar.U();
                qmbVar.J0.e();
                return;
        }
    }
}
