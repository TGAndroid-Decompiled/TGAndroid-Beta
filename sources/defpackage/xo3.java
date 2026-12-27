package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class xo3 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final zp3 c;

    public xo3(zp3 zp3Var, boolean z, byte b) {
        this.a = b;
        this.c = zp3Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                zp3 zp3Var = this.c;
                zp3Var.u3.e();
                if (zp3Var.B1 == animator) {
                    yp3[] yp3VarArr = zp3Var.i0;
                    if (this.b) {
                        yp3VarArr[0].a.i1();
                    } else {
                        vp3 vp3Var = yp3VarArr[0].a;
                        if (vp3Var.k1) {
                            vp3Var.k1 = false;
                            vp3Var.R0(false);
                        }
                    }
                    zp3Var.B1 = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        t7 t7Var;
        byte b = this.a;
        int i2 = 0;
        float f = 0.0f;
        boolean z = this.b;
        zp3 zp3Var = this.c;
        switch (b) {
            case 0:
                zp3Var.u3.e();
                if (zp3Var.B1 == animator) {
                    zp3Var.c5(false, true);
                    if (z) {
                        zp3Var.i0[0].a.i1();
                        oo3 oo3Var = zp3Var.I0;
                        if (oo3Var != null) {
                            oo3Var.setVisibility(8);
                        }
                        zp3Var.w3 = true;
                        Activity parentActivity = zp3Var.getParentActivity();
                        i = ((e) zp3Var).classGuid;
                        an.a3(parentActivity, i);
                        zp3Var.n0.setVisibility(8);
                        ro3 ro3Var = zp3Var.K3;
                        if (ro3Var != null) {
                            ro3Var.setVisibility(8);
                        }
                    } else {
                        zp3Var.x3 = false;
                        gp3 gp3Var = zp3Var.G0;
                        if (gp3Var != null) {
                            gp3Var.setVisibility(8);
                        }
                        mp3 mp3Var = zp3Var.b0;
                        if (mp3Var != null) {
                            mp3Var.d();
                        }
                        gp3 gp3Var2 = zp3Var.G0;
                        if (gp3Var2 != null) {
                            gp3Var2.G0.clear();
                            gp3Var2.L();
                        }
                        vp3 vp3Var = zp3Var.i0[0].a;
                        if (vp3Var.k1) {
                            vp3Var.k1 = false;
                            vp3Var.R0(false);
                        }
                        zp3Var.w3 = false;
                        ro3 ro3Var2 = zp3Var.K3;
                        if (ro3Var2 != null) {
                            ro3Var2.setVisibility(0);
                        }
                    }
                    View view = zp3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    if (z) {
                        f = 1.0f;
                    }
                    zp3Var.f5(f);
                    zp3Var.i0[0].a.setVerticalScrollBarEnabled(true);
                    gp3 gp3Var3 = zp3Var.G0;
                    if (gp3Var3 != null) {
                        gp3Var3.setBackground(null);
                    }
                    zp3Var.B1 = null;
                    return;
                }
                return;
            case 1:
                zp3Var.Y3 = null;
                if (!z && (t7Var = zp3Var.q0) != null) {
                    t7Var.setVisibility(8);
                    return;
                }
                return;
            default:
                zp3Var.M = null;
                zp3Var.O = z;
                if (!z && !zp3Var.P) {
                    zp3Var.I0.setVisibility(8);
                }
                if (!z) {
                    zp3Var.e5(0.0f);
                    zp3Var.D3 = an.M(81.0f);
                } else {
                    zp3Var.D3 = -an.M(81.0f);
                    zp3Var.e5(-zp3Var.y3());
                }
                while (true) {
                    yp3[] yp3VarArr = zp3Var.i0;
                    if (i2 < yp3VarArr.length) {
                        yp3 yp3Var = yp3VarArr[i2];
                        if (yp3Var != null) {
                            yp3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        View view2 = zp3Var.fragmentView;
                        if (view2 != null) {
                            view2.requestLayout();
                            return;
                        }
                        return;
                    }
                }
                break;
        }
    }
}
