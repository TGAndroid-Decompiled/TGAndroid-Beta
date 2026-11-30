package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class z81 extends da9 {
    public boolean a;
    public final k91 b;

    public z81(k91 k91Var) {
        this.b = k91Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int abs;
        k91 k91Var = this.b;
        ArrayList arrayList = k91Var.x;
        int K0 = k91Var.b.K0();
        boolean z = false;
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(k91Var.b.M0() - K0) + 1;
        }
        if (abs > 0) {
            int size = k91Var.c.g3.E.size();
            if (!k91Var.F && !k91Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                gl.d3(new a31(this, (h91) b00.g(1, arrayList), (byte) 6));
            }
        }
        if (i2 != 0 && this.a) {
            wq4 wq4Var = k91Var.f;
            if (i2 < 0) {
                z = true;
            }
            wq4Var.e(z, true);
        }
        this.a = true;
    }
}
