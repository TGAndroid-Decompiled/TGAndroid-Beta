package defpackage;

import android.content.Context;
import android.view.View;
public final class z74 extends pkb {
    public final byte S;

    public z74(Context context, boolean z, f6c f6cVar, byte b) {
        super(f6cVar, context, z);
        this.S = b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.S) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(82.0f), 1073741824));
                return;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(82.0f), 1073741824));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(82.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(82.0f), 1073741824));
                return;
        }
    }
}
