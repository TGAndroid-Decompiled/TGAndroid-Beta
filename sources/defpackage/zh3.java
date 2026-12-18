package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
public final class zh3 extends vkc {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public zh3(ai3 ai3Var) {
        d(ai3Var);
        this.J = ai3Var.w0;
        this.K = ai3Var.x0;
        this.L = ai3Var.y0;
        this.M = ai3Var.z0;
        this.N = ai3Var.A0;
        this.O = ai3Var.B0;
        this.P = ai3Var.C0;
        SparseArray sparseArray = ai3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = ai3Var.E0.clone();
    }

    @Override
    public final void a(tkc tkcVar) {
        this.H.put(tkcVar.a, tkcVar);
    }

    @Override
    public final wkc b() {
        return new ai3(this);
    }

    @Override
    public final vkc c() {
        super.c();
        return this;
    }

    public zh3() {
        this.Q = new SparseArray();
        this.R = new SparseBooleanArray();
        this.J = true;
        this.K = true;
        this.L = true;
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = true;
    }
}
