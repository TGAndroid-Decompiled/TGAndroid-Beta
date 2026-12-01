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
public final class wu extends ViewGroup implements frb, cw {
    public CheckBoxBase E;
    public final xl5 a;
    public final cx b;
    public aw c;
    public eb9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public uw x;
    public boolean y;

    public wu(Activity activity, xl5 xl5Var, cx cxVar) {
        super(activity);
        this.a = xl5Var;
        this.b = cxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        aw awVar;
        uw uwVar = this.x;
        if (uwVar != null) {
            awVar = uwVar.i;
        } else {
            awVar = null;
        }
        if (awVar == null) {
            return 0;
        }
        xl5 xl5Var = this.a;
        cx cxVar = this.b;
        if (cxVar != null && cxVar.H) {
            int h = zo8.h(xl5Var, 15.0f, getMeasuredWidth());
            vw vwVar = this.x.c;
            return (h - vwVar.c) - (gl.M(12.0f) * vwVar.f);
        }
        xl5Var.getClass();
        return nm9.y(12.0f, this.x.c.f, (gl.M(15.0f) + this.x.c.c) - ((int) Math.ceil(awVar.d.getLineWidth(0))));
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = gl.M(18.0f);
        if (this.E != null) {
            i = Math.min(Integer.MAX_VALUE, (this.e - gl.M(26.0f)) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        uw uwVar = this.x;
        if (uwVar != null && uwVar.i != null) {
            i = Math.min(i, (this.x.i.m() + a()) - M);
        }
        aw awVar = this.c;
        if (awVar != null) {
            i = Math.min(i, (awVar.m() + awVar.s) - M);
        }
        eb9 eb9Var = this.d;
        if (eb9Var != null) {
            View view = eb9Var.a;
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
        uw uwVar = this.x;
        if (uwVar != null && uwVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        aw awVar = this.c;
        if (awVar != null) {
            i = Math.max(i, awVar.n() + awVar.s + M);
        }
        eb9 eb9Var = this.d;
        if (eb9Var != null) {
            View view = eb9Var.a;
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
            return zo8.C(this.a, 18.0f, awVar.o() + awVar.s);
        }
        eb9 eb9Var = this.d;
        if (eb9Var != null) {
            View view = eb9Var.a;
            if ((view instanceof cw) && (lastLineBoundRight = ((cw) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return zo8.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        eb9 eb9Var = this.d;
        if (eb9Var != null) {
            eb9Var.a.invalidate();
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        eb9 eb9Var = this.d;
        if (eb9Var != null) {
            View view = eb9Var.a;
            if (view instanceof frb) {
                ((frb) view).k(arrayList);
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
        uw uwVar;
        int i;
        int i2;
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            aw awVar = this.x.i;
            xl5 xl5Var = this.a;
            if (awVar != null) {
                canvas.save();
                cx cxVar = this.b;
                if (cxVar != null && cxVar.H) {
                    int h = zo8.h(xl5Var, 15.0f, measuredWidth);
                    vw vwVar = this.x.c;
                    float M = (h - vwVar.c) - (gl.M(12.0f) * vwVar.f);
                    int i3 = this.f + this.h;
                    if (this.y) {
                        i2 = gl.M(1.0f);
                    } else {
                        i2 = 0;
                    }
                    canvas.translate(M, i3 - i2);
                } else {
                    xl5Var.getClass();
                    float y = nm9.y(12.0f, this.x.c.f, (gl.M(15.0f) + this.x.c.c) - ((int) Math.ceil(uwVar.i.d.getLineWidth(0))));
                    int i4 = this.f + this.h;
                    if (this.y) {
                        i = gl.M(1.0f);
                    } else {
                        i = 0;
                    }
                    canvas.translate(y, i4 - i);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.E;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - gl.M(26.0f), this.f, gl.M(20.0f), gl.M(20.0f));
                this.E.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(xl5Var, canvas, this, 0);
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
        eb9 eb9Var = this.d;
        if (eb9Var != null) {
            View view = eb9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(uw uwVar) {
        uw uwVar2 = this.x;
        cx cxVar = this.b;
        if (uwVar2 != uwVar) {
            this.x = uwVar;
            eb9 eb9Var = this.d;
            if (eb9Var != null) {
                removeView(eb9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && cxVar != null) {
                int I = cx.I(pageBlock);
                this.w = I;
                zc9 x = cxVar.x(this, I);
                this.d = (eb9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && cxVar != null) {
            cxVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
