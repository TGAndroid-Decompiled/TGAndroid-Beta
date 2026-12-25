package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xea implements Runnable {
    public final byte a;
    public final bfa b;
    public final Activity c;
    public final ef d;

    public xea(bfa bfaVar, Activity activity, ef efVar, byte b) {
        this.a = b;
        this.b = bfaVar;
        this.c = activity;
        this.d = efVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ef efVar = this.d;
        Activity activity = this.c;
        bfa bfaVar = this.b;
        switch (b) {
            case 0:
                bfaVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        efVar.dismiss();
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    bfaVar.n = false;
                    try {
                        efVar.dismiss();
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = uo6.M0(2131689472, null);
                    ef efVar2 = alertDialog$Builder.a;
                    efVar2.V = M0;
                    efVar2.X = uo6.M0(2131751673, null);
                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
