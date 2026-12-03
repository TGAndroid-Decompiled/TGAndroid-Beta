package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class vx3 implements jr5 {
    public final wx3 a;
    public final boolean b;
    public final u87 c;
    public final xx3 d;

    public vx3(xx3 xx3Var, wx3 wx3Var, boolean z, u87 u87Var) {
        this.d = xx3Var;
        this.a = wx3Var;
        this.b = z;
        this.c = u87Var;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().J(0, false, true);
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
        u87 u87Var;
        if (this.b && (u87Var = this.c) != null && u87Var.G2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }
}
