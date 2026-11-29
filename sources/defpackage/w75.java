package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w75 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final db5 b;

    public w75(db5 db5Var, byte b) {
        this.a = b;
        this.b = db5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        db5 db5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (db5Var.r2 && (S instanceof zv1)) {
                    ((zv1) S).ja(true, true);
                    return;
                }
                return;
            case 1:
                db5Var.dismiss();
                return;
            case 2:
                db5Var.k2 = null;
                return;
            default:
                db5Var.y3 = null;
                return;
        }
    }
}
