package defpackage;

import android.widget.PopupWindow;
public final class y87 implements PopupWindow.OnDismissListener {
    public final a97 a;

    public y87(a97 a97Var) {
        this.a = a97Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
