package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class w24 implements b06 {
    public final x24 a;
    public final boolean b;
    public final fi7 c;
    public final y24 d;

    public w24(y24 y24Var, x24 x24Var, boolean z, fi7 fi7Var) {
        this.d = y24Var;
        this.a = x24Var;
        this.b = z;
        this.c = fi7Var;
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        fi7 fi7Var;
        if (this.b && (fi7Var = this.c) != null && fi7Var.P2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.K.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
