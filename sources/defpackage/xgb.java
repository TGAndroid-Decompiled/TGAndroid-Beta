package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class xgb extends AnimatorListenerAdapter {
    public final byte a;
    public final ohb b;

    public xgb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ya8 w;
        y69 y69Var;
        byte b = this.a;
        ohb ohbVar = this.b;
        ya8 ya8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                lhb lhbVar = ohbVar.t0;
                dhb dhbVar = ohbVar.w;
                if (dhbVar != null) {
                    dhbVar.a(true);
                }
                ohbVar.l();
                ohbVar.J0.e();
                mj9 mj9Var = ohbVar.u1;
                if (mj9Var != null) {
                    mj9Var.b();
                    gl.C2(ohbVar.u1);
                    ohbVar.u1 = null;
                }
                ImageReceiver imageReceiver = lhbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    lhbVar.b = null;
                }
                ImageReceiver imageReceiver2 = lhbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    lhbVar.c.v0(true, true);
                }
                if (lhbVar.d != null && (w = ohbVar.w()) != null && (y69Var = w.e1.d) != null) {
                    y69 y69Var2 = lhbVar.d;
                    y69Var2.getClass();
                    y69Var2.c = y69Var.c;
                    y69Var2.f = y69Var.f;
                    y69Var2.b = y69Var.b;
                    y69Var2.a = System.currentTimeMillis();
                    y69Var2.c();
                }
                m30 m30Var = ohbVar.G0;
                if (m30Var != null) {
                    m30Var.m();
                }
                SurfaceView surfaceView = ohbVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                ohbVar.M();
                try {
                    gl.d3(new pbb(this, (byte) 13));
                } catch (Exception unused) {
                }
                ohbVar.n0 = false;
                ohbVar.d = false;
                ga8 ga8Var = ohbVar.o1;
                if (ga8Var != null) {
                    ga8Var.run();
                    ohbVar.o1 = null;
                    return;
                }
                return;
            case 1:
                ohbVar.I = null;
                ohbVar.a0 = 0.0f;
                ohbVar.e0 = 0.0f;
                ehb ehbVar = ohbVar.o0;
                if (ehbVar != null) {
                    ya8Var = ehbVar.getCurrentPeerView();
                }
                if (ya8Var != null) {
                    ya8Var.invalidate();
                    return;
                }
                return;
            default:
                lhb lhbVar2 = ohbVar.t0;
                ohbVar.V = 1.0f;
                ohbVar.l();
                ohb.x1 = false;
                dhb dhbVar2 = ohbVar.w;
                if (dhbVar2 != null) {
                    dhbVar2.a(true);
                }
                chb chbVar = ohbVar.s;
                if (chbVar != null) {
                    chbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = lhbVar2.b;
                if (imageReceiver3 != null && !ohbVar.d) {
                    imageReceiver3.v0(true, true);
                    lhbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = lhbVar2.c;
                if (imageReceiver4 != null && !ohbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    lhbVar2.c.v0(true, true);
                    lhbVar2.c = null;
                }
                ya8 w2 = ohbVar.w();
                if (w2 != null) {
                    w2.c1(false);
                }
                cd6 cd6Var = ohbVar.B0;
                if (cd6Var != null) {
                    cd6Var.F((1.0f - ohbVar.W) * ohbVar.V);
                }
                if (ohbVar.w1) {
                    ohbVar.w1 = false;
                    ohbVar.m();
                    gl.e3(new ga8(ohbVar, (byte) 1), 30L);
                } else if (!wja.T) {
                    if (ohbVar.u1 == null && ohbVar.w != null) {
                        mj9 mj9Var2 = new mj9(ohbVar.w.getContext(), ohbVar.s);
                        ohbVar.u1 = mj9Var2;
                        mj9Var2.setAlpha(0.0f);
                        ohbVar.w.addView(ohbVar.u1);
                    }
                    mj9 mj9Var3 = ohbVar.u1;
                    if (mj9Var3 != null) {
                        mj9Var3.setOnClickListener(new nxa(this, (byte) 14));
                        ohbVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new hhb(this, (byte) 1)).start();
                    }
                    wja.F(true);
                }
                ohbVar.U();
                ohbVar.J0.e();
                return;
        }
    }
}
