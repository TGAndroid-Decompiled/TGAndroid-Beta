package defpackage;

import android.app.Activity;
public final class xea extends hmb {
    public final byte O;
    public final gp3 P;

    public xea(gp3 gp3Var, Activity activity, it4 it4Var, byte b) {
        super(activity, it4Var, 1, null);
        this.O = b;
        this.P = gp3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.O;
        gp3 gp3Var = this.P;
        switch (b) {
            case 0:
                if (gp3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (gp3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (gp3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (gp3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
