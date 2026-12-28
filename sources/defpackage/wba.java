package defpackage;

import android.content.Context;
import android.view.View;
public final class wba extends View {
    public final byte a;
    public final yba b;

    public wba(yba ybaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ybaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        yba ybaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(ybaVar.d.e), 1073741824));
                return;
            default:
                cca ccaVar = ybaVar.d;
                int i3 = ccaVar.y.J;
                if (i3 >= ccaVar.r.getPaddingTop() && !ccaVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
