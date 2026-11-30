package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class w71 extends FrameLayout {
    public final l99 a;

    public w71(l99 l99Var, Context context) {
        super(context);
        this.a = l99Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(l99Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
