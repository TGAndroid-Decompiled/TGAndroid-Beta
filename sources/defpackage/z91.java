package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class z91 extends FrameLayout {
    public final bn9 a;

    public z91(bn9 bn9Var, Context context) {
        super(context);
        this.a = bn9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(bn9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
