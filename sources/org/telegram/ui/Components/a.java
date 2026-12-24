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
    public final h8c c;
    public final ChatActivityEnterView d;

    public a(ChatActivityEnterView chatActivityEnterView, Activity activity, h8c h8cVar) {
        super(activity);
        this.d = chatActivityEnterView;
        this.c = h8cVar;
        this.a = new Paint(1);
        this.b = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.d;
        if (!chatActivityEnterView.e1 && !chatActivityEnterView.o9) {
            xz1 xz1Var = chatActivityEnterView.W0;
            float f = 1.0f;
            if (xz1Var != null && xz1Var.getVisibility() == 0) {
                f = 1.0f - chatActivityEnterView.W0.getAlpha();
            }
            float O = cn.O(19.0f);
            int M0 = chatActivityEnterView.M0(l8c.Je);
            Paint paint = this.a;
            paint.setColor(M0);
            float O2 = cn.O(3.0f);
            float O3 = cn.O(38.0f);
            float measuredWidth = (getMeasuredWidth() - cn.O(38.0f)) - O2;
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
        if (this.d.o9) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r37) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.a.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
