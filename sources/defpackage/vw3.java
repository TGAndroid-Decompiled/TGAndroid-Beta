package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class vw3 extends qy5 {
    public boolean e;
    public final xw3 f;

    public vw3(xw3 xw3Var) {
        this.f = xw3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, ue9 ue9Var) {
        super.a(recyclerView, ue9Var);
        ue9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2) {
        boolean z;
        boolean z2 = false;
        if (ue9Var.f != ue9Var2.f) {
            return false;
        }
        int b = ue9Var.b();
        int b2 = ue9Var2.b();
        xw3 xw3Var = this.f;
        uw3 uw3Var = xw3Var.a;
        xw3 xw3Var2 = uw3Var.f;
        int i = xw3Var2.n;
        ArrayList arrayList = xw3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = xw3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            uw3Var.j(b, b2);
            dh5 dh5Var = (dh5) ue9Var.a;
            if (b2 != xw3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            dh5Var.setDrawDivider(z);
            dh5 dh5Var2 = (dh5) ue9Var2.a;
            if (b != xw3Var.r - 1) {
                z2 = true;
            }
            dh5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(ue9 ue9Var, int i) {
        xw3 xw3Var = this.f;
        if (i != 0) {
            xw3Var.b.M0(false);
            ue9Var.a.setPressed(true);
        } else if (this.e) {
            ww3 ww3Var = xw3Var.f;
            if (ww3Var != null) {
                ww3Var.a();
            }
            this.e = false;
        }
    }
}
