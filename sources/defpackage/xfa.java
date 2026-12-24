package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xfa implements Runnable {
    public final byte a;
    public final bga b;
    public final Activity c;
    public final ef d;

    public xfa(bga bgaVar, Activity activity, ef efVar, byte b) {
        this.a = b;
        this.b = bgaVar;
        this.c = activity;
        this.d = efVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ef efVar = this.d;
        Activity activity = this.c;
        bga bgaVar = this.b;
        switch (b) {
            case 0:
                bgaVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        efVar.dismiss();
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    bgaVar.n = false;
                    try {
                        efVar.dismiss();
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = xo6.M0(2131689472, null);
                    ef efVar2 = alertDialog$Builder.a;
                    efVar2.V = M0;
                    efVar2.X = xo6.M0(2131751673, null);
                    alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
