package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class wua extends sn9 {
    public final byte a;
    public final tva b;

    public wua(tva tvaVar, byte b) {
        this.a = b;
        this.b = tvaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a41 a41Var;
        byte b = this.a;
        tva tvaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    tvaVar.P0();
                    tvaVar.k2 = tvaVar.j2;
                }
                w41 w41Var = w41.x;
                if (w41Var != null && (a41Var = w41Var.e) != null && (a41Var.getParent() instanceof View) && ((View) w41.x.e.getParent()).getParent() == tvaVar.v1) {
                    w41.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    tvaVar.P0();
                    tvaVar.k2 = tvaVar.j2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    tvaVar.P0();
                    tvaVar.k2 = tvaVar.j2;
                    return;
                }
                return;
        }
    }
}
