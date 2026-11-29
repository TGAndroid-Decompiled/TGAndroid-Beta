package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
public final class wf9 extends a8 {
    public final int W;
    public long a0;
    public uf9 b0;

    public wf9(int i, wqb wqbVar, Context context) {
        super(0, wqbVar, context, false, false);
        this.W = i;
        setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        int i2 = brb.E8;
        int i3 = brb.F8;
        c(i2, i3);
        g(brb.v0(i3, wqbVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(hm.L(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new xd(this, (byte) 16));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = hm.L(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
