package defpackage;

import android.widget.FrameLayout;
public final class yga extends rb0 {
    public final byte M;
    public final FrameLayout N;

    public yga(FrameLayout frameLayout, kqb kqbVar, byte b) {
        super(kqbVar);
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
                ((aha) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((gha) frameLayout).a.invalidate();
                return;
        }
    }
}
