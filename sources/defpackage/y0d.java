package defpackage;

import android.content.Context;
import android.view.View;
public final class y0d extends w1d {
    public final k1d m0;

    public y0d(k1d k1dVar, Context context) {
        super(context);
        this.m0 = k1dVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        k1d k1dVar = this.m0;
        if (k1dVar.r > 0 && getMeasuredHeight() > k1dVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, k1dVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        k1d k1dVar = this.m0;
        k1dVar.d1(k1dVar.F0);
        k1dVar.e1(fArr);
    }
}
