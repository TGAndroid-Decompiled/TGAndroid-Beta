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
public final class xw extends ViewGroup implements ppd, ay {
    public final zu5 a;
    public final bz b;
    public yx c;
    public yn9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public vy x;
    public CheckBoxBase y;

    public xw(Activity activity, zu5 zu5Var, bz bzVar) {
        super(activity);
        this.a = zu5Var;
        this.b = bzVar;
        setWillNotDraw(false);
    }

    public final int a() {
        yx yxVar;
        vy vyVar = this.x;
        if (vyVar != null) {
            yxVar = vyVar.i;
        } else {
            yxVar = null;
        }
        if (yxVar == null) {
            return 0;
        }
        zu5 zu5Var = this.a;
        bz bzVar = this.b;
        if (bzVar != null && bzVar.K) {
            int i = g19.i(zu5Var, 18.0f, getMeasuredWidth());
            wy wyVar = this.x.c;
            return (i - wyVar.b) - (an.M(20.0f) * wyVar.e);
        }
        zu5Var.getClass();
        return de9.x(20.0f, this.x.c.e, (an.M(18.0f) + this.x.c.b) - ((int) Math.ceil(yxVar.d.getLineWidth(0))));
    }

    @Override
    public final void g(ArrayList arrayList) {
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            View view = yn9Var.a;
            if (view instanceof ppd) {
                ((ppd) view).g(arrayList);
            }
        }
        yx yxVar = this.c;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = an.M(18.0f);
        vy vyVar = this.x;
        if (vyVar != null && vyVar.i != null) {
            i = Math.min(Integer.MAX_VALUE, (this.x.i.m() + a()) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        yx yxVar = this.c;
        if (yxVar != null) {
            i = Math.min(i, (yxVar.m() + yxVar.s) - M);
        }
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            View view = yn9Var.a;
            if ((view instanceof ay) && (boundLeft = ((ay) view).getBoundLeft()) != -1) {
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
        int M = an.M(18.0f);
        vy vyVar = this.x;
        if (vyVar != null && vyVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        yx yxVar = this.c;
        if (yxVar != null) {
            i = Math.max(i, yxVar.n() + yxVar.s + M);
        }
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            View view = yn9Var.a;
            if ((view instanceof ay) && (boundRight = ((ay) view).getBoundRight()) != -1) {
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
        yx yxVar = this.c;
        if (yxVar != null) {
            return g19.D(this.a, 18.0f, yxVar.o() + yxVar.s);
        }
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            View view = yn9Var.a;
            if ((view instanceof ay) && (lastLineBoundRight = ((ay) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return g19.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            yn9Var.a.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            yx yxVar = this.x.i;
            zu5 zu5Var = this.a;
            if (yxVar != null) {
                canvas.save();
                bz bzVar = this.b;
                if (bzVar != null && bzVar.K) {
                    int i = g19.i(zu5Var, 18.0f, measuredWidth);
                    wy wyVar = this.x.c;
                    canvas.translate((i - wyVar.b) - (an.M(20.0f) * wyVar.e), this.f + this.h);
                } else {
                    zu5Var.getClass();
                    int M = an.M(18.0f);
                    vy vyVar = this.x;
                    canvas.translate(de9.x(20.0f, this.x.c.e, (M + vyVar.c.b) - ((int) Math.ceil(vyVar.i.d.getLineWidth(0)))), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - an.M(26.0f), this.f, an.M(20.0f), an.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(zu5Var, canvas, this, 0);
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
        yx yxVar = this.c;
        if (yxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, yxVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            View view = yn9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xw.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(vy vyVar) {
        vy vyVar2 = this.x;
        bz bzVar = this.b;
        if (vyVar2 != vyVar) {
            this.x = vyVar;
            yn9 yn9Var = this.d;
            if (yn9Var != null) {
                removeView(yn9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && bzVar != null) {
                int I = bz.I(pageBlock);
                this.s = I;
                pp9 x = bzVar.x(this, I);
                this.d = (yn9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && bzVar != null) {
            bzVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
