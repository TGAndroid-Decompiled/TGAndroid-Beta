package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class vv3 extends ew5 {
    public boolean e;
    public final xv3 f;

    public vv3(xv3 xv3Var) {
        this.f = xv3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, xa9 xa9Var) {
        super.a(recyclerView, xa9Var);
        xa9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2) {
        boolean z;
        boolean z2 = false;
        if (xa9Var.f != xa9Var2.f) {
            return false;
        }
        int b = xa9Var.b();
        int b2 = xa9Var2.b();
        xv3 xv3Var = this.f;
        uv3 uv3Var = xv3Var.a;
        xv3 xv3Var2 = uv3Var.f;
        int i = xv3Var2.n;
        ArrayList arrayList = xv3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = xv3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            uv3Var.j(b, b2);
            ue5 ue5Var = (ue5) xa9Var.a;
            if (b2 != xv3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            ue5Var.setDrawDivider(z);
            ue5 ue5Var2 = (ue5) xa9Var2.a;
            if (b != xv3Var.r - 1) {
                z2 = true;
            }
            ue5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(xa9 xa9Var, int i) {
        xv3 xv3Var = this.f;
        if (i != 0) {
            xv3Var.b.K0(false);
            xa9Var.a.setPressed(true);
        } else if (this.e) {
            wv3 wv3Var = xv3Var.f;
            if (wv3Var != null) {
                wv3Var.a();
            }
            this.e = false;
        }
    }
}
