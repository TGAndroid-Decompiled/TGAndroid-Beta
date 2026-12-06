package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class zg4 extends ba5 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final ce9 V;
    public boolean W;
    public boolean X;

    public zg4(int i, bd5 bd5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = bd5Var;
        this.U = 0;
    }

    public boolean A1() {
        return true;
    }

    @Override
    public final void P() {
        this.Q.clear();
        z1();
    }

    @Override
    public final void U(RecyclerView recyclerView, int i, int i2) {
        super.U(recyclerView, i, i2);
        z1();
    }

    @Override
    public final void V(RecyclerView recyclerView) {
        this.Q.clear();
        z1();
        super.V(recyclerView);
    }

    @Override
    public final void W(RecyclerView recyclerView, int i, int i2) {
        super.W(recyclerView, i, i2);
        z1();
    }

    @Override
    public final void X(RecyclerView recyclerView, int i, int i2) {
        super.X(recyclerView, i, i2);
        z1();
    }

    @Override
    public final void Y() {
        z1();
    }

    @Override
    public final void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.Z(recyclerView, i, i2, obj);
        z1();
    }

    @Override
    public final void c0(ij2 ij2Var, bf9 bf9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(ij2Var, bf9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.H(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((qe9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        ce9 ce9Var;
        ie9 adapter;
        int i;
        ce9 ce9Var2;
        if (this.S > 0 && A1() && (adapter = (ce9Var = this.V).getAdapter()) != null) {
            int i2 = this.J;
            boolean z = true;
            int b = adapter.b() - 1;
            qp qpVar = this.O;
            boolean z2 = true;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = this.U;
                if (i3 < b) {
                    int i6 = qpVar.i(i3);
                    i4 += i6;
                    if (i6 == i2 || i4 > i2) {
                        z2 = z;
                        i4 = i6;
                    }
                    if (!z2) {
                        ce9Var2 = ce9Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
                        ef9 ef9Var = (ef9) sparseArray.get(d, null);
                        if (ef9Var == null) {
                            ef9Var = adapter.a(ce9Var, d);
                            View view = ef9Var.a;
                            sparseArray.put(d, ef9Var);
                            if (view.getLayoutParams() == null) {
                                view.setLayoutParams(n());
                            }
                        }
                        View view2 = ef9Var.a;
                        if (this.W) {
                            adapter.t(ef9Var, i3);
                        }
                        qe9 qe9Var = (qe9) view2.getLayoutParams();
                        ce9Var2 = ce9Var;
                        view2.measure(pe9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) qe9Var).leftMargin + ((ViewGroup.MarginLayoutParams) qe9Var).rightMargin, ((ViewGroup.MarginLayoutParams) qe9Var).width), pe9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) qe9Var).topMargin + ((ViewGroup.MarginLayoutParams) qe9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) qe9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - ce9Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    ce9Var = ce9Var2;
                    z = true;
                } else {
                    ce9Var2 = ce9Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - ce9Var2.getPaddingBottom());
        }
    }

    public zg4(int i, int i2, ce9 ce9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = ce9Var;
        this.U = i2;
    }
}
