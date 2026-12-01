package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class zs0 implements y94, tpa, vpa, ed, thc {
    public final mt0 a;

    public zs0(mt0 mt0Var) {
        this.a = mt0Var;
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return xpa.j(recyclerView);
    }

    @Override
    public final int c() {
        return this.a.n;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.v0((hdc) obj);
    }

    @Override
    public final RecyclerView i(View view) {
        mt0 mt0Var = this.a;
        if (mt0Var.a) {
            return ((lt0) view).c;
        }
        mt0Var.L.getClass();
        return ((j4b) view).a;
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        nm9.d(recyclerView);
    }

    @Override
    public final void r(hd hdVar, int i) {
        mt0 mt0Var = this.a;
        mt0Var.getClass();
        mt0Var.presentFragment(new ucc(6, null));
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        this.a.y0();
    }

    @Override
    public final void D(float f, int i) {
    }
}
