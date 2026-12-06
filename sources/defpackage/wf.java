package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wf implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public wf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int b;
        int b2;
        byte b3 = this.a;
        ef9 ef9Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                wd wdVar = (wd) obj2;
                uf ufVar = (uf) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !wdVar.isShowing()) {
                    return false;
                }
                ufVar.r(wdVar, 0);
                return true;
            case 1:
                pk1 pk1Var = (pk1) obj2;
                l9b l9bVar = (l9b) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                wj1 wj1Var = new wj1(pk1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = wj1Var;
                pk1Var.G0.setLoading(true);
                twoStepVerificationActivity.x0(new xj1(pk1Var, l9bVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                r82 r82Var = (r82) obj;
                t82 t82Var = (t82) ((v30) obj2).e;
                iwb iwbVar = t82Var.L;
                if (i != 5) {
                    return false;
                }
                View G = iwbVar.G(r82Var);
                if (G != null) {
                    ef9Var = iwbVar.U(G);
                }
                if (ef9Var != null && (b = ef9Var.b()) != -1) {
                    int i2 = b - t82Var.F0;
                    int i3 = t82Var.b0;
                    if (i2 == i3 - 1) {
                        if (i3 < t82Var.V) {
                            t82Var.c0();
                        } else {
                            t82Var.d.j(r82Var.getTextView());
                        }
                    } else {
                        ef9 L = iwbVar.L(b + 1);
                        if (L != null) {
                            View view = L.a;
                            if (view instanceof to8) {
                                ((to8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                no8 no8Var = (no8) obj;
                qo8 qo8Var = ((oo8) obj2).d;
                if (i != 5) {
                    return false;
                }
                iwb iwbVar2 = qo8Var.c;
                View G2 = iwbVar2.G(no8Var);
                if (G2 != null) {
                    ef9Var = iwbVar2.U(G2);
                }
                if (ef9Var != null && (b2 = ef9Var.b()) != -1) {
                    int i4 = b2 - qo8Var.o0;
                    int i5 = qo8Var.E;
                    if (i4 == i5 - 1) {
                        if (i5 < qo8Var.n) {
                            qo8Var.h0();
                        } else {
                            ul.v1(no8Var.getTextView());
                        }
                    } else {
                        ef9 L2 = qo8Var.c.L(b2 + 1);
                        if (L2 != null) {
                            View view2 = L2.a;
                            if (view2 instanceof to8) {
                                ((to8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}
