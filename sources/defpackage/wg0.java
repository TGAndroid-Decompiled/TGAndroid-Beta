package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class wg0 extends FrameLayout implements dz7 {
    public final ysb a;
    public final tb9 b;
    public final b86 c;

    public wg0(Context context, ysb ysbVar) {
        super(context);
        this.a = ysbVar;
        tb9 tb9Var = new tb9(context, ysbVar);
        this.b = tb9Var;
        tb9Var.setNestedScrollingEnabled(true);
        tb9Var.setAdapter(a());
        b86 b86Var = new b86(1, false);
        this.c = b86Var;
        tb9Var.setLayoutManager(b86Var);
        tb9Var.setClipToPadding(false);
        addView(tb9Var, uxe.c(-1.0f, -1));
    }

    public bc9 a() {
        return new zx0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint U0 = ctb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = ctb.j0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, U0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            tb9 tb9Var = this.b;
            if (tb9Var.L(0) == null || tb9Var.L(0).a.getTop() != tb9Var.getPaddingTop()) {
                tb9Var.z0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
