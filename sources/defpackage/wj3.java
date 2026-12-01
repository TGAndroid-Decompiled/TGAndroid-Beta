package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class wj3 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final yk3 c;

    public wj3(yk3 yk3Var, boolean z, byte b) {
        this.a = b;
        this.c = yk3Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                yk3 yk3Var = this.c;
                yk3Var.r3.e();
                if (yk3Var.y1 == animator) {
                    xk3[] xk3VarArr = yk3Var.f0;
                    if (this.b) {
                        xk3VarArr[0].a.h1();
                    } else {
                        uk3 uk3Var = xk3VarArr[0].a;
                        if (uk3Var.h1) {
                            uk3Var.h1 = false;
                            uk3Var.O0(false);
                        }
                    }
                    yk3Var.y1 = null;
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
        yk3 yk3Var = this.c;
        switch (b) {
            case 0:
                yk3Var.r3.e();
                if (yk3Var.y1 == animator) {
                    yk3Var.T4(false, true);
                    if (z) {
                        yk3Var.f0[0].a.h1();
                        nj3 nj3Var = yk3Var.F0;
                        if (nj3Var != null) {
                            nj3Var.setVisibility(8);
                        }
                        yk3Var.t3 = true;
                        Activity parentActivity = yk3Var.getParentActivity();
                        i = ((e) yk3Var).classGuid;
                        gl.W2(parentActivity, i);
                        yk3Var.k0.setVisibility(8);
                        qj3 qj3Var = yk3Var.H3;
                        if (qj3Var != null) {
                            qj3Var.setVisibility(8);
                        }
                    } else {
                        yk3Var.u3 = false;
                        fk3 fk3Var = yk3Var.D0;
                        if (fk3Var != null) {
                            fk3Var.setVisibility(8);
                        }
                        lk3 lk3Var = yk3Var.Y;
                        if (lk3Var != null) {
                            lk3Var.d();
                        }
                        fk3 fk3Var2 = yk3Var.D0;
                        if (fk3Var2 != null) {
                            fk3Var2.D0.clear();
                            fk3Var2.L();
                        }
                        uk3 uk3Var = yk3Var.f0[0].a;
                        if (uk3Var.h1) {
                            uk3Var.h1 = false;
                            uk3Var.O0(false);
                        }
                        yk3Var.t3 = false;
                        qj3 qj3Var2 = yk3Var.H3;
                        if (qj3Var2 != null) {
                            qj3Var2.setVisibility(0);
                        }
                    }
                    View view = yk3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    if (z) {
                        f = 1.0f;
                    }
                    yk3Var.W4(f);
                    yk3Var.f0[0].a.setVerticalScrollBarEnabled(true);
                    fk3 fk3Var3 = yk3Var.D0;
                    if (fk3Var3 != null) {
                        fk3Var3.setBackground(null);
                    }
                    yk3Var.y1 = null;
                    return;
                }
                return;
            case 1:
                yk3Var.V3 = null;
                if (!z && (r7Var = yk3Var.n0) != null) {
                    r7Var.setVisibility(8);
                    return;
                }
                return;
            default:
                yk3Var.J = null;
                yk3Var.L = z;
                if (!z && !yk3Var.M) {
                    yk3Var.F0.setVisibility(8);
                }
                if (!z) {
                    yk3Var.V4(0.0f);
                    yk3Var.A3 = gl.M(81.0f);
                } else {
                    yk3Var.A3 = -gl.M(81.0f);
                    yk3Var.V4(-yk3Var.q3());
                }
                while (true) {
                    xk3[] xk3VarArr = yk3Var.f0;
                    if (i2 < xk3VarArr.length) {
                        xk3 xk3Var = xk3VarArr[i2];
                        if (xk3Var != null) {
                            xk3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        View view2 = yk3Var.fragmentView;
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
