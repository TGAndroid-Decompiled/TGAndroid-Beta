package defpackage;

import android.content.Context;
import android.view.View;
public final class w0d extends u1d {
    public final i1d m0;

    public w0d(i1d i1dVar, Context context) {
        super(context);
        this.m0 = i1dVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        i1d i1dVar = this.m0;
        if (i1dVar.r > 0 && getMeasuredHeight() > i1dVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, i1dVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        i1d i1dVar = this.m0;
        i1dVar.d1(i1dVar.F0);
        i1dVar.e1(fArr);
    }
}
