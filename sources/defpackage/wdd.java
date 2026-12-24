package defpackage;

import android.content.Context;
import android.view.View;
public final class wdd extends ved {
    public final ied q0;

    public wdd(ied iedVar, Context context) {
        super(context);
        this.q0 = iedVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        ied iedVar = this.q0;
        if (iedVar.r > 0 && getMeasuredHeight() > iedVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, iedVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        ied iedVar = this.q0;
        iedVar.k1(iedVar.I0);
        iedVar.l1(fArr);
    }
}
