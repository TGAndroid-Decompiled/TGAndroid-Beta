package org.telegram.ui;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class c0 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    Path a0;

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.save();
        this.a0.rewind();
        RectF rectF = cn.P;
        rectF.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        this.a0.addRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), Path.Direction.CW);
        canvas.clipPath(this.a0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
