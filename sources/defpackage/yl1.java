package defpackage;

import android.content.DialogInterface;
public final class yl1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ov1 b;

    public yl1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ur1 ur1Var = ov1Var.m2;
                if (ur1Var != null) {
                    ur1Var.c(false);
                    return;
                }
                return;
            case 1:
                ov1Var.D9();
                return;
            case 2:
                ov1Var.y6(false, true, 0.0f);
                return;
            case 3:
                ov1Var.y6(false, true, 0.0f);
                return;
            case 4:
                ov1Var.y6(false, true, 0.0f);
                return;
            case 5:
                ov1Var.y6(false, true, 0.0f);
                return;
            case 6:
                ov1Var.y6(false, true, 0.0f);
                return;
            case 7:
                ov1Var.zc = null;
                return;
            default:
                ov1Var.y6(false, true, 0.0f);
                return;
        }
    }
}
