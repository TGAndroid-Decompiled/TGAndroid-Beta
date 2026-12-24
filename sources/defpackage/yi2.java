package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.Components.CheckBoxBase;
public class yi2 extends View {
    public final CheckBoxBase a;
    public Drawable b;
    public int c;

    public yi2(int i, k0c k0cVar, Context context) {
        super(context);
        this.a = new CheckBoxBase(i, k0cVar, this);
    }

    public final void a(boolean z, boolean z2) {
        this.a.f(-1, z, z2);
    }

    public final void b(int i, int i2, int i3) {
        this.a.h(i, i2, i3);
    }

    public CheckBoxBase getCheckBoxBase() {
        return this.a;
    }

    public boolean getDrawUnchecked() {
        return this.a.z;
    }

    public float getProgress() {
        return this.a.getProgress();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.l = true;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.l = false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b != null) {
            int measuredWidth = getMeasuredWidth() >> 1;
            int measuredHeight = getMeasuredHeight() >> 1;
            Drawable drawable = this.b;
            drawable.setBounds(xr1.A(2, measuredWidth, drawable), xr1.z(2, measuredHeight, this.b), xr1.x(2, measuredWidth, this.b), xr1.m(2, measuredHeight, this.b));
            this.b.draw(canvas);
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.M(1.2f));
            paint.setColor(p0c.v0(null, p0c.O6, false));
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth - bm.M(1.5f), paint);
            return;
        }
        this.a.a(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.a.q);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.e(0, 0, i3 - i, i4 - i2);
    }

    public void setCirclePaintProvider(kz4 kz4Var) {
        CheckBoxBase checkBoxBase = this.a;
        if (checkBoxBase.I == kz4Var) {
            return;
        }
        checkBoxBase.I = kz4Var;
        checkBoxBase.b();
    }

    public void setDrawBackgroundAsArc(int i) {
        this.a.d(i);
    }

    public void setDrawUnchecked(boolean z) {
        this.a.k(z);
    }

    public void setDuration(long j) {
        this.a.J = j;
    }

    @Override
    public void setEnabled(boolean z) {
        CheckBoxBase checkBoxBase = this.a;
        if (checkBoxBase.k != z) {
            checkBoxBase.k = z;
            checkBoxBase.b();
        }
        super.setEnabled(z);
    }

    public void setForbidden(boolean z) {
        CheckBoxBase checkBoxBase = this.a;
        if (checkBoxBase.n == z) {
            return;
        }
        checkBoxBase.n = z;
        checkBoxBase.b();
    }

    public void setIcon(int i) {
        if (i != this.c) {
            this.c = i;
            if (i == 0) {
                this.b = null;
                return;
            }
            Drawable mutate = getContext().getDrawable(i).mutate();
            this.b = mutate;
            r1c.x(this, mutate, p0c.O6, null, PorterDuff.Mode.MULTIPLY);
        }
    }

    public void setNum(int i) {
        String str;
        CheckBoxBase checkBoxBase = this.a;
        if (i >= 0) {
            checkBoxBase.getClass();
            str = String.valueOf(i + 1);
        } else if (checkBoxBase.p != null) {
            str = checkBoxBase.E;
        } else {
            str = null;
        }
        String str2 = checkBoxBase.E;
        if (str2 == null) {
            if (str == null) {
                return;
            }
        } else if (str2.equals(str)) {
            return;
        }
        checkBoxBase.E = str;
        checkBoxBase.b();
    }

    public void setProgressDelegate(aj2 aj2Var) {
        this.a.F = aj2Var;
    }
}
