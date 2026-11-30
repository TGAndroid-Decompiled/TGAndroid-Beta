package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class yu3 extends jv5 {
    public boolean e;
    public final av3 f;

    public yu3(av3 av3Var) {
        this.f = av3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, na9 na9Var) {
        super.a(recyclerView, na9Var);
        na9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, na9 na9Var, na9 na9Var2) {
        boolean z;
        boolean z2 = false;
        if (na9Var.f != na9Var2.f) {
            return false;
        }
        int b = na9Var.b();
        int b2 = na9Var2.b();
        av3 av3Var = this.f;
        xu3 xu3Var = av3Var.a;
        av3 av3Var2 = xu3Var.f;
        int i = av3Var2.n;
        ArrayList arrayList = av3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = av3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            xu3Var.j(b, b2);
            zd5 zd5Var = (zd5) na9Var.a;
            if (b2 != av3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            zd5Var.setDrawDivider(z);
            zd5 zd5Var2 = (zd5) na9Var2.a;
            if (b != av3Var.r - 1) {
                z2 = true;
            }
            zd5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(na9 na9Var, int i) {
        av3 av3Var = this.f;
        if (i != 0) {
            av3Var.b.L0(false);
            na9Var.a.setPressed(true);
        } else if (this.e) {
            zu3 zu3Var = av3Var.f;
            if (zu3Var != null) {
                zu3Var.a();
            }
            this.e = false;
        }
    }
}
