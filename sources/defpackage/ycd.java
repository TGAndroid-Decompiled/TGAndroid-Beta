package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class ycd {
    public xcd a;

    public ycd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new wcd(pf3.b(i, interpolator, j));
        } else {
            this.a = new xcd(i, interpolator, j);
        }
    }
}
