package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class yj3 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final bl3 c;

    public yj3(bl3 bl3Var, boolean z, byte b) {
        this.a = b;
        this.c = bl3Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                bl3 bl3Var = this.c;
                bl3Var.r3.e();
                if (bl3Var.y1 == animator) {
                    al3[] al3VarArr = bl3Var.f0;
                    if (this.b) {
                        al3VarArr[0].a.f1();
                    } else {
                        xk3 xk3Var = al3VarArr[0].a;
                        if (xk3Var.h1) {
                            xk3Var.h1 = false;
                            xk3Var.M0(false);
                        }
                    }
                    bl3Var.y1 = null;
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
        r7 r7Var;
        byte b = this.a;
        int i2 = 0;
        float f = 0.0f;
        boolean z = this.b;
        bl3 bl3Var = this.c;
        switch (b) {
            case 0:
                bl3Var.r3.e();
                if (bl3Var.y1 == animator) {
                    bl3Var.U4(false, true);
                    if (z) {
                        bl3Var.f0[0].a.f1();
                        pj3 pj3Var = bl3Var.F0;
                        if (pj3Var != null) {
                            pj3Var.setVisibility(8);
                        }
                        bl3Var.t3 = true;
                        Activity parentActivity = bl3Var.getParentActivity();
                        i = ((e) bl3Var).classGuid;
                        hm.V2(parentActivity, i);
                        bl3Var.k0.setVisibility(8);
                        sj3 sj3Var = bl3Var.H3;
                        if (sj3Var != null) {
                            sj3Var.setVisibility(8);
                        }
                    } else {
                        bl3Var.u3 = false;
                        hk3 hk3Var = bl3Var.D0;
                        if (hk3Var != null) {
                            hk3Var.setVisibility(8);
                        }
                        nk3 nk3Var = bl3Var.Y;
                        if (nk3Var != null) {
                            nk3Var.d();
                        }
                        hk3 hk3Var2 = bl3Var.D0;
                        if (hk3Var2 != null) {
                            hk3Var2.D0.clear();
                            hk3Var2.M();
                        }
                        xk3 xk3Var = bl3Var.f0[0].a;
                        if (xk3Var.h1) {
                            xk3Var.h1 = false;
                            xk3Var.M0(false);
                        }
                        bl3Var.t3 = false;
                        sj3 sj3Var2 = bl3Var.H3;
                        if (sj3Var2 != null) {
                            sj3Var2.setVisibility(0);
                        }
                    }
                    View view = bl3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    if (z) {
                        f = 1.0f;
                    }
                    bl3Var.X4(f);
                    bl3Var.f0[0].a.setVerticalScrollBarEnabled(true);
                    hk3 hk3Var3 = bl3Var.D0;
                    if (hk3Var3 != null) {
                        hk3Var3.setBackground(null);
                    }
                    bl3Var.y1 = null;
                    return;
                }
                return;
            case 1:
                bl3Var.V3 = null;
                if (!z && (r7Var = bl3Var.n0) != null) {
                    r7Var.setVisibility(8);
                    return;
                }
                return;
            default:
                bl3Var.J = null;
                bl3Var.L = z;
                if (!z && !bl3Var.M) {
                    bl3Var.F0.setVisibility(8);
                }
                if (!z) {
                    bl3Var.W4(0.0f);
                    bl3Var.A3 = hm.L(81.0f);
                } else {
                    bl3Var.A3 = -hm.L(81.0f);
                    bl3Var.W4(-bl3Var.r3());
                }
                while (true) {
                    al3[] al3VarArr = bl3Var.f0;
                    if (i2 < al3VarArr.length) {
                        al3 al3Var = al3VarArr[i2];
                        if (al3Var != null) {
                            al3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        View view2 = bl3Var.fragmentView;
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
