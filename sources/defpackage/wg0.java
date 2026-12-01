package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class wg0 extends FrameLayout implements ez7 {
    public final atb a;
    public final ub9 b;
    public final a86 c;

    public wg0(Context context, atb atbVar) {
        super(context);
        this.a = atbVar;
        ub9 ub9Var = new ub9(context, atbVar);
        this.b = ub9Var;
        ub9Var.setNestedScrollingEnabled(true);
        ub9Var.setAdapter(a());
        a86 a86Var = new a86(1, false);
        this.c = a86Var;
        ub9Var.setLayoutManager(a86Var);
        ub9Var.setClipToPadding(false);
        addView(ub9Var, vxe.c(-1.0f, -1));
    }

    public cc9 a() {
        return new zx0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint U0 = etb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = etb.j0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, U0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            ub9 ub9Var = this.b;
            if (ub9Var.L(0) == null || ub9Var.L(0).a.getTop() != ub9Var.getPaddingTop()) {
                ub9Var.z0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
