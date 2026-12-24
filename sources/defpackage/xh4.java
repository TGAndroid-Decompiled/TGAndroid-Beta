package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
public final class xh4 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final FrameLayout b;
    public final View c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public final ViewGroup e;

    public xh4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
        this.a = b;
        this.e = viewGroup;
        this.c = view;
        this.b = frameLayout;
        this.d = onPreDrawListener;
    }

    @Override
    public final void onDismiss() {
        byte b = this.a;
        View view = this.c;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                ((fi4) viewGroup).y = null;
                k91 k91Var = (k91) view;
                k91Var.animate().cancel();
                k91Var.animate().alpha(0.0f).setDuration(150L).setListener(new zi2(this, (byte) 26));
                return;
            default:
                ((oc6) viewGroup).s = null;
                k91 k91Var2 = (k91) view;
                k91Var2.animate().cancel();
                k91Var2.animate().alpha(0.0f).setDuration(150L).setListener(new xx4(this, (byte) 19));
                return;
        }
    }
}
