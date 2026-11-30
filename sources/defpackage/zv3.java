package defpackage;

import android.view.View;
public final class zv3 implements Runnable {
    public final int a;
    public final int b;
    public final cw3 c;

    public zv3(cw3 cw3Var, int i, int i2) {
        this.c = cw3Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void run() {
        ec2 ec2Var;
        cv1 cv1Var;
        cw3 cw3Var = this.c;
        yq1 yq1Var = cw3Var.I;
        if (cw3Var.n) {
            int i = 0;
            while (true) {
                if (i < yq1Var.getChildCount()) {
                    View childAt = yq1Var.getChildAt(i);
                    if (childAt instanceof ec2) {
                        ec2Var = (ec2) childAt;
                        String V1 = ec2Var.getMessageObject().V1();
                        if (V1 == null) {
                            V1 = ec2Var.getMessageObject().k.message;
                        }
                        if (ec2Var.getPhotoImage().E() && V1 != null && ec2Var.getMessageObject().e1() == this.a) {
                            break;
                        }
                    }
                    i++;
                } else {
                    ec2Var = null;
                    break;
                }
            }
            if (ec2Var != null && (cv1Var = cw3Var.a) != null) {
                cv1Var.hb(ec2Var);
                String V12 = ec2Var.getMessageObject().V1();
                if (!sx3.a(V12) && !"🍑".equals(V12) && !"⚰".equals(V12) && !ec2Var.getMessageObject().V3() && !ec2Var.getMessageObject().F2()) {
                    try {
                        ec2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                cw3Var.n(ec2Var, this.b, false, true);
            }
        }
    }
}
