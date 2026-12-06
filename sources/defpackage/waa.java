package defpackage;

import android.content.Context;
import android.view.View;
public final class waa extends View {
    public final byte a;
    public final yaa b;

    public waa(yaa yaaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = yaaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        yaa yaaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(yaaVar.d.e), 1073741824));
                return;
            default:
                cba cbaVar = yaaVar.d;
                int i3 = cbaVar.y.J;
                if (i3 >= cbaVar.r.getPaddingTop() && !cbaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
