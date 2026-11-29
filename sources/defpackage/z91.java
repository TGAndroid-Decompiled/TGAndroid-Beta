package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class z91 extends na9 {
    public boolean a;
    public final ka1 b;

    public z91(ka1 ka1Var) {
        this.b = ka1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int abs;
        ka1 ka1Var = this.b;
        ArrayList arrayList = ka1Var.x;
        int K0 = ka1Var.b.K0();
        boolean z = false;
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(ka1Var.b.M0() - K0) + 1;
        }
        if (abs > 0) {
            int size = ka1Var.c.g3.E.size();
            if (!ka1Var.F && !ka1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                hm.c3(new z31(this, (ha1) b10.g(1, arrayList), (byte) 7));
            }
        }
        if (i2 != 0 && this.a) {
            br4 br4Var = ka1Var.f;
            if (i2 < 0) {
                z = true;
            }
            br4Var.e(z, true);
        }
        this.a = true;
    }
}
