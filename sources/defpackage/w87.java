package defpackage;

import android.widget.PopupWindow;
public final class w87 implements PopupWindow.OnDismissListener {
    public final y87 a;

    public w87(y87 y87Var) {
        this.a = y87Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
