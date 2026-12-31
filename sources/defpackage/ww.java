package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.ui.l;
public final class ww extends View implements zse, ix {
    public final gm5 a;
    public final iy b;
    public gx c;
    public int d;
    public int e;
    public qlc f;

    public ww(Activity activity, gm5 gm5Var, iy iyVar) {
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
        ww wwVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        gm5 gm5Var = this.a;
        gm5Var.getClass();
        this.d = pm.M(18.0f);
        gm5Var.getClass();
        this.e = pm.M(8.0f);
        qlc qlcVar = this.f;
        if (qlcVar != null) {
            urc urcVar = qlcVar.text;
            gm5 gm5Var2 = this.a;
            int i4 = qp8.i(gm5Var2, 36.0f, size);
            qlc qlcVar2 = this.f;
            iy iyVar = this.b;
            if (iyVar != null && iyVar.K) {
                alignment = o3b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            wwVar = this;
            gx n = l.n(gm5Var2, wwVar, null, urcVar, i4, 0, qlcVar2, alignment, 0, this.b);
            wwVar.c = n;
            if (n != null) {
                int height = n.d.getHeight() + wwVar.e;
                int i5 = wwVar.e;
                i3 = height + i5;
                gx gxVar = wwVar.c;
                gxVar.s = wwVar.d;
                gxVar.w = i5;
            } else {
                i3 = 0;
            }
        } else {
            wwVar = this;
            i3 = 1;
        }
        wwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(qlc qlcVar) {
        this.f = qlcVar;
        requestLayout();
    }
}
