package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class zv3 extends kx5 {
    public boolean e;
    public final bw3 f;

    public zv3(bw3 bw3Var) {
        this.f = bw3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, vc9 vc9Var) {
        super.a(recyclerView, vc9Var);
        vc9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vc9 vc9Var, vc9 vc9Var2) {
        boolean z;
        boolean z2 = false;
        if (vc9Var.f != vc9Var2.f) {
            return false;
        }
        int b = vc9Var.b();
        int b2 = vc9Var2.b();
        bw3 bw3Var = this.f;
        yv3 yv3Var = bw3Var.a;
        bw3 bw3Var2 = yv3Var.f;
        int i = bw3Var2.n;
        ArrayList arrayList = bw3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = bw3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            yv3Var.j(b, b2);
            ag5 ag5Var = (ag5) vc9Var.a;
            if (b2 != bw3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            ag5Var.setDrawDivider(z);
            ag5 ag5Var2 = (ag5) vc9Var2.a;
            if (b != bw3Var.r - 1) {
                z2 = true;
            }
            ag5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(vc9 vc9Var, int i) {
        bw3 bw3Var = this.f;
        if (i != 0) {
            bw3Var.b.M0(false);
            vc9Var.a.setPressed(true);
        } else if (this.e) {
            aw3 aw3Var = bw3Var.f;
            if (aw3Var != null) {
                aw3Var.a();
            }
            this.e = false;
        }
    }
}
