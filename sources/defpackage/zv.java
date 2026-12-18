package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.o;
public final class zv extends ViewGroup implements j4c, cx {
    public final bu5 a;
    public final dy b;
    public ax c;
    public lm9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public wx x;
    public CheckBoxBase y;

    public zv(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.a = bu5Var;
        this.b = dyVar;
        setWillNotDraw(false);
    }

    public final int a() {
        ax axVar;
        wx wxVar = this.x;
        if (wxVar != null) {
            axVar = wxVar.i;
        } else {
            axVar = null;
        }
        if (axVar == null) {
            return 0;
        }
        bu5 bu5Var = this.a;
        dy dyVar = this.b;
        if (dyVar != null && dyVar.K) {
            int h = wz8.h(bu5Var, 18.0f, getMeasuredWidth());
            xx xxVar = this.x.c;
            return (h - xxVar.b) - (cm.M(20.0f) * xxVar.e);
        }
        bu5Var.getClass();
        return le9.y(20.0f, this.x.c.e, (cm.M(18.0f) + this.x.c.b) - ((int) Math.ceil(axVar.d.getLineWidth(0))));
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = cm.M(18.0f);
        wx wxVar = this.x;
        if (wxVar != null && wxVar.i != null) {
            i = Math.min(Integer.MAX_VALUE, (this.x.i.m() + a()) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        ax axVar = this.c;
        if (axVar != null) {
            i = Math.min(i, (axVar.m() + axVar.s) - M);
        }
        lm9 lm9Var = this.d;
        if (lm9Var != null) {
            View view = lm9Var.a;
            if ((view instanceof cx) && (boundLeft = ((cx) view).getBoundLeft()) != -1) {
                i = Math.min(i, this.n + boundLeft);
            }
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i;
    }

    @Override
    public int getBoundRight() {
        int i;
        int boundRight;
        this.a.getClass();
        int M = cm.M(18.0f);
        wx wxVar = this.x;
        if (wxVar != null && wxVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        ax axVar = this.c;
        if (axVar != null) {
            i = Math.max(i, axVar.n() + axVar.s + M);
        }
        lm9 lm9Var = this.d;
        if (lm9Var != null) {
            View view = lm9Var.a;
            if ((view instanceof cx) && (boundRight = ((cx) view).getBoundRight()) != -1) {
                i = Math.max(i, this.n + boundRight);
            }
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return i;
    }

    @Override
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        ax axVar = this.c;
        if (axVar != null) {
            return wz8.D(this.a, 18.0f, axVar.o() + axVar.s);
        }
        lm9 lm9Var = this.d;
        if (lm9Var != null) {
            View view = lm9Var.a;
            if ((view instanceof cx) && (lastLineBoundRight = ((cx) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return wz8.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        lm9 lm9Var = this.d;
        if (lm9Var != null) {
            lm9Var.a.invalidate();
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        lm9 lm9Var = this.d;
        if (lm9Var != null) {
            View view = lm9Var.a;
            if (view instanceof j4c) {
                ((j4c) view).j(arrayList);
            }
        }
        ax axVar = this.c;
        if (axVar != null) {
            arrayList.add(axVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            ax axVar = this.x.i;
            bu5 bu5Var = this.a;
            if (axVar != null) {
                canvas.save();
                dy dyVar = this.b;
                if (dyVar != null && dyVar.K) {
                    int h = wz8.h(bu5Var, 18.0f, measuredWidth);
                    xx xxVar = this.x.c;
                    canvas.translate((h - xxVar.b) - (cm.M(20.0f) * xxVar.e), this.f + this.h);
                } else {
                    bu5Var.getClass();
                    int M = cm.M(18.0f);
                    wx wxVar = this.x;
                    canvas.translate(le9.y(20.0f, this.x.c.e, (M + wxVar.c.b) - ((int) Math.ceil(wxVar.i.d.getLineWidth(0)))), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - cm.M(26.0f), this.f, cm.M(20.0f), cm.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(bu5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        ax axVar = this.c;
        if (axVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, axVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        lm9 lm9Var = this.d;
        if (lm9Var != null) {
            View view = lm9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(wx wxVar) {
        wx wxVar2 = this.x;
        dy dyVar = this.b;
        if (wxVar2 != wxVar) {
            this.x = wxVar;
            lm9 lm9Var = this.d;
            if (lm9Var != null) {
                removeView(lm9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && dyVar != null) {
                int I = dy.I(pageBlock);
                this.s = I;
                co9 x = dyVar.x(this, I);
                this.d = (lm9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && dyVar != null) {
            dyVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
