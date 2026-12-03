package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w95 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final dd5 b;

    public w95(dd5 dd5Var, byte b) {
        this.a = b;
        this.b = dd5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        dd5 dd5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (dd5Var.n2 && (S instanceof bw1)) {
                    ((bw1) S).ia(true, true);
                    return;
                }
                return;
            case 1:
                dd5Var.dismiss();
                return;
            case 2:
                dd5Var.g2 = null;
                return;
            default:
                dd5Var.u3 = null;
                return;
        }
    }
}
