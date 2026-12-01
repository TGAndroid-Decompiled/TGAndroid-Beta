package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class wg0 extends FrameLayout implements az7 {
    public final vsb a;
    public final qb9 b;
    public final a86 c;

    public wg0(Context context, vsb vsbVar) {
        super(context);
        this.a = vsbVar;
        qb9 qb9Var = new qb9(context, vsbVar);
        this.b = qb9Var;
        qb9Var.setNestedScrollingEnabled(true);
        qb9Var.setAdapter(a());
        a86 a86Var = new a86(1, false);
        this.c = a86Var;
        qb9Var.setLayoutManager(a86Var);
        qb9Var.setClipToPadding(false);
        addView(qb9Var, rxe.c(-1.0f, -1));
    }

    public yb9 a() {
        return new zx0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint U0 = zsb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = zsb.j0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, U0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            qb9 qb9Var = this.b;
            if (qb9Var.L(0) == null || qb9Var.L(0).a.getTop() != qb9Var.getPaddingTop()) {
                qb9Var.z0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
