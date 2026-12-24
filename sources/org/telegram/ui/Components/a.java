package org.telegram.ui.Components;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class a extends FrameLayout {
    public final Paint a;
    public final RectF b;
    public final k0c c;
    public final ChatActivityEnterView d;

    public a(ChatActivityEnterView chatActivityEnterView, Activity activity, k0c k0cVar) {
        super(activity);
        this.d = chatActivityEnterView;
        this.c = k0cVar;
        this.a = new Paint(1);
        this.b = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.d;
        if (!chatActivityEnterView.b1 && !chatActivityEnterView.R7) {
            wx1 wx1Var = chatActivityEnterView.T0;
            float f = 1.0f;
            if (wx1Var != null && wx1Var.getVisibility() == 0) {
                f = 1.0f - chatActivityEnterView.T0.getAlpha();
            }
            float O = bm.O(19.0f);
            int J0 = chatActivityEnterView.J0(p0c.Je);
            Paint paint = this.a;
            paint.setColor(J0);
            float O2 = bm.O(3.0f);
            float O3 = bm.O(38.0f);
            float measuredWidth = (getMeasuredWidth() - bm.O(38.0f)) - O2;
            float measuredHeight = (getMeasuredHeight() - O3) - O2;
            float measuredWidth2 = getMeasuredWidth() - O2;
            float measuredHeight2 = getMeasuredHeight() - O2;
            RectF rectF = this.b;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            canvas.save();
            canvas.scale(f, f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF, O, O, paint);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.d.R7) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.a.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
