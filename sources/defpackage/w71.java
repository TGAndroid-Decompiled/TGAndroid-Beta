package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class w71 extends FrameLayout {
    public final ra9 a;

    public w71(ra9 ra9Var, Context context) {
        super(context);
        this.a = ra9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(ra9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
