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
public final class zw extends ViewGroup implements e5c, dy {
    public final ev5 a;
    public final dz b;
    public ay c;
    public en9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public xy x;
    public CheckBoxBase y;

    public zw(Activity activity, ev5 ev5Var, dz dzVar) {
        super(activity);
        this.a = ev5Var;
        this.b = dzVar;
        setWillNotDraw(false);
    }

    public final int a() {
        ay ayVar;
        xy xyVar = this.x;
        if (xyVar != null) {
            ayVar = xyVar.i;
        } else {
            ayVar = null;
        }
        if (ayVar == null) {
            return 0;
        }
        ev5 ev5Var = this.a;
        dz dzVar = this.b;
        if (dzVar != null && dzVar.K) {
            int i = k09.i(ev5Var, 18.0f, getMeasuredWidth());
            yy yyVar = this.x.c;
            return (i - yyVar.b) - (cn.M(20.0f) * yyVar.e);
        }
        ev5Var.getClass();
        return hd9.x(20.0f, this.x.c.e, (cn.M(18.0f) + this.x.c.b) - ((int) Math.ceil(ayVar.d.getLineWidth(0))));
    }

    @Override
    public final void g(ArrayList arrayList) {
        en9 en9Var = this.d;
        if (en9Var != null) {
            View view = en9Var.a;
            if (view instanceof e5c) {
                ((e5c) view).g(arrayList);
            }
        }
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = cn.M(18.0f);
        xy xyVar = this.x;
        if (xyVar != null && xyVar.i != null) {
            i = Math.min(Integer.MAX_VALUE, (this.x.i.m() + a()) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        ay ayVar = this.c;
        if (ayVar != null) {
            i = Math.min(i, (ayVar.m() + ayVar.s) - M);
        }
        en9 en9Var = this.d;
        if (en9Var != null) {
            View view = en9Var.a;
            if ((view instanceof dy) && (boundLeft = ((dy) view).getBoundLeft()) != -1) {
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
        int M = cn.M(18.0f);
        xy xyVar = this.x;
        if (xyVar != null && xyVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        ay ayVar = this.c;
        if (ayVar != null) {
            i = Math.max(i, ayVar.n() + ayVar.s + M);
        }
        en9 en9Var = this.d;
        if (en9Var != null) {
            View view = en9Var.a;
            if ((view instanceof dy) && (boundRight = ((dy) view).getBoundRight()) != -1) {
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
        ay ayVar = this.c;
        if (ayVar != null) {
            return k09.D(this.a, 18.0f, ayVar.o() + ayVar.s);
        }
        en9 en9Var = this.d;
        if (en9Var != null) {
            View view = en9Var.a;
            if ((view instanceof dy) && (lastLineBoundRight = ((dy) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return k09.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        en9 en9Var = this.d;
        if (en9Var != null) {
            en9Var.a.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            ay ayVar = this.x.i;
            ev5 ev5Var = this.a;
            if (ayVar != null) {
                canvas.save();
                dz dzVar = this.b;
                if (dzVar != null && dzVar.K) {
                    int i = k09.i(ev5Var, 18.0f, measuredWidth);
                    yy yyVar = this.x.c;
                    canvas.translate((i - yyVar.b) - (cn.M(20.0f) * yyVar.e), this.f + this.h);
                } else {
                    ev5Var.getClass();
                    int M = cn.M(18.0f);
                    xy xyVar = this.x;
                    canvas.translate(hd9.x(20.0f, this.x.c.e, (M + xyVar.c.b) - ((int) Math.ceil(xyVar.i.d.getLineWidth(0)))), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - cn.M(26.0f), this.f, cn.M(20.0f), cn.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(ev5Var, canvas, this, 0);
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
        ay ayVar = this.c;
        if (ayVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, ayVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        en9 en9Var = this.d;
        if (en9Var != null) {
            View view = en9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(xy xyVar) {
        xy xyVar2 = this.x;
        dz dzVar = this.b;
        if (xyVar2 != xyVar) {
            this.x = xyVar;
            en9 en9Var = this.d;
            if (en9Var != null) {
                removeView(en9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && dzVar != null) {
                int I = dz.I(pageBlock);
                this.s = I;
                vo9 x = dzVar.x(this, I);
                this.d = (en9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && dzVar != null) {
            dzVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
