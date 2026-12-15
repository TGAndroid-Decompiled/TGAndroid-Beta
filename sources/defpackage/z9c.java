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
public abstract class z9c extends bn0 {
    public static final int p3 = 0;
    public boolean l3;
    public boolean m3;
    public float n3;
    public final bac o3;

    public z9c(bac bacVar, Context context) {
        super(context, null);
        this.o3 = bacVar;
        this.l3 = true;
        this.g1 = true;
        this.j3 = bm.M(200.0f);
    }

    public final void I1(boolean z, ki3 ki3Var) {
        bac bacVar = this.o3;
        bacVar.F = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (ki3Var != null) {
                bacVar.G.g1(1, 0);
                if (bacVar.F) {
                    b = 0;
                }
                bacVar.E = b;
                sk3 sk3Var = bacVar.x;
                if (sk3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    sk3Var.X = z2;
                }
            }
        } else {
            bacVar.G.g1(0, 0);
            if (bacVar.F) {
                b = 0;
            }
            bacVar.E = b;
            sk3 sk3Var2 = bacVar.x;
            if (sk3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                sk3Var2.X = z2;
            }
            if (ki3Var != null) {
                ki3Var.b0();
                ki3Var.invalidate();
            }
        }
        s9c s9cVar = bacVar.F0;
        if (s9cVar != null) {
            s9cVar.forceLayout();
        }
    }

    @Override
    public final boolean L0(View view) {
        if ((view instanceof wl5) && !view.isClickable()) {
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
        bac bacVar = this.o3;
        if (bacVar.d1 != null) {
            canvas.save();
            canvas.translate(bacVar.d1.getLeft(), bacVar.d1.getY());
            bacVar.d1.draw(canvas);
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
        bac bacVar = this.o3;
        if (bacVar.x != null && this.n3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            bacVar.x.c(canvas, true);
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
            HashSet hashSet = bac.s1;
            bac bacVar = this.o3;
            if (bacVar.getParentLayout() == null || !((ActionBarLayout) bacVar.getParentLayout()).v()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) bacVar).actionBar;
                    aVar.getClass();
                    jg9 adapter = getAdapter();
                    if (bacVar.c != adapter.b()) {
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
            bac bacVar = this.o3;
            if (bacVar.getMessagesController().T1) {
                if (bacVar.y > 0) {
                    this.m3 = true;
                    aVar = ((e) bacVar).actionBar;
                    ((ob6) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.m3 = false;
                }
                this.l3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ob6 ob6Var;
        int K0;
        float f;
        if (!this.W1) {
            HashSet hashSet = bac.s1;
            bac bacVar = this.o3;
            if (bacVar.getParentLayout() == null || !((ActionBarLayout) bacVar.getParentLayout()).v()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    h9c h9cVar = bacVar.P;
                    if (h9cVar.E != 0 && bacVar.Q.e && h9cVar.i(null, 4) != 0) {
                        bacVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && bacVar.E == 2 && bacVar.y > 0 && (K0 = (ob6Var = (ob6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = ob6Var.m(K0);
                    if (hoa.l1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (bm.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - bacVar.Z;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (bacVar.E != 1) {
                            if (this.n3 == 0.0f) {
                                B0(0, m.getTop() - paddingTop, f73.h);
                            }
                            if (!bacVar.a0) {
                                bacVar.a0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                sk3 sk3Var = bacVar.x;
                                if (sk3Var != null) {
                                    sk3Var.a(true);
                                }
                            }
                            ((ki3) m).h0();
                            bacVar.E = (byte) 1;
                        }
                    } else {
                        B0(0, measuredHeight, f73.h);
                        bacVar.E = (byte) 2;
                    }
                    float f2 = this.n3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new wjb(this, (byte) 12));
                        ofFloat.setDuration(Math.max(100L, qs9.w(this.n3, bm.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(f73.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new icb(this, (byte) 15));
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
    public final void setAdapter(jg9 jg9Var) {
        super.setAdapter(jg9Var);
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
