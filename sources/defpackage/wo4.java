package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class wo4 extends FrameLayout {
    public final byte a;
    public final ep4 b;

    public wo4(ep4 ep4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = ep4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                ep4 ep4Var = this.b;
                t6a t6aVar = ep4Var.J;
                if (t6aVar != null && t6aVar.a()) {
                    ep4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    ep4Var.J.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wo4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                ep4 ep4Var = this.b;
                zmc zmcVar = ep4Var.I;
                if (zmcVar.j) {
                    zmcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    zmcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                ep4Var.b.E0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
