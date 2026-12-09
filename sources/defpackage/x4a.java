package defpackage;

import android.app.Activity;
public final class x4a extends kbb {
    public final byte L;
    public final il3 M;

    public x4a(il3 il3Var, Activity activity, bo4 bo4Var, byte b) {
        super(activity, bo4Var, 1, null);
        this.L = b;
        this.M = il3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.L;
        il3 il3Var = this.M;
        switch (b) {
            case 0:
                if (il3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (il3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (il3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (il3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
