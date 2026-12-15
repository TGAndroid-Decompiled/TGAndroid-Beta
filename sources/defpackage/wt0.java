package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class wt0 implements nb4, aua, cua, vd, omc {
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
        return eua.j(recyclerView);
    }

    @Override
    public final RecyclerView h(View view) {
        ju0 ju0Var = this.a;
        if (ju0Var.a) {
            return ((iu0) view).c;
        }
        ju0Var.L.getClass();
        return ((d9b) view).a;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.w0((zhc) obj);
    }

    @Override
    public final void o(de deVar, int i) {
        ju0 ju0Var = this.a;
        ju0Var.getClass();
        ju0Var.presentFragment(new mhc(6, null));
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        ms9.d(recyclerView);
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        this.a.z0();
    }

    @Override
    public final void F(float f, int i) {
    }
}
