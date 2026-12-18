package defpackage;

import android.widget.FrameLayout;
public final class vva extends ld0 {
    public final byte M;
    public final FrameLayout N;

    public vva(FrameLayout frameLayout, f6c f6cVar, byte b) {
        super(f6cVar);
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
                ((xva) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((dwa) frameLayout).a.invalidate();
                return;
        }
    }
}
