package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class zag extends abg {
    public final WindowInsetsAnimation e;

    public zag(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static ut5 e(WindowInsetsAnimation.Bounds bounds) {
        return ut5.c(bounds.getUpperBound());
    }

    public static ut5 f(WindowInsetsAnimation.Bounds bounds) {
        return ut5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, oag oagVar) {
        frameLayout.setWindowInsetsAnimationCallback(new yag(oagVar));
    }

    @Override
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
