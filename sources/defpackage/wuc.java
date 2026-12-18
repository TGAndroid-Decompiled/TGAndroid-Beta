package defpackage;

import android.content.Context;
public final class wuc extends wtc {
    public final f6c f0;
    public pq2 g0;
    public boolean h0;

    public wuc(Context context, f6c f6cVar) {
        super(6, 0, f6cVar, context, false, false);
        this.f0 = f6cVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-cm.O(0.33f));
        this.c.setTranslationY(-cm.O(0.67f));
    }

    @Override
    public final void i(int i) {
        pq2 pq2Var;
        super.i(i);
        if (this.h0 && (pq2Var = this.g0) != null) {
            this.a.setImageDrawable(pq2Var);
        }
    }
}
