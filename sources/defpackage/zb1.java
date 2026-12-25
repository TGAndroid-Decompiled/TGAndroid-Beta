package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class zb1 extends lo9 {
    public boolean a;
    public final kc1 b;

    public zb1(kc1 kc1Var) {
        this.b = kc1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int abs;
        kc1 kc1Var = this.b;
        ArrayList arrayList = kc1Var.x;
        int K0 = kc1Var.b.K0();
        boolean z = false;
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(kc1Var.b.M0() - K0) + 1;
        }
        if (abs > 0) {
            int size = kc1Var.c.j3.H.size();
            if (!kc1Var.I && !kc1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                cn.g3(new f31(this, (hc1) y50.g(1, arrayList), (byte) 9));
            }
        }
        if (i2 != 0 && this.a) {
            uy4 uy4Var = kc1Var.f;
            if (i2 < 0) {
                z = true;
            }
            uy4Var.e(z, true);
        }
        this.a = true;
    }
}
