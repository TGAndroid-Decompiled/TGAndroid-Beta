package defpackage;

import android.widget.PopupWindow;
public final class x77 implements PopupWindow.OnDismissListener {
    public final z77 a;

    public x77(z77 z77Var) {
        this.a = z77Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
