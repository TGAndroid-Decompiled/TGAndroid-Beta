package defpackage;

import android.content.Context;
public final class xif extends whf {
    public final wue f0;
    public in2 g0;
    public boolean h0;

    public xif(Context context, wue wueVar) {
        super(6, 0, wueVar, context, false, false);
        this.f0 = wueVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-pm.O(0.33f));
        this.c.setTranslationY(-pm.O(0.67f));
    }

    @Override
    public final void i(int i) {
        in2 in2Var;
        super.i(i);
        if (this.h0 && (in2Var = this.g0) != null) {
            this.a.setImageDrawable(in2Var);
        }
    }
}
