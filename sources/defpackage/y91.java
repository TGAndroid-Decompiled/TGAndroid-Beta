package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class y91 extends ke9 {
    public boolean a;
    public final ja1 b;

    public y91(ja1 ja1Var) {
        this.b = ja1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int abs;
        ja1 ja1Var = this.b;
        ArrayList arrayList = ja1Var.x;
        int K0 = ja1Var.b.K0();
        boolean z = false;
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(ja1Var.b.M0() - K0) + 1;
        }
        if (abs > 0) {
            int size = ja1Var.c.g3.E.size();
            if (!ja1Var.F && !ja1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                pl.e3(new y31(this, (ga1) a10.g(1, arrayList), (byte) 6));
            }
        }
        if (i2 != 0 && this.a) {
            at4 at4Var = ja1Var.f;
            if (i2 < 0) {
                z = true;
            }
            at4Var.e(z, true);
        }
        this.a = true;
    }
}
