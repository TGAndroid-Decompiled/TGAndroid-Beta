package defpackage;

import android.content.Context;
import android.view.View;
public final class za4 extends nwa {
    public final byte U;

    public za4(Context context, gr5 gr5Var, byte b) {
        super(context, gr5Var);
        this.U = b;
    }

    @Override
    public final boolean H() {
        switch (this.U) {
            case 0:
            case 1:
                return false;
            default:
                return super.H();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.U) {
            case 2:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 3:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }
}
