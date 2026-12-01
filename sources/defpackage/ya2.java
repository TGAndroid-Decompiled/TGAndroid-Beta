package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ya2 implements oq5 {
    public boolean a;
    public final l41 b;
    public final n41 c;

    public ya2(n41 n41Var, l41 l41Var) {
        this.c = n41Var;
        this.b = l41Var;
    }

    @Override
    public final void B0(int i, Drawable drawable) {
        r69 r69Var;
        pk0 pk0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof r69;
                l41 l41Var = this.b;
                if (z && (pk0Var = (r69Var = (r69) drawable).C0) != null && pk0Var.g()) {
                    r69Var.B0 = new sy1(this, l41Var, (byte) 27);
                    return;
                }
                this.c.d();
                l41Var.run();
            }
        }
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
