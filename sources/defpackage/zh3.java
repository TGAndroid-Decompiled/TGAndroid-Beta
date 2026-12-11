package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class zh3 implements DialogInterface.OnCancelListener {
    public final ci3 a;

    public zh3(ci3 ci3Var) {
        this.a = ci3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        ci3 ci3Var = this.a;
        Dialog dialog = ci3Var.w0;
        if (dialog != null) {
            ci3Var.onCancel(dialog);
        }
    }
}
