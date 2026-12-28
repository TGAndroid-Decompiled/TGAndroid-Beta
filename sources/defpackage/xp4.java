package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;
public final class xp4 implements Runnable {
    public final byte a;
    public final cq4 b;

    public xp4(cq4 cq4Var, byte b) {
        this.a = b;
        this.b = cq4Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        cq4 cq4Var = this.b;
        switch (b) {
            case 0:
                fna.L();
                Context context = cq4Var.getContext();
                if (fna.F0) {
                    i = 2131751541;
                } else {
                    i = 2131751542;
                }
                Toast.makeText(context, ki6.M0(i, null), 0).show();
                return;
            case 1:
                ProfileActivity.J3((Activity) cq4Var.getContext(), false);
                return;
            default:
                cq4Var.n = true;
                try {
                    cq4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
