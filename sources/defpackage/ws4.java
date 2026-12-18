package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;
public final class ws4 implements Runnable {
    public final byte a;
    public final bt4 b;

    public ws4(bt4 bt4Var, byte b) {
        this.a = b;
        this.b = bt4Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        bt4 bt4Var = this.b;
        switch (b) {
            case 0:
                hwa.J();
                Context context = bt4Var.getContext();
                if (hwa.F0) {
                    i = 2131751577;
                } else {
                    i = 2131751578;
                }
                Toast.makeText(context, on6.M0(i, null), 0).show();
                return;
            case 1:
                ProfileActivity.E3((Activity) bt4Var.getContext(), false);
                return;
            default:
                bt4Var.n = true;
                try {
                    bt4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
