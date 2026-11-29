package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class zg3 implements DialogInterface.OnCancelListener {
    public final ch3 a;

    public zg3(ch3 ch3Var) {
        this.a = ch3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        ch3 ch3Var = this.a;
        Dialog dialog = ch3Var.w0;
        if (dialog != null) {
            ch3Var.onCancel(dialog);
        }
    }
}
