package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class xb2 implements au5 {
    public boolean a;
    public final i51 b;
    public final k51 c;

    public xb2(k51 k51Var, i51 i51Var) {
        this.c = k51Var;
        this.b = i51Var;
    }

    @Override
    public final void x(int i, Drawable drawable) {
        gb9 gb9Var;
        ol0 ol0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof gb9;
                i51 i51Var = this.b;
                if (z && (ol0Var = (gb9Var = (gb9) drawable).C0) != null && ol0Var.h()) {
                    gb9Var.B0 = new kz1(this, i51Var, (byte) 26);
                    return;
                }
                this.c.d();
                i51Var.run();
            }
        }
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
