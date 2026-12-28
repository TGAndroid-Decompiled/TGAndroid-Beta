package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class zi3 implements DialogInterface.OnCancelListener {
    public final cj3 a;

    public zi3(cj3 cj3Var) {
        this.a = cj3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        cj3 cj3Var = this.a;
        Dialog dialog = cj3Var.z0;
        if (dialog != null) {
            cj3Var.onCancel(dialog);
        }
    }
}
