package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class y95 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final fd5 b;

    public y95(fd5 fd5Var, byte b) {
        this.a = b;
        this.b = fd5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        fd5 fd5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (fd5Var.n2 && (S instanceof cw1)) {
                    ((cw1) S).ia(true, true);
                    return;
                }
                return;
            case 1:
                fd5Var.dismiss();
                return;
            case 2:
                fd5Var.g2 = null;
                return;
            default:
                fd5Var.u3 = null;
                return;
        }
    }
}
