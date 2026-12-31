package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.ui.l;
public final class xw extends View implements zse, ix {
    public final gm5 a;
    public final iy b;
    public gx c;
    public int d;
    public int e;
    public rlc f;

    public xw(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.a = gm5Var;
        this.b = iyVar;
    }

    @Override
    public final void f(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
    }

    @Override
    public int getBoundLeft() {
        gx gxVar = this.c;
        if (gxVar == null) {
            return -1;
        }
        int i = gxVar.s;
        return qp8.i(this.a, 18.0f, gxVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        gx gxVar = this.c;
        if (gxVar == null) {
            return -1;
        }
        int i = gxVar.s;
        return qp8.D(this.a, 18.0f, gxVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        gx gxVar = this.c;
        if (gxVar == null) {
            return -1;
        }
        int i = gxVar.s;
        return qp8.D(this.a, 18.0f, gxVar.o() + i);
    }

    public int getMinWidth() {
        return qp8.a(this);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f != null && this.c != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            l.s(this.a, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        gx gxVar = this.c;
        if (gxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754858, l.g(this.a, this.b, gxVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        xw xwVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        gm5 gm5Var = this.a;
        gm5Var.getClass();
        this.d = pm.M(18.0f);
        gm5Var.getClass();
        this.e = pm.M(8.0f);
        rlc rlcVar = this.f;
        if (rlcVar != null) {
            urc urcVar = rlcVar.text;
            gm5 gm5Var2 = this.a;
            int i4 = qp8.i(gm5Var2, 36.0f, size);
            rlc rlcVar2 = this.f;
            iy iyVar = this.b;
            if (iyVar != null && iyVar.K) {
                alignment = o3b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            xwVar = this;
            gx n = l.n(gm5Var2, xwVar, null, urcVar, i4, 0, rlcVar2, alignment, 0, this.b);
            xwVar.c = n;
            if (n != null) {
                gm5Var.getClass();
                i3 = xwVar.c.d.getHeight() + pm.M(16.0f);
                gx gxVar = xwVar.c;
                gxVar.s = xwVar.d;
                gxVar.w = xwVar.e;
            } else {
                i3 = 0;
            }
        } else {
            xwVar = this;
            i3 = 1;
        }
        xwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(rlc rlcVar) {
        this.f = rlcVar;
        requestLayout();
    }
}
