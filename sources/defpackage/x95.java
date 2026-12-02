package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class x95 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ed5 b;

    public x95(ed5 ed5Var, byte b) {
        this.a = b;
        this.b = ed5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ed5 ed5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (ed5Var.n2 && (S instanceof bw1)) {
                    ((bw1) S).ia(true, true);
                    return;
                }
                return;
            case 1:
                ed5Var.dismiss();
                return;
            case 2:
                ed5Var.g2 = null;
                return;
            default:
                ed5Var.u3 = null;
                return;
        }
    }
}
