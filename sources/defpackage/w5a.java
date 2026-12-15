package defpackage;

import android.app.Activity;
public final class w5a extends wcb {
    public final byte L;
    public final vl3 M;

    public w5a(vl3 vl3Var, Activity activity, qo4 qo4Var, byte b) {
        super(activity, qo4Var, 1, null);
        this.L = b;
        this.M = vl3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.L;
        vl3 vl3Var = this.M;
        switch (b) {
            case 0:
                if (vl3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (vl3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (vl3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (vl3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
