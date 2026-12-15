package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class wlb extends AnimatorListenerAdapter {
    public final byte a;
    public final nmb b;

    public wlb(nmb nmbVar, byte b) {
        this.a = b;
        this.b = nmbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ef8 w;
        ib9 ib9Var;
        byte b = this.a;
        nmb nmbVar = this.b;
        ef8 ef8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                kmb kmbVar = nmbVar.t0;
                cmb cmbVar = nmbVar.w;
                if (cmbVar != null) {
                    cmbVar.a(true);
                }
                nmbVar.l();
                nmbVar.J0.e();
                mn9 mn9Var = nmbVar.u1;
                if (mn9Var != null) {
                    mn9Var.b();
                    bm.E2(nmbVar.u1);
                    nmbVar.u1 = null;
                }
                ImageReceiver imageReceiver = kmbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    kmbVar.b = null;
                }
                ImageReceiver imageReceiver2 = kmbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    kmbVar.c.v0(true, true);
                }
                if (kmbVar.d != null && (w = nmbVar.w()) != null && (ib9Var = w.P0.d) != null) {
                    ib9 ib9Var2 = kmbVar.d;
                    ib9Var2.getClass();
                    ib9Var2.c = ib9Var.c;
                    ib9Var2.f = ib9Var.f;
                    ib9Var2.b = ib9Var.b;
                    ib9Var2.a = System.currentTimeMillis();
                    ib9Var2.c();
                }
                k40 k40Var = nmbVar.G0;
                if (k40Var != null) {
                    k40Var.m();
                }
                SurfaceView surfaceView = nmbVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                nmbVar.M();
                try {
                    bm.f3(new x8b(this, (byte) 24));
                } catch (Exception unused) {
                }
                nmbVar.n0 = false;
                nmbVar.d = false;
                ne8 ne8Var = nmbVar.o1;
                if (ne8Var != null) {
                    ne8Var.run();
                    nmbVar.o1 = null;
                    return;
                }
                return;
            case 1:
                nmbVar.I = null;
                nmbVar.a0 = 0.0f;
                nmbVar.e0 = 0.0f;
                dmb dmbVar = nmbVar.o0;
                if (dmbVar != null) {
                    ef8Var = dmbVar.getCurrentPeerView();
                }
                if (ef8Var != null) {
                    ef8Var.invalidate();
                    return;
                }
                return;
            default:
                kmb kmbVar2 = nmbVar.t0;
                nmbVar.V = 1.0f;
                nmbVar.l();
                nmb.x1 = false;
                cmb cmbVar2 = nmbVar.w;
                if (cmbVar2 != null) {
                    cmbVar2.a(true);
                }
                bmb bmbVar = nmbVar.s;
                if (bmbVar != null) {
                    bmbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = kmbVar2.b;
                if (imageReceiver3 != null && !nmbVar.d) {
                    imageReceiver3.v0(true, true);
                    kmbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = kmbVar2.c;
                if (imageReceiver4 != null && !nmbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    kmbVar2.c.v0(true, true);
                    kmbVar2.c = null;
                }
                ef8 w2 = nmbVar.w();
                if (w2 != null) {
                    w2.W0(false);
                }
                pg6 pg6Var = nmbVar.B0;
                if (pg6Var != null) {
                    pg6Var.F((1.0f - nmbVar.W) * nmbVar.V);
                }
                if (nmbVar.w1) {
                    nmbVar.w1 = false;
                    nmbVar.m();
                    bm.g3(new ne8(nmbVar, (byte) 1), 30L);
                } else if (!goa.T) {
                    if (nmbVar.u1 == null && nmbVar.w != null) {
                        mn9 mn9Var2 = new mn9(nmbVar.w.getContext(), nmbVar.s);
                        nmbVar.u1 = mn9Var2;
                        mn9Var2.setAlpha(0.0f);
                        nmbVar.w.addView(nmbVar.u1);
                    }
                    mn9 mn9Var3 = nmbVar.u1;
                    if (mn9Var3 != null) {
                        mn9Var3.setOnClickListener(new mra(this, (byte) 19));
                        nmbVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new gmb(this, (byte) 1)).start();
                    }
                    goa.F(true);
                }
                nmbVar.U();
                nmbVar.J0.e();
                return;
        }
    }
}
