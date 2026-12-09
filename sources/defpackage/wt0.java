package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class wt0 implements ab4, ysa, ata, vd, elc {
    public final ju0 a;

    public wt0(ju0 ju0Var) {
        this.a = ju0Var;
    }

    @Override
    public final int b() {
        return this.a.n;
    }

    @Override
    public final float f(RecyclerView recyclerView) {
        return cta.j(recyclerView);
    }

    @Override
    public final RecyclerView h(View view) {
        ju0 ju0Var = this.a;
        if (ju0Var.a) {
            return ((iu0) view).c;
        }
        ju0Var.L.getClass();
        return ((v7b) view).a;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.v0((sgc) obj);
    }

    @Override
    public final void m(de deVar, int i) {
        ju0 ju0Var = this.a;
        ju0Var.getClass();
        ju0Var.presentFragment(new fgc(6, null));
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        op9.d(recyclerView);
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        this.a.y0();
    }

    @Override
    public final void D(float f, int i) {
    }
}
