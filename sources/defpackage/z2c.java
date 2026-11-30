package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class z2c extends k99 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final e3c e;

    public z2c(e3c e3cVar) {
        this.e = e3cVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        l99 l99Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = l99Var.canScrollVertically(-1);
        zz7.a(new jk3(this, arrayList, (byte) 5), true).c(this);
        if (!canScrollVertically) {
            l99Var.y0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.na9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z2c.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        d3c d3cVar = new d3c(this.e, viewGroup.getContext());
        d3cVar.setLayoutParams(new z99(-1, -2));
        return new na9(d3cVar);
    }
}
