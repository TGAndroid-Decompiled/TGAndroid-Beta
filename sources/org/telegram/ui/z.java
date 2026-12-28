package org.telegram.ui;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class z extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    Path a0;

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.save();
        this.a0.rewind();
        RectF rectF = nm.P;
        rectF.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        this.a0.addRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), Path.Direction.CW);
        canvas.clipPath(this.a0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
