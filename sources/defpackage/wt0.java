package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class wt0 implements za4, rsa, tsa, ud, vkc {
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
        return vsa.j(recyclerView);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.w0((ggc) obj);
    }

    @Override
    public final RecyclerView j(View view) {
        ju0 ju0Var = this.a;
        if (ju0Var.a) {
            return ((iu0) view).c;
        }
        ju0Var.L.getClass();
        return ((q7b) view).a;
    }

    @Override
    public final void p(ce ceVar, int i) {
        ju0 ju0Var = this.a;
        ju0Var.getClass();
        ju0Var.presentFragment(new tfc(6, null));
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        this.a.z0();
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        gp9.d(recyclerView);
    }

    @Override
    public final void I(float f, int i) {
    }
}
