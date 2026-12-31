package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.ui.Components.AnimatedArrowDrawable;
import org.telegram.ui.l;
public final class wv extends View implements Drawable.Callback, zse {
    public final gm5 a;
    public final iy b;
    public gx c;
    public int d;
    public int e;
    public final AnimatedArrowDrawable f;
    public mkc h;

    public wv(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.a = gm5Var;
        this.b = iyVar;
        this.f = new AnimatedArrowDrawable(ave.v0(null, ave.s6, false), true);
    }

    @Override
    public final void f(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.h == null) {
            return;
        }
        canvas.save();
        gm5 gm5Var = this.a;
        gm5Var.getClass();
        canvas.translate(pm.M(18.0f), ((getMeasuredHeight() - pm.M(13.0f)) - 1) / 2);
        this.f.draw(canvas);
        canvas.restore();
        if (this.c != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            l.s(gm5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        float measuredHeight = getMeasuredHeight() - 1;
        canvas.drawLine(0.0f, measuredHeight, getMeasuredWidth(), measuredHeight, l.w1);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        CharSequence g;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        gx gxVar = this.c;
        if (gxVar != null && (g = l.g(this.a, this.b, gxVar)) != null) {
            spannableStringBuilder.append(g).append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) rf6.M0(2131754864, null)).append((CharSequence) ", ");
        mkc mkcVar = this.h;
        if (mkcVar != null && mkcVar.open) {
            i = 2131754861;
        } else {
            i = 2131754865;
        }
        spannableStringBuilder.append((CharSequence) rf6.M0(i, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        wv wvVar;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        int M = pm.M(39.0f);
        this.d = pm.M(50.0f);
        this.e = pm.M(11.0f) + 1;
        mkc mkcVar = this.h;
        if (mkcVar != null) {
            urc urcVar = mkcVar.title;
            gm5 gm5Var = this.a;
            int i3 = qp8.i(gm5Var, 54.0f, size);
            mkc mkcVar2 = this.h;
            iy iyVar = this.b;
            if (iyVar != null && iyVar.K) {
                alignment = o3b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            wvVar = this;
            gx n = l.n(gm5Var, wvVar, null, urcVar, i3, 0, mkcVar2, alignment, 0, this.b);
            wvVar.c = n;
            if (n != null) {
                M = Math.max(M, wvVar.c.d.getHeight() + pm.M(21.0f));
                int M2 = ((pm.M(21.0f) + wvVar.c.d.getHeight()) - wvVar.c.d.getHeight()) / 2;
                wvVar.e = M2;
                gx gxVar = wvVar.c;
                gxVar.s = wvVar.d;
                gxVar.w = M2;
            }
        } else {
            wvVar = this;
        }
        wvVar.setMeasuredDimension(size, M + 1);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(mkc mkcVar) {
        float f;
        this.h = mkcVar;
        if (mkcVar.open) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        AnimatedArrowDrawable animatedArrowDrawable = this.f;
        animatedArrowDrawable.setAnimationProgress(f);
        animatedArrowDrawable.setCallback(this);
        requestLayout();
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
