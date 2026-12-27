package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class xl3 implements DialogInterface.OnCancelListener {
    public final am3 a;

    public xl3(am3 am3Var) {
        this.a = am3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        am3 am3Var = this.a;
        Dialog dialog = am3Var.z0;
        if (dialog != null) {
            am3Var.onCancel(dialog);
        }
    }
}
