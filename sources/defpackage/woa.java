package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class woa extends si9 {
    public final byte a;
    public final tpa b;

    public woa(tpa tpaVar, byte b) {
        this.a = b;
        this.b = tpaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        f31 f31Var;
        byte b = this.a;
        tpa tpaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    tpaVar.Q0();
                    tpaVar.h2 = tpaVar.g2;
                }
                b41 b41Var = b41.x;
                if (b41Var != null && (f31Var = b41Var.e) != null && (f31Var.getParent() instanceof View) && ((View) b41.x.e.getParent()).getParent() == tpaVar.s1) {
                    b41.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    tpaVar.Q0();
                    tpaVar.h2 = tpaVar.g2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    tpaVar.Q0();
                    tpaVar.h2 = tpaVar.g2;
                    return;
                }
                return;
        }
    }
}
