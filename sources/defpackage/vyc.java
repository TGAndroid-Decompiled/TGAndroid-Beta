package defpackage;

import android.content.Context;
import android.view.View;
public final class vyc extends tzc {
    public final hzc m0;

    public vyc(hzc hzcVar, Context context) {
        super(context);
        this.m0 = hzcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        hzc hzcVar = this.m0;
        if (hzcVar.r > 0 && getMeasuredHeight() > hzcVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, hzcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        hzc hzcVar = this.m0;
        hzcVar.d1(hzcVar.F0);
        hzcVar.e1(fArr);
    }
}
