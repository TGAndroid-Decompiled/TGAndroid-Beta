package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class y71 extends v71 {
    public final h81 d;

    public y71(h81 h81Var, Context context) {
        super(context);
        this.d = h81Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = pm.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 29));
    }
}
