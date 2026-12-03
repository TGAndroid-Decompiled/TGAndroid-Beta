package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ThemeEditorView;
public final class u extends FrameLayout {
    public boolean a;
    public final RectF b;
    public Boolean c;
    public final ThemeEditorView.EditorAlert d;

    public u(ThemeEditorView.EditorAlert editorAlert, Context context) {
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
        Drawable drawable = editorAlert.t1;
        int M = ol.M(6.0f) + (editorAlert.u1 - editorAlert.r0);
        int M2 = (editorAlert.u1 - editorAlert.r0) - ol.M(13.0f);
        int M3 = ol.M(30.0f) + getMeasuredHeight();
        int i2 = editorAlert.r0;
        int i3 = M3 + i2;
        boolean z3 = true;
        if (!editorAlert.V) {
            int i4 = ol.m;
            M2 += i4;
            M += i4;
            i3 -= i4;
            int i5 = i4 << 1;
            if (M2 + i2 < i5) {
                int min = Math.min(i4, (i5 - M2) - i2);
                M2 -= min;
                i3 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / ol.m);
            } else {
                f = 1.0f;
            }
            int i6 = editorAlert.r0;
            int i7 = M2 + i6;
            int i8 = ol.m;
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
            wtb.s0.setColor(-1);
            rectF.set(editorAlert.s0, editorAlert.r0 + M2, getMeasuredWidth() - editorAlert.s0, ol.M(24.0f) + editorAlert.r0 + M2);
            canvas.drawRoundRect(rectF, ol.M(12.0f) * f, ol.M(12.0f) * f, wtb.s0);
        }
        int M4 = ol.M(36.0f);
        rectF.set((getMeasuredWidth() - M4) / 2, M, (getMeasuredWidth() + M4) / 2, ol.M(4.0f) + M);
        wtb.s0.setColor(-1973016);
        wtb.s0.setAlpha((int) (editorAlert.i1.getAlpha() * 255.0f));
        canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), wtb.s0);
        if (i > 0) {
            wtb.s0.setColor(wtb.w0(null, wtb.h5, false));
            canvas.drawRect(editorAlert.s0, ol.m - i, getMeasuredWidth() - editorAlert.s0, ol.m, wtb.s0);
        }
        if (i > ol.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        int i10 = wtb.h5;
        int i11 = ThemeEditorView.EditorAlert.C1;
        if (ol.B(wtb.v0(i10, editorAlert.H0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ol.B(wtb.v(wtb.v0(wtb.s8, editorAlert.H0), 855638016)) <= 0.721f) {
            z3 = false;
        }
        this.c = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        ol.o3(editorAlert.getWindow(), z2);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ThemeEditorView.EditorAlert editorAlert = this.d;
            if (editorAlert.u1 != 0 && motionEvent.getY() < editorAlert.u1) {
                editorAlert.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = ThemeEditorView.EditorAlert.C1;
        this.d.B0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ThemeEditorView.EditorAlert editorAlert = this.d;
        v vVar = editorAlert.i1;
        int i3 = ThemeEditorView.EditorAlert.C1;
        if (!editorAlert.V) {
            this.a = true;
            int i4 = editorAlert.s0;
            setPadding(i4, ol.m, i4, 0);
            this.a = false;
        }
        int M = (ol.M(8.0f) + (size2 - ol.m)) - Math.min(size, size2 - ol.m);
        if (vVar.getPaddingTop() != M) {
            this.a = true;
            vVar.getPaddingTop();
            vVar.setPadding(0, M, 0, ol.M(48.0f));
            if (editorAlert.h1.getVisibility() == 0) {
                editorAlert.setScrollOffsetY(vVar.getPaddingTop());
                editorAlert.w1 = 0;
            }
            this.a = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d.I && super.onTouchEvent(motionEvent)) {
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
