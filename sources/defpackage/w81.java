package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class w81 extends FrameLayout {
    public final u99 a;

    public w81(u99 u99Var, Context context) {
        super(context);
        this.a = u99Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(u99Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
