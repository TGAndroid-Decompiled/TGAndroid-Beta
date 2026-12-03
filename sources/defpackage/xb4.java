package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class xb4 implements kc4, hr5 {
    public final gc4 a;

    public xb4(gc4 gc4Var) {
        this.a = gc4Var;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            gc4 gc4Var = this.a;
            if (gc4Var.T >= 1.0f) {
                gc4Var.post(new wb4(gc4Var, (byte) 1));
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
