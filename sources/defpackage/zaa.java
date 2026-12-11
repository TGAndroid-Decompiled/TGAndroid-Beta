package defpackage;

import android.content.Context;
import android.view.View;
public final class zaa extends ye9 implements seb {
    public final qba g3;
    public final qba h3;

    public zaa(qba qbaVar, Context context, e83 e83Var) {
        super(context, e83Var);
        this.h3 = qbaVar;
        this.g3 = qbaVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = am.M(this.g3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.h3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
