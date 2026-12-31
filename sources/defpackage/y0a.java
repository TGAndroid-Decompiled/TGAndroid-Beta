package defpackage;

import android.app.Activity;
public final class y0a extends r5b {
    public final byte O;
    public final sk3 P;

    public y0a(sk3 sk3Var, Activity activity, zm4 zm4Var, byte b) {
        super(activity, zm4Var, 1, null);
        this.O = b;
        this.P = sk3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.O;
        sk3 sk3Var = this.P;
        switch (b) {
            case 0:
                if (sk3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (sk3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (sk3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (sk3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
