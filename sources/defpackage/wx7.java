package defpackage;

import android.widget.ImageView;
public final class wx7 extends wub {
    public ImageView b0;

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (hi6.a0) {
            M = bm.M(17.0f);
        } else {
            M = i5 - bm.M(41.0f);
        }
        int E = ct8.E(24.0f, i4 - i2, 2);
        this.b0.layout(M, E, bm.M(24.0f) + M, bm.M(24.0f) + E);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b0.measure(i, i2);
    }
}
