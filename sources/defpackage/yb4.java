package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class yb4 implements lc4, jr5 {
    public final hc4 a;

    public yb4(hc4 hc4Var) {
        this.a = hc4Var;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            hc4 hc4Var = this.a;
            if (hc4Var.T >= 1.0f) {
                hc4Var.post(new xb4(hc4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }
}
