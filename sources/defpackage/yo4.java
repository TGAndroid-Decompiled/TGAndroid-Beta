package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class yo4 extends FrameLayout {
    public final byte a;
    public final gp4 b;

    public yo4(gp4 gp4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = gp4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                gp4 gp4Var = this.b;
                z6a z6aVar = gp4Var.J;
                if (z6aVar != null && z6aVar.a()) {
                    gp4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    gp4Var.J.draw(canvas);
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yo4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                gp4 gp4Var = this.b;
                knc kncVar = gp4Var.I;
                if (kncVar.j) {
                    kncVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    kncVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                gp4Var.b.D0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
