package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class vw extends View implements l6c, dy {
    public final iv5 a;
    public final dz b;
    public ay c;
    public TL_iv.pageBlockKicker d;
    public int e;
    public int f;

    public vw(Activity activity, iv5 iv5Var, dz dzVar) {
        super(activity);
        this.a = iv5Var;
        this.b = dzVar;
    }

    @Override
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
    }

    @Override
    public int getBoundLeft() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        int i = ayVar.s;
        return j19.i(this.a, 18.0f, ayVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        int i = ayVar.s;
        return j19.D(this.a, 18.0f, ayVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        int i = ayVar.s;
        return j19.D(this.a, 18.0f, ayVar.o() + i);
    }

    public int getMinWidth() {
        return j19.a(this);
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
        if (this.d != null && this.c != null) {
            canvas.save();
            canvas.translate(this.e, this.f);
            o.s(this.a, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        ay ayVar = this.c;
        if (ayVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754856, o.g(this.a, this.b, ayVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        vw vwVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        iv5 iv5Var = this.a;
        iv5Var.getClass();
        this.e = cn.M(18.0f);
        TL_iv.pageBlockKicker pageblockkicker = this.d;
        if (pageblockkicker != null) {
            if (pageblockkicker.first) {
                this.f = cn.M(16.0f);
                i3 = cn.M(8.0f);
            } else {
                this.f = cn.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.d.text;
            iv5 iv5Var2 = this.a;
            int i4 = j19.i(iv5Var2, 36.0f, size);
            int i5 = this.f;
            TL_iv.pageBlockKicker pageblockkicker2 = this.d;
            dz dzVar = this.b;
            if (dzVar != null && dzVar.K) {
                alignment = ekb.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            vwVar = this;
            ay n = o.n(iv5Var2, vwVar, null, richText, i4, i5, pageblockkicker2, alignment, 0, this.b);
            vwVar.c = n;
            if (n != null) {
                iv5Var.getClass();
                i3 += vwVar.c.d.getHeight() + cn.M(16.0f);
                ay ayVar = vwVar.c;
                ayVar.s = vwVar.e;
                ayVar.w = vwVar.f;
            }
        } else {
            vwVar = this;
            i3 = 1;
        }
        vwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockKicker pageblockkicker) {
        this.d = pageblockkicker;
        requestLayout();
    }
}
