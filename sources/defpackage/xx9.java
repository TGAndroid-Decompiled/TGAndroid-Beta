package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class xx9 extends b6b {
    public boolean a0;
    public final Paint b0;
    private final Path c0;
    public final RectF d0;
    public final ey9 e0;

    public xx9(ey9 ey9Var, Context context) {
        super(context, null);
        this.e0 = ey9Var;
        this.b0 = new Paint(1);
        this.c0 = new Path();
        this.d0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ey9 ey9Var = this.e0;
        Rect rect = ey9Var.x;
        int q1 = ord.q1(ey9Var.M, ey9Var.getThemedColor(ord.X5));
        Paint paint = this.b0;
        paint.setColor(q1);
        if (ey9Var.I && ey9Var.y != null) {
            RectF rectF = this.d0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-an.M(7.0f), -an.M(7.0f));
            float V1 = an.V1(an.O(22.0f), 0.0f, ey9Var.M);
            an.Z1(ey9Var.M, ey9Var.H, rectF, rectF);
            rect.set(ey9Var.y.getBounds());
            ey9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            ey9Var.y.s(V1);
            ey9Var.y.setAlpha((int) ((1.0f - ey9Var.M) * 255.0f));
            ey9Var.y.draw(canvas);
            ey9Var.y.setBounds(rect);
            rectF.inset(an.M(7.0f), an.M(7.0f));
            canvas.drawRoundRect(rectF, V1, V1, paint);
            if (ey9Var.w != null) {
                canvas.save();
                canvas.translate(an.Y1(ey9Var.M, ey9Var.K[0], ey9Var.L[0]), an.Y1(ey9Var.M, ey9Var.K[1], ey9Var.L[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, ey9Var.w.getWidth(), ey9Var.w.getHeight(), (int) ((1.0f - ey9Var.M) * 255.0f), 31);
                ey9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(an.V1(rectF.right, (ey9Var.C0.getX() + (ey9Var.e0.getX() + (ey9Var.d0.getX() + ey9Var.c0.getX()))) + ey9Var.C0.getWidth(), ey9Var.M) - ey9Var.w.s2.getWidth(), an.V1(rectF.bottom, (ey9Var.C0.getY() + (ey9Var.e0.getY() + (ey9Var.d0.getY() + ey9Var.c0.getY()))) + ey9Var.C0.getHeight(), ey9Var.M) - ey9Var.w.s2.getHeight());
                canvas.saveLayerAlpha(-an.M(6.0f), -an.M(6.0f), ey9Var.w.s2.getWidth(), ey9Var.w.s2.getHeight(), (int) ((1.0f - ey9Var.M) * 255.0f), 31);
                ey9Var.w.s2.draw(canvas);
                canvas.restore();
                canvas.restore();
            }
            canvas.save();
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        ey9 ey9Var = this.e0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (ey9Var.A0()) {
                sw2.v(null, 2131745564, new x51(ey9Var.b0, ey9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!ey9Var.T.m3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
