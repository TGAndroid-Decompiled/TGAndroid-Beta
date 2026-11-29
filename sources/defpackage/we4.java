package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class we4 extends v66 {
    public final SparseArray I;
    public int J;
    public int K;
    public int L;
    public int M;
    public final u99 N;
    public boolean O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final boolean T;

    public we4(int i, int i2, u99 u99Var) {
        super(1, false);
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = u99Var;
        this.M = i;
    }

    @Override
    public final void O(View view) {
        xa9 U;
        if (this.T) {
            u99 u99Var = this.N;
            View G = u99Var.G(view);
            if (G == null) {
                U = null;
            } else {
                U = u99Var.U(G);
            }
            if (U.b() == A() - 1) {
                ((ViewGroup.MarginLayoutParams) ((ja9) view.getLayoutParams())).height = Math.max(this.J, 0);
            }
        }
        super.O(view);
    }

    @Override
    public final void P() {
        this.I.clear();
        o1();
    }

    @Override
    public final void U(RecyclerView recyclerView, int i, int i2) {
        o1();
    }

    @Override
    public final void V(RecyclerView recyclerView) {
        this.I.clear();
        o1();
    }

    @Override
    public final void W(RecyclerView recyclerView, int i, int i2) {
        o1();
    }

    @Override
    public final void X(RecyclerView recyclerView, int i, int i2) {
        o1();
    }

    @Override
    public final void Y() {
        o1();
    }

    @Override
    public final void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        o1();
        o1();
    }

    @Override
    public final void c0(vi2 vi2Var, ua9 ua9Var, int i, int i2) {
        int i3 = this.K;
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.K = size;
        if (i3 != size) {
            o1();
        }
        super.c0(vi2Var, ua9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.Q;
    }

    public final void o1() {
        u99 u99Var;
        aa9 adapter;
        if (this.K <= 0 || (adapter = (u99Var = this.N).getAdapter()) == null) {
            return;
        }
        int b = adapter.b() - 1;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.O; i3 < b; i3++) {
            int d = adapter.d(i3);
            SparseArray sparseArray = this.I;
            xa9 xa9Var = (xa9) sparseArray.get(d, null);
            if (xa9Var == null) {
                xa9Var = adapter.a(u99Var, d);
                View view = xa9Var.a;
                sparseArray.put(d, xa9Var);
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(n());
                }
            }
            View view2 = xa9Var.a;
            if (this.P) {
                adapter.t(xa9Var, i3);
            }
            ja9 ja9Var = (ja9) view2.getLayoutParams();
            view2.measure(ia9.s(d(), this.L, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) ja9Var).leftMargin + ((ViewGroup.MarginLayoutParams) ja9Var).rightMargin, ((ViewGroup.MarginLayoutParams) ja9Var).width), ia9.s(this.Q, this.K, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) ja9Var).topMargin + ((ViewGroup.MarginLayoutParams) ja9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) ja9Var).height));
            i += view2.getMeasuredHeight();
            if (i3 == 0) {
                i2 = view2.getMeasuredHeight();
            }
            boolean z = this.R;
            int i4 = this.K;
            if (z) {
                if (i >= i4 + i2) {
                    break;
                }
            } else if (i >= i4) {
                break;
            }
        }
        boolean z2 = this.R;
        int i5 = this.S;
        int i6 = this.K - i;
        if (z2) {
            this.J = Math.max(i5, ((i6 - this.M) - u99Var.getPaddingBottom()) + i2);
        } else {
            this.J = Math.max(i5, (i6 - this.M) - u99Var.getPaddingBottom());
        }
    }

    public we4(int i, u99 u99Var) {
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = u99Var;
        this.M = i;
    }
}
