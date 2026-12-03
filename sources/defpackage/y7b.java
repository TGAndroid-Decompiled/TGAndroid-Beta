package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class y7b extends FrameLayout {
    public final float a;
    public final z7b b;

    public y7b(z7b z7bVar, Context context, float f) {
        super(context);
        this.b = z7bVar;
        this.a = f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u31.a(this.b.c, new ty(this, (byte) 19));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u31.h(this.b.c);
    }
}
