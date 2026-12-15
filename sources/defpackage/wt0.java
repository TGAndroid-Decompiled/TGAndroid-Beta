package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class wt0 implements qb4, eua, gua, vd, xmc {
    public final ju0 a;

    public wt0(ju0 ju0Var) {
        this.a = ju0Var;
    }

    @Override
    public final int b() {
        return this.a.n;
    }

    @Override
    public final float d(RecyclerView recyclerView) {
        return iua.j(recyclerView);
    }

    @Override
    public final RecyclerView h(View view) {
        ju0 ju0Var = this.a;
        if (ju0Var.a) {
            return ((iu0) view).c;
        }
        ju0Var.L.getClass();
        return ((h9b) view).a;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.w0((iic) obj);
    }

    @Override
    public final void o(de deVar, int i) {
        ju0 ju0Var = this.a;
        ju0Var.getClass();
        ju0Var.presentFragment(new vhc(6, null));
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        qs9.d(recyclerView);
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        this.a.z0();
    }

    @Override
    public final void E(float f, int i) {
    }
}
