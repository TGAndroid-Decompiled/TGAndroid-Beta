package defpackage;

import android.view.View;
public final class vw3 implements Runnable {
    public final int a;
    public final int b;
    public final yw3 c;

    public vw3(yw3 yw3Var, int i, int i2) {
        this.c = yw3Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void run() {
        bd2 bd2Var;
        zv1 zv1Var;
        yw3 yw3Var = this.c;
        wr1 wr1Var = yw3Var.I;
        if (yw3Var.n) {
            int i = 0;
            while (true) {
                if (i < wr1Var.getChildCount()) {
                    View childAt = wr1Var.getChildAt(i);
                    if (childAt instanceof bd2) {
                        bd2Var = (bd2) childAt;
                        String V1 = bd2Var.getMessageObject().V1();
                        if (V1 == null) {
                            V1 = bd2Var.getMessageObject().k.message;
                        }
                        if (bd2Var.getPhotoImage().E() && V1 != null && bd2Var.getMessageObject().e1() == this.a) {
                            break;
                        }
                    }
                    i++;
                } else {
                    bd2Var = null;
                    break;
                }
            }
            if (bd2Var != null && (zv1Var = yw3Var.a) != null) {
                zv1Var.ib(bd2Var);
                String V12 = bd2Var.getMessageObject().V1();
                if (!py3.a(V12) && !"🍑".equals(V12) && !"⚰".equals(V12) && !bd2Var.getMessageObject().V3() && !bd2Var.getMessageObject().F2()) {
                    try {
                        bd2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                yw3Var.n(bd2Var, this.b, false, true);
            }
        }
    }
}
