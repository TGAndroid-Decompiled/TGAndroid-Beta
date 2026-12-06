package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class z81 extends FrameLayout {
    public final ce9 a;

    public z81(ce9 ce9Var, Context context) {
        super(context);
        this.a = ce9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(ce9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
