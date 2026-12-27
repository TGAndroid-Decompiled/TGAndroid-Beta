package defpackage;

import android.content.Context;
import android.view.View;
public final class yla extends View {
    public final byte a;
    public final ama b;

    public yla(ama amaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = amaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ama amaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(amaVar.d.e), 1073741824));
                return;
            default:
                ema emaVar = amaVar.d;
                int i3 = emaVar.y.J;
                if (i3 >= emaVar.r.getPaddingTop() && !emaVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
