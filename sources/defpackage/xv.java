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
public final class xv extends ViewGroup implements gwb, ax {
    public final hp5 a;
    public final ay b;
    public yw c;
    public of9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public ux x;
    public CheckBoxBase y;

    public xv(Activity activity, hp5 hp5Var, ay ayVar) {
        super(activity);
        this.a = hp5Var;
        this.b = ayVar;
        setWillNotDraw(false);
    }

    public final int a() {
        yw ywVar;
        ux uxVar = this.x;
        if (uxVar != null) {
            ywVar = uxVar.i;
        } else {
            ywVar = null;
        }
        if (ywVar == null) {
            return 0;
        }
        hp5 hp5Var = this.a;
        ay ayVar = this.b;
        if (ayVar != null && ayVar.H) {
            int h = dt8.h(hp5Var, 18.0f, getMeasuredWidth());
            vx vxVar = this.x.c;
            return (h - vxVar.b) - (bm.M(20.0f) * vxVar.e);
        }
        hp5Var.getClass();
        return qs9.x(20.0f, this.x.c.e, (bm.M(18.0f) + this.x.c.b) - ((int) Math.ceil(ywVar.d.getLineWidth(0))));
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = bm.M(18.0f);
        ux uxVar = this.x;
        if (uxVar != null && uxVar.i != null) {
            i = Math.min(Integer.MAX_VALUE, (this.x.i.m() + a()) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        yw ywVar = this.c;
        if (ywVar != null) {
            i = Math.min(i, (ywVar.m() + ywVar.s) - M);
        }
        of9 of9Var = this.d;
        if (of9Var != null) {
            View view = of9Var.a;
            if ((view instanceof ax) && (boundLeft = ((ax) view).getBoundLeft()) != -1) {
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
        int M = bm.M(18.0f);
        ux uxVar = this.x;
        if (uxVar != null && uxVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        yw ywVar = this.c;
        if (ywVar != null) {
            i = Math.max(i, ywVar.n() + ywVar.s + M);
        }
        of9 of9Var = this.d;
        if (of9Var != null) {
            View view = of9Var.a;
            if ((view instanceof ax) && (boundRight = ((ax) view).getBoundRight()) != -1) {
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
        yw ywVar = this.c;
        if (ywVar != null) {
            return dt8.D(this.a, 18.0f, ywVar.o() + ywVar.s);
        }
        of9 of9Var = this.d;
        if (of9Var != null) {
            View view = of9Var.a;
            if ((view instanceof ax) && (lastLineBoundRight = ((ax) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return dt8.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        of9 of9Var = this.d;
        if (of9Var != null) {
            of9Var.a.invalidate();
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        of9 of9Var = this.d;
        if (of9Var != null) {
            View view = of9Var.a;
            if (view instanceof gwb) {
                ((gwb) view).j(arrayList);
            }
        }
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            yw ywVar = this.x.i;
            hp5 hp5Var = this.a;
            if (ywVar != null) {
                canvas.save();
                ay ayVar = this.b;
                if (ayVar != null && ayVar.H) {
                    int h = dt8.h(hp5Var, 18.0f, measuredWidth);
                    vx vxVar = this.x.c;
                    canvas.translate((h - vxVar.b) - (bm.M(20.0f) * vxVar.e), this.f + this.h);
                } else {
                    hp5Var.getClass();
                    int M = bm.M(18.0f);
                    ux uxVar = this.x;
                    canvas.translate(qs9.x(20.0f, this.x.c.e, (M + uxVar.c.b) - ((int) Math.ceil(uxVar.i.d.getLineWidth(0)))), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - bm.M(26.0f), this.f, bm.M(20.0f), bm.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(hp5Var, canvas, this, 0);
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
        yw ywVar = this.c;
        if (ywVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, ywVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        of9 of9Var = this.d;
        if (of9Var != null) {
            View view = of9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xv.onMeasure(int, int):void");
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
        ay ayVar = this.b;
        if (uxVar2 != uxVar) {
            this.x = uxVar;
            of9 of9Var = this.d;
            if (of9Var != null) {
                removeView(of9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && ayVar != null) {
                int I = ay.I(pageBlock);
                this.s = I;
                fh9 x = ayVar.x(this, I);
                this.d = (of9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && ayVar != null) {
            ayVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
