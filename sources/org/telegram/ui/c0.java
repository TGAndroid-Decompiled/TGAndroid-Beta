package org.telegram.ui;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class c0 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    Path U;

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.save();
        this.U.rewind();
        RectF rectF = hl.P;
        rectF.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        this.U.addRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), Path.Direction.CW);
        canvas.clipPath(this.U);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
