package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ThemeEditorView;
public final class v extends FrameLayout {
    public boolean a;
    public final RectF b;
    public Boolean c;
    public final ThemeEditorView.EditorAlert d;

    public v(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context);
        this.d = editorAlert;
        this.a = false;
        this.b = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        boolean z;
        boolean z2;
        ThemeEditorView.EditorAlert editorAlert = this.d;
        Drawable drawable = editorAlert.w1;
        int M = cm.M(6.0f) + (editorAlert.x1 - editorAlert.u0);
        int M2 = (editorAlert.x1 - editorAlert.u0) - cm.M(13.0f);
        int M3 = cm.M(30.0f) + getMeasuredHeight();
        int i2 = editorAlert.u0;
        int i3 = M3 + i2;
        boolean z3 = true;
        if (!editorAlert.Y) {
            int i4 = cm.m;
            M2 += i4;
            M += i4;
            i3 -= i4;
            int i5 = i4 << 1;
            if (M2 + i2 < i5) {
                int min = Math.min(i4, (i5 - M2) - i2);
                M2 -= min;
                i3 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / cm.m);
            } else {
                f = 1.0f;
            }
            int i6 = editorAlert.u0;
            int i7 = M2 + i6;
            int i8 = cm.m;
            if (i7 < i8) {
                i = Math.min(i8, (i8 - M2) - i6);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        int i9 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i9 != 0) {
            j6c.q0.setColor(-1);
            rectF.set(editorAlert.v0, editorAlert.u0 + M2, getMeasuredWidth() - editorAlert.v0, cm.M(24.0f) + editorAlert.u0 + M2);
            canvas.drawRoundRect(rectF, cm.M(12.0f) * f, cm.M(12.0f) * f, j6c.q0);
        }
        int M4 = cm.M(36.0f);
        rectF.set((getMeasuredWidth() - M4) / 2, M, (getMeasuredWidth() + M4) / 2, cm.M(4.0f) + M);
        j6c.q0.setColor(-1973016);
        j6c.q0.setAlpha((int) (editorAlert.l1.getAlpha() * 255.0f));
        canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), j6c.q0);
        if (i > 0) {
            j6c.q0.setColor(j6c.v0(null, j6c.b5, false));
            canvas.drawRect(editorAlert.v0, cm.m - i, getMeasuredWidth() - editorAlert.v0, cm.m, j6c.q0);
        }
        if (i > cm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        int i10 = j6c.b5;
        int i11 = ThemeEditorView.EditorAlert.F1;
        if (cm.B(j6c.u0(i10, editorAlert.K0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (cm.B(j6c.s(j6c.u0(j6c.m8, editorAlert.K0), 855638016)) <= 0.721f) {
            z3 = false;
        }
        this.c = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        cm.q3(editorAlert.getWindow(), z2);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ThemeEditorView.EditorAlert editorAlert = this.d;
            if (editorAlert.x1 != 0 && motionEvent.getY() < editorAlert.x1) {
                editorAlert.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = ThemeEditorView.EditorAlert.F1;
        this.d.B0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ThemeEditorView.EditorAlert editorAlert = this.d;
        w wVar = editorAlert.l1;
        int i3 = ThemeEditorView.EditorAlert.F1;
        if (!editorAlert.Y) {
            this.a = true;
            int i4 = editorAlert.v0;
            setPadding(i4, cm.m, i4, 0);
            this.a = false;
        }
        int M = (cm.M(8.0f) + (size2 - cm.m)) - Math.min(size, size2 - cm.m);
        if (wVar.getPaddingTop() != M) {
            this.a = true;
            wVar.getPaddingTop();
            wVar.setPadding(0, M, 0, cm.M(48.0f));
            if (editorAlert.k1.getVisibility() == 0) {
                editorAlert.setScrollOffsetY(wVar.getPaddingTop());
                editorAlert.z1 = 0;
            }
            this.a = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d.L && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.a) {
            return;
        }
        super.requestLayout();
    }
}
