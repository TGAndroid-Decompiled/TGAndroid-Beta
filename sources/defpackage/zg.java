package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class zg implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public zg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int b;
        int b2;
        byte b3 = this.a;
        kg9 kg9Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                ze zeVar = (ze) obj2;
                xg xgVar = (xg) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !zeVar.isShowing()) {
                    return false;
                }
                xgVar.u(zeVar, 0);
                return true;
            case 1:
                yk1 yk1Var = (yk1) obj2;
                z9b z9bVar = (z9b) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                fk1 fk1Var = new fk1(yk1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = fk1Var;
                yk1Var.J0.setLoading(true);
                twoStepVerificationActivity.F0(new gk1(yk1Var, z9bVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                l82 l82Var = (l82) obj;
                o82 o82Var = (o82) ((m82) obj2).e;
                qje qjeVar = o82Var.O;
                if (i != 5) {
                    return false;
                }
                View I = qjeVar.I(l82Var);
                if (I != null) {
                    kg9Var = qjeVar.W(I);
                }
                if (kg9Var != null && (b = kg9Var.b()) != -1) {
                    int i2 = b - o82Var.I0;
                    int i3 = o82Var.e0;
                    if (i2 == i3 - 1) {
                        if (i3 < o82Var.b0) {
                            o82Var.d0();
                        } else {
                            o82Var.d.j(l82Var.getTextView());
                        }
                    } else {
                        kg9 N = qjeVar.N(b + 1);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof lq8) {
                                ((lq8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                fq8 fq8Var = (fq8) obj;
                iq8 iq8Var = ((gq8) obj2).d;
                if (i != 5) {
                    return false;
                }
                qje qjeVar2 = iq8Var.c;
                View I2 = qjeVar2.I(fq8Var);
                if (I2 != null) {
                    kg9Var = qjeVar2.W(I2);
                }
                if (kg9Var != null && (b2 = kg9Var.b()) != -1) {
                    int i4 = b2 - iq8Var.r0;
                    int i5 = iq8Var.H;
                    if (i4 == i5 - 1) {
                        if (i5 < iq8Var.n) {
                            iq8Var.p0();
                        } else {
                            nm.x1(fq8Var.getTextView());
                        }
                    } else {
                        kg9 N2 = iq8Var.c.N(b2 + 1);
                        if (N2 != null) {
                            View view2 = N2.a;
                            if (view2 instanceof lq8) {
                                ((lq8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}
