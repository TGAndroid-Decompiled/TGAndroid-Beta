package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class zf3 implements DialogInterface.OnCancelListener {
    public final cg3 a;

    public zf3(cg3 cg3Var) {
        this.a = cg3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        cg3 cg3Var = this.a;
        Dialog dialog = cg3Var.w0;
        if (dialog != null) {
            cg3Var.onCancel(dialog);
        }
    }
}
