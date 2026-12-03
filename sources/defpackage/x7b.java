package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class x7b extends FrameLayout {
    public final float a;
    public final y7b b;

    public x7b(y7b y7bVar, Context context, float f) {
        super(context);
        this.b = y7bVar;
        this.a = f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t31.a(this.b.c, new sy(this, (byte) 19));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t31.h(this.b.c);
    }
}
