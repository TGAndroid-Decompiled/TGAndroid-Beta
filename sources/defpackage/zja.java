package defpackage;

import android.widget.FrameLayout;
public final class zja extends oc0 {
    public final byte M;
    public final FrameLayout N;

    public zja(FrameLayout frameLayout, rtb rtbVar, byte b) {
        super(rtbVar);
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
                ((bka) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((hka) frameLayout).a.invalidate();
                return;
        }
    }
}
