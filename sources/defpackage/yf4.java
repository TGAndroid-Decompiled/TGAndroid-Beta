package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
public final class yf4 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final FrameLayout b;
    public final View c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public final ViewGroup e;

    public yf4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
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
                ((gg4) viewGroup).y = null;
                m81 m81Var = (m81) view;
                m81Var.animate().cancel();
                m81Var.animate().alpha(0.0f).setDuration(150L).setListener(new rh2(this, (byte) 22));
                return;
            default:
                ((m86) viewGroup).s = null;
                m81 m81Var2 = (m81) view;
                m81Var2.animate().cancel();
                m81Var2.animate().alpha(0.0f).setDuration(150L).setListener(new gd5(this, (byte) 12));
                return;
        }
    }
}
