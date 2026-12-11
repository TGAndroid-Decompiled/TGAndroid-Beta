package defpackage;

import android.widget.ImageView;
public final class ww7 extends btb {
    public ImageView b0;

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (jh6.a0) {
            M = am.M(17.0f);
        } else {
            M = i5 - am.M(41.0f);
        }
        int E = zr8.E(24.0f, i4 - i2, 2);
        this.b0.layout(M, E, am.M(24.0f) + M, am.M(24.0f) + E);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b0.measure(i, i2);
    }
}
