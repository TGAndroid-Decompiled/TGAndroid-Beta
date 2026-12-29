package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class vxe extends sn0 {
    public static final int r3 = 0;
    public boolean n3;
    public boolean o3;
    public float p3;
    public final xxe q3;

    public vxe(xxe xxeVar, Context context) {
        super(context, null);
        this.q3 = xxeVar;
        this.n3 = true;
        this.j1 = true;
        this.l3 = nm.M(200.0f);
    }

    public final void K1(boolean z, yi3 yi3Var) {
        xxe xxeVar = this.q3;
        xxeVar.I = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (yi3Var != null) {
                xxeVar.J.g1(1, 0);
                if (xxeVar.I) {
                    b = 0;
                }
                xxeVar.H = b;
                gl3 gl3Var = xxeVar.x;
                if (gl3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    gl3Var.X = z2;
                }
            }
        } else {
            xxeVar.J.g1(0, 0);
            if (xxeVar.I) {
                b = 0;
            }
            xxeVar.H = b;
            gl3 gl3Var2 = xxeVar.x;
            if (gl3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                gl3Var2.X = z2;
            }
            if (yi3Var != null) {
                yi3Var.b0();
                yi3Var.invalidate();
            }
        }
        oxe oxeVar = xxeVar.I0;
        if (oxeVar != null) {
            oxeVar.forceLayout();
        }
    }

    @Override
    public final boolean M0(View view) {
        if ((view instanceof bm5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(this.p3);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        xxe xxeVar = this.q3;
        if (xxeVar.g1 != null) {
            canvas.save();
            canvas.translate(xxeVar.g1.getLeft(), xxeVar.g1.getY());
            xxeVar.g1.draw(canvas);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
        if (this.q3.g1 == view) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        xxe xxeVar = this.q3;
        if (xxeVar.x != null && this.p3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            xxeVar.x.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.Z1) {
            HashSet hashSet = xxe.v1;
            xxe xxeVar = this.q3;
            if (xxeVar.getParentLayout() == null || !((ActionBarLayout) xxeVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) xxeVar).actionBar;
                    aVar.getClass();
                    gh9 adapter = getAdapter();
                    if (xxeVar.c != adapter.b()) {
                        this.o3 = true;
                        adapter.f();
                        this.o3 = false;
                    }
                }
                return super.onInterceptTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        if (this.n3) {
            xxe xxeVar = this.q3;
            if (xxeVar.getMessagesController().W1) {
                if (xxeVar.y > 0) {
                    this.o3 = true;
                    aVar = ((e) xxeVar).actionBar;
                    ((xb6) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.o3 = false;
                }
                this.n3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xb6 xb6Var;
        int K0;
        float f;
        if (!this.Z1) {
            HashSet hashSet = xxe.v1;
            xxe xxeVar = this.q3;
            if (xxeVar.getParentLayout() == null || !((ActionBarLayout) xxeVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    dxe dxeVar = xxeVar.S;
                    if (dxeVar.H != 0 && xxeVar.T.e && dxeVar.i(null, 4) != 0) {
                        xxeVar.T.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && xxeVar.H == 2 && xxeVar.y > 0 && (K0 = (xb6Var = (xb6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = xb6Var.m(K0);
                    if (apa.l1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (nm.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - xxeVar.c0;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (xxeVar.H != 1) {
                            if (this.p3 == 0.0f) {
                                C0(0, m.getTop() - paddingTop, i63.h);
                            }
                            if (!xxeVar.d0) {
                                xxeVar.d0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                gl3 gl3Var = xxeVar.x;
                                if (gl3Var != null) {
                                    gl3Var.a(true);
                                }
                            }
                            ((yi3) m).i0();
                            xxeVar.H = (byte) 1;
                        }
                    } else {
                        C0(0, measuredHeight, i63.h);
                        xxeVar.H = (byte) 2;
                    }
                    float f2 = this.p3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new jib(this, (byte) 15));
                        ofFloat.setDuration(Math.max(100L, mob.x(this.p3, nm.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(i63.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new eza(this, (byte) 19));
                        ofFloat.start();
                    }
                }
                return onTouchEvent;
            }
        }
        return false;
    }

    @Override
    public final void removeView(View view) {
        super.removeView(view);
        view.setTranslationY(0.0f);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void requestLayout() {
        if (this.o3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setAdapter(gh9 gh9Var) {
        super.setAdapter(gh9Var);
        this.n3 = true;
    }

    public final void setViewsOffset(float f) {
        View m;
        this.p3 = f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setTranslationY(f);
        }
        if (this.G1 != -1 && (m = getLayoutManager().m(this.G1)) != null) {
            int right = m.getRight();
            int bottom = (int) (m.getBottom() + f);
            Rect rect = this.I1;
            rect.set(m.getLeft(), (int) (m.getTop() + f), right, bottom);
            this.F1.setBounds(rect);
        }
        invalidate();
    }
}
