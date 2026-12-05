package defpackage;

import android.widget.PopupWindow;
public final class z67 implements PopupWindow.OnDismissListener {
    public final b77 a;

    public z67(b77 b77Var) {
        this.a = b77Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
