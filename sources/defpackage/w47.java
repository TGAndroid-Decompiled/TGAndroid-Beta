package defpackage;

import android.widget.PopupWindow;
public final class w47 implements PopupWindow.OnDismissListener {
    public final y47 a;

    public w47(y47 y47Var) {
        this.a = y47Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
