package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class z5b extends FrameLayout {
    public final float a;
    public final a6b b;

    public z5b(a6b a6bVar, Context context, float f) {
        super(context);
        this.b = a6bVar;
        this.a = f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w21.a(this.b.c, new s10(this, (byte) 19));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w21.h(this.b.c);
    }
}
