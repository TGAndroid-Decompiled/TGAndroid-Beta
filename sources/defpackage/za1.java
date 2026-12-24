package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class za1 extends FrameLayout {
    public final uo9 a;

    public za1(uo9 uo9Var, Context context) {
        super(context);
        this.a = uo9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(uo9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
