package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class zx3 implements xq5 {
    public final ay3 a;
    public final boolean b;
    public final z77 c;
    public final by3 d;

    public zx3(by3 by3Var, ay3 ay3Var, boolean z, z77 z77Var) {
        this.d = by3Var;
        this.a = ay3Var;
        this.b = z;
        this.c = z77Var;
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
        z77 z77Var;
        if (this.b && (z77Var = this.c) != null && z77Var.R2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.K.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }
}
