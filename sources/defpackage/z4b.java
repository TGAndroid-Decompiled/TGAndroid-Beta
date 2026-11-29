package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class z4b extends FrameLayout {
    public final float a;
    public final a5b b;

    public z4b(a5b a5bVar, Context context, float f) {
        super(context);
        this.b = a5bVar;
        this.a = f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v31.a(this.b.c, new s20(this, (byte) 19));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v31.h(this.b.c);
    }
}
