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
public final class zfb extends FrameLayout {
    public final byte a;
    public final Object b;

    public zfb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new z51(this);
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
                dgb dgbVar = (dgb) obj;
                if (dgbVar.E > 0.0f && dgbVar.s != null) {
                    dgbVar.w.reset();
                    float width = getWidth() / dgbVar.n.getWidth();
                    dgbVar.w.postScale(width, width);
                    dgbVar.r.setLocalMatrix(dgbVar.w);
                    dgbVar.s.setAlpha((int) (dgbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), dgbVar.s);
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
                rmb rmbVar = (rmb) obj;
                rmbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = rmbVar.g0.c;
                float f4 = rmbVar.f0.c;
                float f5 = f3 / 2.0f;
                float translationX = rmbVar.e.getTranslationX() + (f4 - f5) + rmbVar.e.getPaddingLeft();
                float paddingTop = rmbVar.e.getPaddingTop() + rmbVar.e.getTop();
                float min = Math.min(rmbVar.e.getTranslationX() + f4 + f5 + rmbVar.e.getPaddingLeft(), rmbVar.getWidth() - rmbVar.d.getPaddingRight());
                float bottom = rmbVar.e.getBottom();
                zm zmVar = rmbVar.U;
                if (rmbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = zmVar.e(false, f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    svb.F4.setBounds(i, (int) paddingTop, ul.M(32.0f) + i, (int) bottom);
                    svb.F4.setAlpha((int) (e * 255.0f));
                    svb.F4.draw(canvas);
                }
                zm zmVar2 = rmbVar.V;
                if (rmbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float e2 = zmVar2.e(false, f2);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    svb.E4.setBounds(i2 - ul.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    svb.E4.setAlpha((int) (e2 * 255.0f));
                    svb.E4.draw(canvas);
                }
                canvas.restore();
                if (rmbVar.S.c < 1.0f) {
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
                    ((dgb) this.b).onBackPressed();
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
                float a = ((z51) this.b).a(0.03f);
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
        fp5 fp5Var;
        fp5 fp5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                jyb jybVar = (jyb) obj;
                aVar = ((e) jybVar).actionBar;
                if (view == aVar) {
                    fp5Var = ((e) jybVar).parentLayout;
                    if (fp5Var != null) {
                        fp5Var2 = ((e) jybVar).parentLayout;
                        aVar2 = ((e) jybVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) jybVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) fp5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                l7c l7cVar = (l7c) obj;
                if (view == l7cVar.b1 && l7cVar.isInPreviewMode()) {
                    fp5 parentLayout = l7cVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.n(canvas, (int) (l7cVar.X * 255.0f), (int) (l7cVar.b1.getY() + l7cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (((dzc) obj).a && view.getTag() != dzc.o0) {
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
                fic ficVar = (fic) this.b;
                Drawable drawable = ficVar.h1;
                drawable.setBounds(0, (int) ((ficVar.m1 - ficVar.r0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
                fic ficVar = (fic) obj;
                if (motionEvent.getAction() == 0 && ficVar.m1 != 0 && motionEvent.getY() < ficVar.m1) {
                    ficVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                if (((dzc) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
                rmb rmbVar = (rmb) obj;
                int i3 = rmbVar.n;
                if (rmbVar.h == 0) {
                    M = ul.M(8.0f);
                } else {
                    M = ul.M(6.66f);
                }
                int i4 = rmbVar.n;
                if (rmbVar.h == 0) {
                    M2 = ul.M(6.66f);
                } else {
                    M2 = ul.M(8.0f);
                }
                setPadding(i3, M, i4, M2);
                super.onMeasure(i, i2);
                return;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                jyb jybVar = (jyb) obj;
                aVar = ((e) jybVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) jybVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) jybVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) jybVar.p0.getLayoutParams()).topMargin = measuredHeight;
                jybVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(jybVar.r0, i, 0, i2, 0);
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((lfc) obj).M.getLayoutParams()).topMargin = ul.M(16.0f) + ul.m;
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                if (!((fic) this.b).I && super.onTouchEvent(motionEvent)) {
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
                    ((m2d) this.b).k0(true);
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
                ((z51) this.b).c(z);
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
                kjb kjbVar = (kjb) obj;
                if (getTranslationY() != f && kjbVar.d1 != null) {
                    super.setTranslationY(f);
                    kjbVar.d1.y();
                    return;
                }
                return;
            case 7:
                super.setTranslationY(f);
                ((fic) obj).z0();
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
                rmb rmbVar = (rmb) this.b;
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
                    if (rmbVar.e != null) {
                        for (int i2 = 0; i2 < rmbVar.e.getChildCount(); i2++) {
                            omb ombVar = rmbVar.e;
                            if (z2) {
                                qmb qmbVar = (qmb) ombVar.getChildAt(i2);
                                Drawable drawable = qmbVar.b;
                                if (drawable instanceof jm) {
                                    ((jm) drawable).b(qmbVar);
                                }
                                qmbVar.c = true;
                            } else {
                                qmb qmbVar2 = (qmb) ombVar.getChildAt(i2);
                                Drawable drawable2 = qmbVar2.b;
                                if (drawable2 instanceof jm) {
                                    ((jm) drawable2).o(qmbVar2);
                                }
                                qmbVar2.c = false;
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

    public zfb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
