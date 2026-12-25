package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class xa1 extends FrameLayout {
    public final un9 a;

    public xa1(un9 un9Var, Context context) {
        super(context);
        this.a = un9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(un9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
