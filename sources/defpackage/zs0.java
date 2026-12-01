package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class zs0 implements z94, spa, upa, ed, qhc {
    public final mt0 a;

    public zs0(mt0 mt0Var) {
        this.a = mt0Var;
    }

    @Override
    public final int b() {
        return this.a.n;
    }

    @Override
    public final float d(RecyclerView recyclerView) {
        return wpa.j(recyclerView);
    }

    @Override
    public final RecyclerView f(View view) {
        mt0 mt0Var = this.a;
        if (mt0Var.a) {
            return ((lt0) view).c;
        }
        mt0Var.L.getClass();
        return ((i4b) view).a;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.u0((fdc) obj);
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        mm9.d(recyclerView);
    }

    @Override
    public final void r(hd hdVar, int i) {
        mt0 mt0Var = this.a;
        mt0Var.getClass();
        mt0Var.presentFragment(new scc(6, null));
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        this.a.x0();
    }

    @Override
    public final void D(float f, int i) {
    }
}
