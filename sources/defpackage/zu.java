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
public final class zu extends ViewGroup implements drb, cw {
    public final yl5 a;
    public final cx b;
    public aw c;
    public db9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public ww x;
    public CheckBoxBase y;

    public zu(Activity activity, yl5 yl5Var, cx cxVar) {
        super(activity);
        this.a = yl5Var;
        this.b = cxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        aw awVar;
        ww wwVar = this.x;
        if (wwVar != null) {
            awVar = wwVar.i;
        } else {
            awVar = null;
        }
        if (awVar == null) {
            return 0;
        }
        yl5 yl5Var = this.a;
        cx cxVar = this.b;
        if (cxVar != null && cxVar.H) {
            int h = yo8.h(yl5Var, 18.0f, getMeasuredWidth());
            xw xwVar = this.x.c;
            return (h - xwVar.b) - (gl.M(20.0f) * xwVar.e);
        }
        yl5Var.getClass();
        return mm9.y(20.0f, this.x.c.e, (gl.M(18.0f) + this.x.c.b) - ((int) Math.ceil(awVar.d.getLineWidth(0))));
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = gl.M(18.0f);
        ww wwVar = this.x;
        if (wwVar != null && wwVar.i != null) {
            i = Math.min(Integer.MAX_VALUE, (this.x.i.m() + a()) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        aw awVar = this.c;
        if (awVar != null) {
            i = Math.min(i, (awVar.m() + awVar.s) - M);
        }
        db9 db9Var = this.d;
        if (db9Var != null) {
            View view = db9Var.a;
            if ((view instanceof cw) && (boundLeft = ((cw) view).getBoundLeft()) != -1) {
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
        int M = gl.M(18.0f);
        ww wwVar = this.x;
        if (wwVar != null && wwVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        aw awVar = this.c;
        if (awVar != null) {
            i = Math.max(i, awVar.n() + awVar.s + M);
        }
        db9 db9Var = this.d;
        if (db9Var != null) {
            View view = db9Var.a;
            if ((view instanceof cw) && (boundRight = ((cw) view).getBoundRight()) != -1) {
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
        aw awVar = this.c;
        if (awVar != null) {
            return yo8.C(this.a, 18.0f, awVar.o() + awVar.s);
        }
        db9 db9Var = this.d;
        if (db9Var != null) {
            View view = db9Var.a;
            if ((view instanceof cw) && (lastLineBoundRight = ((cw) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return yo8.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        db9 db9Var = this.d;
        if (db9Var != null) {
            db9Var.a.invalidate();
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        db9 db9Var = this.d;
        if (db9Var != null) {
            View view = db9Var.a;
            if (view instanceof drb) {
                ((drb) view).k(arrayList);
            }
        }
        aw awVar = this.c;
        if (awVar != null) {
            arrayList.add(awVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            aw awVar = this.x.i;
            yl5 yl5Var = this.a;
            if (awVar != null) {
                canvas.save();
                cx cxVar = this.b;
                if (cxVar != null && cxVar.H) {
                    int h = yo8.h(yl5Var, 18.0f, measuredWidth);
                    xw xwVar = this.x.c;
                    canvas.translate((h - xwVar.b) - (gl.M(20.0f) * xwVar.e), this.f + this.h);
                } else {
                    yl5Var.getClass();
                    int M = gl.M(18.0f);
                    ww wwVar = this.x;
                    canvas.translate(mm9.y(20.0f, this.x.c.e, (M + wwVar.c.b) - ((int) Math.ceil(wwVar.i.d.getLineWidth(0)))), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - gl.M(26.0f), this.f, gl.M(20.0f), gl.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(yl5Var, canvas, this, 0);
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
        aw awVar = this.c;
        if (awVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, awVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        db9 db9Var = this.d;
        if (db9Var != null) {
            View view = db9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(ww wwVar) {
        ww wwVar2 = this.x;
        cx cxVar = this.b;
        if (wwVar2 != wwVar) {
            this.x = wwVar;
            db9 db9Var = this.d;
            if (db9Var != null) {
                removeView(db9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && cxVar != null) {
                int I = cx.I(pageBlock);
                this.s = I;
                yc9 x = cxVar.x(this, I);
                this.d = (db9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && cxVar != null) {
            cxVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
