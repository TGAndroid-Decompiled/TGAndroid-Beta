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
        ci9 ci9Var = null;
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
                zk1 zk1Var = (zk1) obj2;
                sbb sbbVar = (sbb) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                gk1 gk1Var = new gk1(zk1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = gk1Var;
                zk1Var.J0.setLoading(true);
                twoStepVerificationActivity.F0(new hk1(zk1Var, sbbVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                m82 m82Var = (m82) obj;
                p82 p82Var = (p82) ((n82) obj2).e;
                ome omeVar = p82Var.O;
                if (i != 5) {
                    return false;
                }
                View I = omeVar.I(m82Var);
                if (I != null) {
                    ci9Var = omeVar.W(I);
                }
                if (ci9Var != null && (b = ci9Var.b()) != -1) {
                    int i2 = b - p82Var.I0;
                    int i3 = p82Var.e0;
                    if (i2 == i3 - 1) {
                        if (i3 < p82Var.b0) {
                            p82Var.d0();
                        } else {
                            p82Var.d.j(m82Var.getTextView());
                        }
                    } else {
                        ci9 N = omeVar.N(b + 1);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof ds8) {
                                ((ds8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                xr8 xr8Var = (xr8) obj;
                as8 as8Var = ((yr8) obj2).d;
                if (i != 5) {
                    return false;
                }
                ome omeVar2 = as8Var.c;
                View I2 = omeVar2.I(xr8Var);
                if (I2 != null) {
                    ci9Var = omeVar2.W(I2);
                }
                if (ci9Var != null && (b2 = ci9Var.b()) != -1) {
                    int i4 = b2 - as8Var.r0;
                    int i5 = as8Var.H;
                    if (i4 == i5 - 1) {
                        if (i5 < as8Var.n) {
                            as8Var.p0();
                        } else {
                            nm.x1(xr8Var.getTextView());
                        }
                    } else {
                        ci9 N2 = as8Var.c.N(b2 + 1);
                        if (N2 != null) {
                            View view2 = N2.a;
                            if (view2 instanceof ds8) {
                                ((ds8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}
