package defpackage;

import android.widget.FrameLayout;
public final class xna extends ad0 {
    public final byte M;
    public final FrameLayout N;

    public xna(FrameLayout frameLayout, cyb cybVar, byte b) {
        super(cybVar);
        this.M = b;
        this.N = frameLayout;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.M;
        FrameLayout frameLayout = this.N;
        switch (b) {
            case 0:
                super.invalidateSelf();
                ((zna) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((foa) frameLayout).a.invalidate();
                return;
        }
    }
}
