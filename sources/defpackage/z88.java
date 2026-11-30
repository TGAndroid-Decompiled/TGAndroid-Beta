package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class z88 extends vk5 {
    public final mm d;
    public final mm e;
    public final he1 f;
    public final mm h;
    public final mm n;
    public boolean r;
    public boolean s;
    public final r98 w;
    public final jgb x;
    public final t98 y;

    public z88(t98 t98Var, Context context, r98 r98Var, jgb jgbVar) {
        super(context);
        this.y = t98Var;
        this.w = r98Var;
        this.x = jgbVar;
        v43 v43Var = v43.f;
        this.d = new mm(150L, this, v43Var);
        this.e = new mm(150L, this, v43Var);
        this.f = new he1(32, 102, 240);
        mm mmVar = new mm(this);
        this.h = mmVar;
        mm mmVar2 = new mm(this);
        this.n = mmVar2;
        mmVar.g = 500L;
        mmVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z88.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z88.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        fc6 fc6Var;
        t98 t98Var = this.y;
        c30 c30Var = t98Var.C2;
        if (t98Var.A1 && !t98Var.S2 && ((ix) c30Var.e) != null && (fc6Var = (fc6) c30Var.b) != null && fc6Var.p() && ((ix) c30Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.Z0) {
            if (this.r) {
                w21 w21Var = w21.x;
                if (w21Var != null && view == w21Var.e) {
                    if (this.s) {
                        return super.drawChild(canvas, view, j);
                    }
                    return true;
                }
                return super.drawChild(canvas, view, j);
            }
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y.a1.i();
        setTag(2131296353, new s10(this, (byte) 14));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t98 t98Var = this.y;
        t98Var.a1.j();
        setTag(2131296353, null);
        p98 p98Var = t98Var.G1;
        if (p98Var != null) {
            jgb jgbVar = ((agb) p98Var).d;
            jgbVar.Y0 = false;
            jgbVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.o0.getLayoutParams();
        layoutParams.rightMargin = hl.M(42.0f);
        layoutParams.topMargin = hl.M(15.0f);
        super.onMeasure(i, i2);
    }
}
