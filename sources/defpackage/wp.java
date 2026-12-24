package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
public abstract class wp {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();

    static {
        new DecelerateInterpolator(1.78f);
        new OvershootInterpolator(3.2f);
    }
}
