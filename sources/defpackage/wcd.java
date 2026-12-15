package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class wcd extends xcd {
    public final WindowInsetsAnimation e;

    public wcd(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static uw5 e(WindowInsetsAnimation.Bounds bounds) {
        return uw5.c(bounds.getUpperBound());
    }

    public static uw5 f(WindowInsetsAnimation.Bounds bounds) {
        return uw5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, lcd lcdVar) {
        frameLayout.setWindowInsetsAnimationCallback(new vcd(lcdVar));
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
