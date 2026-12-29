package defpackage;

import android.app.Activity;
public final class y6a extends scb {
    public final byte O;
    public final im3 P;

    public y6a(im3 im3Var, Activity activity, lp4 lp4Var, byte b) {
        super(activity, lp4Var, 1, null);
        this.O = b;
        this.P = im3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.O;
        im3 im3Var = this.P;
        switch (b) {
            case 0:
                if (im3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (im3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (im3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (im3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
