package defpackage;

import android.content.Context;
import android.view.View;
public final class wnb extends fmb {
    public final xnb S;

    public wnb(xnb xnbVar, Context context, krd krdVar) {
        super(krdVar, context, false);
        this.S = xnbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        bob bobVar = this.S.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bobVar.H1, 1073741824), View.MeasureSpec.makeMeasureSpec(bobVar.H1, 1073741824));
    }
}
