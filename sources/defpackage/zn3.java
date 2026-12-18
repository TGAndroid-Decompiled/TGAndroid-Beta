package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class zn3 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final bp3 c;

    public zn3(bp3 bp3Var, boolean z, byte b) {
        this.a = b;
        this.c = bp3Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                bp3 bp3Var = this.c;
                bp3Var.u3.e();
                if (bp3Var.B1 == animator) {
                    ap3[] ap3VarArr = bp3Var.i0;
                    if (this.b) {
                        ap3VarArr[0].a.h1();
                    } else {
                        xo3 xo3Var = ap3VarArr[0].a;
                        if (xo3Var.k1) {
                            xo3Var.k1 = false;
                            xo3Var.Q0(false);
                        }
                    }
                    bp3Var.B1 = null;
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
        bp3 bp3Var = this.c;
        switch (b) {
            case 0:
                bp3Var.u3.e();
                if (bp3Var.B1 == animator) {
                    bp3Var.c5(false, true);
                    if (z) {
                        bp3Var.i0[0].a.h1();
                        qn3 qn3Var = bp3Var.I0;
                        if (qn3Var != null) {
                            qn3Var.setVisibility(8);
                        }
                        bp3Var.w3 = true;
                        Activity parentActivity = bp3Var.getParentActivity();
                        i = ((e) bp3Var).classGuid;
                        cm.Y2(parentActivity, i);
                        bp3Var.n0.setVisibility(8);
                        tn3 tn3Var = bp3Var.K3;
                        if (tn3Var != null) {
                            tn3Var.setVisibility(8);
                        }
                    } else {
                        bp3Var.x3 = false;
                        io3 io3Var = bp3Var.G0;
                        if (io3Var != null) {
                            io3Var.setVisibility(8);
                        }
                        oo3 oo3Var = bp3Var.b0;
                        if (oo3Var != null) {
                            oo3Var.d();
                        }
                        io3 io3Var2 = bp3Var.G0;
                        if (io3Var2 != null) {
                            io3Var2.G0.clear();
                            io3Var2.L();
                        }
                        xo3 xo3Var = bp3Var.i0[0].a;
                        if (xo3Var.k1) {
                            xo3Var.k1 = false;
                            xo3Var.Q0(false);
                        }
                        bp3Var.w3 = false;
                        tn3 tn3Var2 = bp3Var.K3;
                        if (tn3Var2 != null) {
                            tn3Var2.setVisibility(0);
                        }
                    }
                    View view = bp3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    if (z) {
                        f = 1.0f;
                    }
                    bp3Var.f5(f);
                    bp3Var.i0[0].a.setVerticalScrollBarEnabled(true);
                    io3 io3Var3 = bp3Var.G0;
                    if (io3Var3 != null) {
                        io3Var3.setBackground(null);
                    }
                    bp3Var.B1 = null;
                    return;
                }
                return;
            case 1:
                bp3Var.Y3 = null;
                if (!z && (t7Var = bp3Var.q0) != null) {
                    t7Var.setVisibility(8);
                    return;
                }
                return;
            default:
                bp3Var.M = null;
                bp3Var.O = z;
                if (!z && !bp3Var.P) {
                    bp3Var.I0.setVisibility(8);
                }
                if (!z) {
                    bp3Var.e5(0.0f);
                    bp3Var.D3 = cm.M(81.0f);
                } else {
                    bp3Var.D3 = -cm.M(81.0f);
                    bp3Var.e5(-bp3Var.y3());
                }
                while (true) {
                    ap3[] ap3VarArr = bp3Var.i0;
                    if (i2 < ap3VarArr.length) {
                        ap3 ap3Var = ap3VarArr[i2];
                        if (ap3Var != null) {
                            ap3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        View view2 = bp3Var.fragmentView;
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
