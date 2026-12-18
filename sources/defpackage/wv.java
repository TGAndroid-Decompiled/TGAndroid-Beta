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
public final class wv extends ViewGroup implements j4c, cx {
    public CheckBoxBase H;
    public final bu5 a;
    public final dy b;
    public ax c;
    public lm9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public ux x;
    public boolean y;

    public wv(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.a = bu5Var;
        this.b = dyVar;
        setWillNotDraw(false);
    }

    public final int a() {
        ax axVar;
        ux uxVar = this.x;
        if (uxVar != null) {
            axVar = uxVar.i;
        } else {
            axVar = null;
        }
        if (axVar == null) {
            return 0;
        }
        bu5 bu5Var = this.a;
        dy dyVar = this.b;
        if (dyVar != null && dyVar.K) {
            int h = wz8.h(bu5Var, 15.0f, getMeasuredWidth());
            vx vxVar = this.x.c;
            return (h - vxVar.c) - (cm.M(12.0f) * vxVar.f);
        }
        bu5Var.getClass();
        return le9.y(12.0f, this.x.c.f, (cm.M(15.0f) + this.x.c.c) - ((int) Math.ceil(axVar.d.getLineWidth(0))));
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = cm.M(18.0f);
        if (this.H != null) {
            i = Math.min(Integer.MAX_VALUE, (this.e - cm.M(26.0f)) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        ux uxVar = this.x;
        if (uxVar != null && uxVar.i != null) {
            i = Math.min(i, (this.x.i.m() + a()) - M);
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
        ux uxVar = this.x;
        if (uxVar != null && uxVar.i != null) {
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
        ux uxVar;
        int i;
        int i2;
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            ax axVar = this.x.i;
            bu5 bu5Var = this.a;
            if (axVar != null) {
                canvas.save();
                dy dyVar = this.b;
                if (dyVar != null && dyVar.K) {
                    int h = wz8.h(bu5Var, 15.0f, measuredWidth);
                    vx vxVar = this.x.c;
                    float M = (h - vxVar.c) - (cm.M(12.0f) * vxVar.f);
                    int i3 = this.f + this.h;
                    if (this.y) {
                        i2 = cm.M(1.0f);
                    } else {
                        i2 = 0;
                    }
                    canvas.translate(M, i3 - i2);
                } else {
                    bu5Var.getClass();
                    float y = le9.y(12.0f, this.x.c.f, (cm.M(15.0f) + this.x.c.c) - ((int) Math.ceil(uxVar.i.d.getLineWidth(0))));
                    int i4 = this.f + this.h;
                    if (this.y) {
                        i = cm.M(1.0f);
                    } else {
                        i = 0;
                    }
                    canvas.translate(y, i4 - i);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.H;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - cm.M(26.0f), this.f, cm.M(20.0f), cm.M(20.0f));
                this.H.a(canvas);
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
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wv.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(ux uxVar) {
        ux uxVar2 = this.x;
        dy dyVar = this.b;
        if (uxVar2 != uxVar) {
            this.x = uxVar;
            lm9 lm9Var = this.d;
            if (lm9Var != null) {
                removeView(lm9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && dyVar != null) {
                int I = dy.I(pageBlock);
                this.w = I;
                co9 x = dyVar.x(this, I);
                this.d = (lm9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && dyVar != null) {
            dyVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
