package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class yma extends xg9 {
    public final byte a;
    public final wna b;

    public yma(wna wnaVar, byte b) {
        this.a = b;
        this.b = wnaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        i31 i31Var;
        byte b = this.a;
        wna wnaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    wnaVar.P0();
                    wnaVar.h2 = wnaVar.g2;
                }
                e41 e41Var = e41.x;
                if (e41Var != null && (i31Var = e41Var.e) != null && (i31Var.getParent() instanceof View) && ((View) e41.x.e.getParent()).getParent() == wnaVar.s1) {
                    e41.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    wnaVar.P0();
                    wnaVar.h2 = wnaVar.g2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    wnaVar.P0();
                    wnaVar.h2 = wnaVar.g2;
                    return;
                }
                return;
        }
    }
}
