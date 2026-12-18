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
public final class ylb extends FrameLayout {
    public final byte a;
    public final Object b;

    public ylb(Activity activity) {
        super(activity);
        this.a = (byte) 6;
        this.b = new v61(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                iqb iqbVar = (iqb) obj;
                if (iqbVar.H > 0.0f && iqbVar.s != null) {
                    iqbVar.w.reset();
                    float width = getWidth() / iqbVar.n.getWidth();
                    iqbVar.w.postScale(width, width);
                    iqbVar.r.setLocalMatrix(iqbVar.w);
                    iqbVar.s.setAlpha((int) (iqbVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), iqbVar.s);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas2);
                return;
            case 2:
            default:
                super.dispatchDraw(canvas);
                return;
            case 3:
                gxb gxbVar = (gxb) obj;
                gxbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = gxbVar.j0.c;
                float f4 = gxbVar.i0.c;
                float f5 = f3 / 2.0f;
                float translationX = gxbVar.e.getTranslationX() + (f4 - f5) + gxbVar.e.getPaddingLeft();
                float paddingTop = gxbVar.e.getPaddingTop() + gxbVar.e.getTop();
                float min = Math.min(gxbVar.e.getTranslationX() + f4 + f5 + gxbVar.e.getPaddingLeft(), gxbVar.getWidth() - gxbVar.d.getPaddingRight());
                float bottom = gxbVar.e.getBottom();
                hn hnVar = gxbVar.a0;
                if (gxbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = hnVar.e(false, f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    j6c.z4.setBounds(i, (int) paddingTop, cm.M(32.0f) + i, (int) bottom);
                    j6c.z4.setAlpha((int) (e * 255.0f));
                    j6c.z4.draw(canvas);
                }
                hn hnVar2 = gxbVar.b0;
                if (gxbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float e2 = hnVar2.e(false, f2);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    j6c.y4.setBounds(i2 - cm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    j6c.y4.setAlpha((int) (e2 * 255.0f));
                    j6c.y4.draw(canvas);
                }
                canvas.restore();
                if (gxbVar.V.c < 1.0f) {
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
            case 1:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((iqb) this.b).onBackPressed();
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
            case 6:
                float a = ((v61) this.b).a(0.03f);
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
        aw5 aw5Var;
        aw5 aw5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 4:
                boolean drawChild = super.drawChild(canvas, view, j);
                f9c f9cVar = (f9c) obj;
                aVar = ((e) f9cVar).actionBar;
                if (view == aVar) {
                    aw5Var = ((e) f9cVar).parentLayout;
                    if (aw5Var != null) {
                        aw5Var2 = ((e) f9cVar).parentLayout;
                        aVar2 = ((e) f9cVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) f9cVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) aw5Var2).n(canvas, 255, i);
                    }
                }
                return drawChild;
            case 5:
                lic licVar = (lic) obj;
                if (view == licVar.e1 && licVar.isInPreviewMode()) {
                    aw5 parentLayout = licVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.n(canvas, (int) (licVar.a0 * 255.0f), (int) (licVar.e1.getY() + licVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 9:
                if (((bcd) obj).a && view.getTag() != bcd.r0) {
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
            case 8:
                ltc ltcVar = (ltc) this.b;
                Drawable drawable = ltcVar.k1;
                drawable.setBounds(0, (int) ((ltcVar.p1 - ltcVar.u0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
            case 8:
                ltc ltcVar = (ltc) obj;
                if (motionEvent.getAction() == 0 && ltcVar.p1 != 0 && motionEvent.getY() < ltcVar.p1) {
                    ltcVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 9:
                if (((bcd) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
            case 3:
                gxb gxbVar = (gxb) obj;
                int i3 = gxbVar.n;
                if (gxbVar.h == 0) {
                    M = cm.M(8.0f);
                } else {
                    M = cm.M(6.66f);
                }
                int i4 = gxbVar.n;
                if (gxbVar.h == 0) {
                    M2 = cm.M(6.66f);
                } else {
                    M2 = cm.M(8.0f);
                }
                setPadding(i3, M, i4, M2);
                super.onMeasure(i, i2);
                return;
            case 4:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                f9c f9cVar = (f9c) obj;
                aVar = ((e) f9cVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) f9cVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) f9cVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) f9cVar.s0.getLayoutParams()).topMargin = measuredHeight;
                f9cVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(f9cVar.u0, i, 0, i2, 0);
                return;
            case 5:
            case 6:
            default:
                super.onMeasure(i, i2);
                return;
            case 7:
                mqc mqcVar = (mqc) obj;
                ((ViewGroup.MarginLayoutParams) mqcVar.b.getLayoutParams()).bottomMargin = cm.M(16.0f) + mqc.h0(mqcVar).d;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 8:
                if (!((ltc) this.b).L && super.onTouchEvent(motionEvent)) {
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
            case 10:
                super.onWindowFocusChanged(z);
                if (z) {
                    ((nfd) this.b).r0(true);
                    return;
                }
                return;
            default:
                super.onWindowFocusChanged(z);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!((lmb) this.b).Z1) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    @Override
    public final void setPressed(boolean z) {
        switch (this.a) {
            case 6:
                super.setPressed(z);
                ((v61) this.b).c(z);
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
            case 2:
                qtb qtbVar = (qtb) obj;
                if (getTranslationY() != f && qtbVar.g1 != null) {
                    super.setTranslationY(f);
                    qtbVar.g1.y();
                    return;
                }
                return;
            case 8:
                super.setTranslationY(f);
                ((ltc) obj).y0();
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
            case 3:
                gxb gxbVar = (gxb) this.b;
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
                    if (gxbVar.e != null) {
                        for (int i2 = 0; i2 < gxbVar.e.getChildCount(); i2++) {
                            dxb dxbVar = gxbVar.e;
                            if (z2) {
                                fxb fxbVar = (fxb) dxbVar.getChildAt(i2);
                                Drawable drawable = fxbVar.b;
                                if (drawable instanceof rm) {
                                    ((rm) drawable).b(fxbVar);
                                }
                                fxbVar.c = true;
                            } else {
                                fxb fxbVar2 = (fxb) dxbVar.getChildAt(i2);
                                Drawable drawable2 = fxbVar2.b;
                                if (drawable2 instanceof rm) {
                                    ((rm) drawable2).o(fxbVar2);
                                }
                                fxbVar2.c = false;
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

    public ylb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
