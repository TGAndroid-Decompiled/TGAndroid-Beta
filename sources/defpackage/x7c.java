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
public abstract class x7c extends bn0 {
    public static final int p3 = 0;
    public boolean l3;
    public boolean m3;
    public float n3;
    public final z7c o3;

    public x7c(z7c z7cVar, Context context) {
        super(context, null);
        this.o3 = z7cVar;
        this.l3 = true;
        this.g1 = true;
        this.j3 = am.M(200.0f);
    }

    public final void I1(boolean z, xh3 xh3Var) {
        z7c z7cVar = this.o3;
        z7cVar.F = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (xh3Var != null) {
                z7cVar.G.g1(1, 0);
                if (z7cVar.F) {
                    b = 0;
                }
                z7cVar.E = b;
                ek3 ek3Var = z7cVar.x;
                if (ek3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    ek3Var.X = z2;
                }
            }
        } else {
            z7cVar.G.g1(0, 0);
            if (z7cVar.F) {
                b = 0;
            }
            z7cVar.E = b;
            ek3 ek3Var2 = z7cVar.x;
            if (ek3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                ek3Var2.X = z2;
            }
            if (xh3Var != null) {
                xh3Var.b0();
                xh3Var.invalidate();
            }
        }
        q7c q7cVar = z7cVar.F0;
        if (q7cVar != null) {
            q7cVar.forceLayout();
        }
    }

    @Override
    public final boolean K0(View view) {
        if ((view instanceof yk5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(this.n3);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        z7c z7cVar = this.o3;
        if (z7cVar.d1 != null) {
            canvas.save();
            canvas.translate(z7cVar.d1.getLeft(), z7cVar.d1.getY());
            z7cVar.d1.draw(canvas);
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
        if (this.o3.d1 == view) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        z7c z7cVar = this.o3;
        if (z7cVar.x != null && this.n3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            z7cVar.x.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.W1) {
            HashSet hashSet = z7c.s1;
            z7c z7cVar = this.o3;
            if (z7cVar.getParentLayout() == null || !((ActionBarLayout) z7cVar.getParentLayout()).v()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) z7cVar).actionBar;
                    aVar.getClass();
                    df9 adapter = getAdapter();
                    if (z7cVar.c != adapter.b()) {
                        this.m3 = true;
                        adapter.f();
                        this.m3 = false;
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
        if (this.l3) {
            z7c z7cVar = this.o3;
            if (z7cVar.getMessagesController().T1) {
                if (z7cVar.y > 0) {
                    this.m3 = true;
                    aVar = ((e) z7cVar).actionBar;
                    ((pa6) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.m3 = false;
                }
                this.l3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pa6 pa6Var;
        int K0;
        float f;
        if (!this.W1) {
            HashSet hashSet = z7c.s1;
            z7c z7cVar = this.o3;
            if (z7cVar.getParentLayout() == null || !((ActionBarLayout) z7cVar.getParentLayout()).v()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    f7c f7cVar = z7cVar.P;
                    if (f7cVar.E != 0 && z7cVar.Q.e && f7cVar.i(null, 4) != 0) {
                        z7cVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && z7cVar.E == 2 && z7cVar.y > 0 && (K0 = (pa6Var = (pa6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = pa6Var.m(K0);
                    if (uma.k1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (am.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - z7cVar.Z;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (z7cVar.E != 1) {
                            if (this.n3 == 0.0f) {
                                A0(0, m.getTop() - paddingTop, r63.h);
                            }
                            if (!z7cVar.a0) {
                                z7cVar.a0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                ek3 ek3Var = z7cVar.x;
                                if (ek3Var != null) {
                                    ek3Var.a(true);
                                }
                            }
                            ((xh3) m).h0();
                            z7cVar.E = (byte) 1;
                        }
                    } else {
                        A0(0, measuredHeight, r63.h);
                        z7cVar.E = (byte) 2;
                    }
                    float f2 = this.n3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new pmb(this, (byte) 10));
                        ofFloat.setDuration(Math.max(100L, gp9.x(this.n3, am.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(r63.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new ocb(this, (byte) 13));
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
        if (this.m3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setAdapter(df9 df9Var) {
        super.setAdapter(df9Var);
        this.l3 = true;
    }

    public final void setViewsOffset(float f) {
        View m;
        this.n3 = f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setTranslationY(f);
        }
        if (this.D1 != -1 && (m = getLayoutManager().m(this.D1)) != null) {
            int right = m.getRight();
            int bottom = (int) (m.getBottom() + f);
            Rect rect = this.F1;
            rect.set(m.getLeft(), (int) (m.getTop() + f), right, bottom);
            this.C1.setBounds(rect);
        }
        invalidate();
    }
}
