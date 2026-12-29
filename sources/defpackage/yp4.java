package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;
public final class yp4 implements Runnable {
    public final byte a;
    public final dq4 b;

    public yp4(dq4 dq4Var, byte b) {
        this.a = b;
        this.b = dq4Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        dq4 dq4Var = this.b;
        switch (b) {
            case 0:
                apa.L();
                Context context = dq4Var.getContext();
                if (apa.F0) {
                    i = 2131751541;
                } else {
                    i = 2131751542;
                }
                Toast.makeText(context, fj6.M0(i, null), 0).show();
                return;
            case 1:
                ProfileActivity.J3((Activity) dq4Var.getContext(), false);
                return;
            default:
                dq4Var.n = true;
                try {
                    dq4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
