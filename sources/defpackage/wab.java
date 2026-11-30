package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class wab extends FrameLayout {
    public final byte a;
    public final Object b;

    public wab(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new w41(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                abb abbVar = (abb) obj;
                if (abbVar.E > 0.0f && abbVar.s != null) {
                    abbVar.w.reset();
                    float width = getWidth() / abbVar.n.getWidth();
                    abbVar.w.postScale(width, width);
                    abbVar.r.setLocalMatrix(abbVar.w);
                    abbVar.s.setAlpha((int) (abbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), abbVar.s);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas2);
                return;
            case 1:
            default:
                super.dispatchDraw(canvas);
                return;
            case 2:
                qhb qhbVar = (qhb) obj;
                qhbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = qhbVar.g0.c;
                float f4 = qhbVar.f0.c;
                float f5 = f3 / 2.0f;
                float translationX = qhbVar.e.getTranslationX() + (f4 - f5) + qhbVar.e.getPaddingLeft();
                float paddingTop = qhbVar.e.getPaddingTop() + qhbVar.e.getTop();
                float min = Math.min(qhbVar.e.getTranslationX() + f4 + f5 + qhbVar.e.getPaddingLeft(), qhbVar.getWidth() - qhbVar.d.getPaddingRight());
                float bottom = qhbVar.e.getBottom();
                lm lmVar = qhbVar.U;
                if (qhbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = lmVar.e(false, f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    pqb.F4.setBounds(i, (int) paddingTop, gl.M(32.0f) + i, (int) bottom);
                    pqb.F4.setAlpha((int) (e * 255.0f));
                    pqb.F4.draw(canvas);
                }
                lm lmVar2 = qhbVar.V;
                if (qhbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float e2 = lmVar2.e(false, f2);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    pqb.E4.setBounds(i2 - gl.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    pqb.E4.setAlpha((int) (e2 * 255.0f));
                    pqb.E4.draw(canvas);
                }
                canvas.restore();
                if (qhbVar.S.c < 1.0f) {
                    canvas.restore();
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((abb) this.b).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                float a = ((w41) this.b).a(0.03f);
                canvas.save();
                canvas.scale(a, a, getWidth() / 2.0f, getHeight() / 2.0f);
                super.draw(canvas);
                canvas.restore();
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        vl5 vl5Var;
        vl5 vl5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                ftb ftbVar = (ftb) obj;
                aVar = ((e) ftbVar).actionBar;
                if (view == aVar) {
                    vl5Var = ((e) ftbVar).parentLayout;
                    if (vl5Var != null) {
                        vl5Var2 = ((e) ftbVar).parentLayout;
                        aVar2 = ((e) ftbVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) ftbVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) vl5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                k2c k2cVar = (k2c) obj;
                if (view == k2cVar.b1 && k2cVar.isInPreviewMode()) {
                    vl5 parentLayout = k2cVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.n(canvas, (int) (k2cVar.X * 255.0f), (int) (k2cVar.b1.getY() + k2cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (((utc) obj).a && view.getTag() != utc.o0) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 7:
                adc adcVar = (adc) this.b;
                Drawable drawable = adcVar.l1;
                drawable.setBounds(0, (int) ((adcVar.q1 - adcVar.t0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                adc adcVar = (adc) obj;
                if (motionEvent.getAction() == 0 && adcVar.q1 != 0 && motionEvent.getY() < adcVar.q1) {
                    adcVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                if (((utc) obj).a || super.onInterceptTouchEvent(motionEvent)) {
                    return true;
                }
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        a aVar;
        a aVar2;
        a aVar3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                qhb qhbVar = (qhb) obj;
                int i3 = qhbVar.n;
                if (qhbVar.h == 0) {
                    M = gl.M(8.0f);
                } else {
                    M = gl.M(6.66f);
                }
                int i4 = qhbVar.n;
                if (qhbVar.h == 0) {
                    M2 = gl.M(6.66f);
                } else {
                    M2 = gl.M(8.0f);
                }
                setPadding(i3, M, i4, M2);
                super.onMeasure(i, i2);
                return;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                ftb ftbVar = (ftb) obj;
                aVar = ((e) ftbVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) ftbVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) ftbVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) ftbVar.p0.getLayoutParams()).topMargin = measuredHeight;
                ftbVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(ftbVar.r0, i, 0, i2, 0);
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((gac) obj).M.getLayoutParams()).topMargin = gl.M(16.0f) + gl.m;
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                if (!((adc) this.b).J && super.onTouchEvent(motionEvent)) {
                    return true;
                }
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        switch (this.a) {
            case 9:
                super.onWindowFocusChanged(z);
                if (z) {
                    ((hxc) this.b).i0(true);
                    return;
                }
                return;
            default:
                super.onWindowFocusChanged(z);
                return;
        }
    }

    @Override
    public final void setPressed(boolean z) {
        switch (this.a) {
            case 5:
                super.setPressed(z);
                ((w41) this.b).c(z);
                return;
            default:
                super.setPressed(z);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                jeb jebVar = (jeb) obj;
                if (getTranslationY() != f && jebVar.d1 != null) {
                    super.setTranslationY(f);
                    jebVar.d1.y();
                    return;
                }
                return;
            case 7:
                super.setTranslationY(f);
                ((adc) obj).F0();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 2:
                qhb qhbVar = (qhb) this.b;
                if (getVisibility() == i) {
                    z = true;
                } else {
                    z = false;
                }
                super.setVisibility(i);
                if (!z) {
                    if (i == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (qhbVar.e != null) {
                        for (int i2 = 0; i2 < qhbVar.e.getChildCount(); i2++) {
                            nhb nhbVar = qhbVar.e;
                            if (z2) {
                                phb phbVar = (phb) nhbVar.getChildAt(i2);
                                Drawable drawable = phbVar.b;
                                if (drawable instanceof vl) {
                                    ((vl) drawable).b(phbVar);
                                }
                                phbVar.c = true;
                            } else {
                                phb phbVar2 = (phb) nhbVar.getChildAt(i2);
                                Drawable drawable2 = phbVar2.b;
                                if (drawable2 instanceof vl) {
                                    ((vl) drawable2).o(phbVar2);
                                }
                                phbVar2.c = false;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public wab(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
