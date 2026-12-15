package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class ycd extends zcd {
    public final WindowInsetsAnimation e;

    public ycd(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static vw5 e(WindowInsetsAnimation.Bounds bounds) {
        return vw5.c(bounds.getUpperBound());
    }

    public static vw5 f(WindowInsetsAnimation.Bounds bounds) {
        return vw5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, ncd ncdVar) {
        frameLayout.setWindowInsetsAnimationCallback(new xcd(ncdVar));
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
