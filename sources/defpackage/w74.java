package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
public final class w74 extends oo9 {
    public boolean i3;
    public SparseArray j3;
    public final OvershootInterpolator k3;
    private Path l3;
    public final j94 m3;

    public w74(j94 j94Var, Context context) {
        super(context, null);
        this.m3 = j94Var;
        this.k3 = new OvershootInterpolator(3.0f);
        d93 d93Var = d93.f;
    }

    public final long I1() {
        j94 j94Var = this.m3;
        return Math.max(400L, Math.min(45, j94Var.w2 - j94Var.v2) * 35) + Math.max(600L, Math.min(55, j94Var.w2 - j94Var.v2) * 40) + 150;
    }

    public final void J1(View view) {
        if (this.j3 != null) {
            int i = 0;
            while (i < this.j3.size()) {
                v74 v74Var = (v74) this.j3.valueAt(i);
                if (v74Var.d == view) {
                    this.j3.removeAt(i);
                    i--;
                    if (v74Var.d.getBackground() instanceof RippleDrawable) {
                        v74Var.d.getBackground().setState(new int[0]);
                    }
                    v74Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    @Override
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        Canvas canvas2;
        super.Q0(canvas, rectF, j);
        canvas.save();
        canvas.clipRect(rectF);
        j94 j94Var = this.m3;
        if (j94Var.x2 > 0 && SystemClock.elapsedRealtime() - j94Var.x2 < I1() && j94Var.u2 != null && j94Var.v2 >= 0) {
            int i = 0;
            while (i < getChildCount()) {
                View childAt = getChildAt(i);
                if (RecyclerView.U(childAt) == j94Var.v2 - 1) {
                    float interpolation = d93.g.getInterpolation(x0h.a(((float) (SystemClock.elapsedRealtime() - j94Var.x2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        float f = 1.0f - interpolation;
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        j94Var.u2.draw(canvas2);
                        canvas2.restore();
                        i++;
                        canvas = canvas2;
                    }
                }
                canvas2 = canvas;
                i++;
                canvas = canvas2;
            }
        }
        canvas.restore();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        View childAt;
        super.dispatchDraw(canvas);
        j94 j94Var = this.m3;
        j94Var.p2.g();
        if (j94Var.x2 > 0 && SystemClock.elapsedRealtime() - j94Var.x2 < I1()) {
            z = true;
        } else {
            z = false;
        }
        if (z && j94Var.u2 != null && j94Var.v2 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (RecyclerView.U(getChildAt(i)) == j94Var.v2 - 1) {
                    float interpolation = d93.g.getInterpolation(x0h.a(((float) (SystemClock.elapsedRealtime() - j94Var.x2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        j94Var.u2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        if (z) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt2 = getChildAt(i2);
                if (childAt2 instanceof s84) {
                    childAt2.invalidate();
                }
            }
            invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        if (motionEvent.getActionMasked() != 5 && motionEvent.getActionMasked() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (motionEvent.getActionMasked() != 6 && motionEvent.getActionMasked() != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (motionEvent.getActionMasked() == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z || z2 || z3) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (this.j3 == null) {
                this.j3 = new SparseArray();
            }
            float x = motionEvent.getX(actionIndex);
            float y = motionEvent.getY(actionIndex);
            View H = H(x, y);
            if (z) {
                if (H != null) {
                    ?? obj = new Object();
                    obj.a = x;
                    obj.b = y;
                    obj.c = SystemClock.elapsedRealtime();
                    obj.d = H;
                    if (H.getBackground() instanceof RippleDrawable) {
                        H.getBackground().setState(new int[]{16842919, 16842910});
                    }
                    obj.d.setPressed(true);
                    this.j3.put(pointerId, obj);
                    I0();
                }
            } else {
                v74 v74Var = (v74) this.j3.get(pointerId);
                this.j3.remove(pointerId);
                if (H != null && v74Var != null) {
                    if (Math.sqrt(Math.pow(y - v74Var.b, 2.0d) + Math.pow(x - v74Var.a, 2.0d)) < an.e * 3.0f && !z3) {
                        j94 j94Var = this.m3;
                        if (!j94Var.F1.isShowing() || SystemClock.elapsedRealtime() - v74Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = v74Var.d;
                            int U = RecyclerView.U(view);
                            try {
                                if (view instanceof s84) {
                                    j94Var.F((s84) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof z74) {
                                    j94Var.V.E(U, (z74) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (v74Var != null && (v74Var.d.getBackground() instanceof RippleDrawable)) {
                    v74Var.d.getBackground().setState(new int[0]);
                }
                if (v74Var != null) {
                    v74Var.d.setPressed(false);
                }
            }
        }
        if (!super.dispatchTouchEvent(motionEvent) && (z3 || this.j3.size() <= 0)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        j94 j94Var = this.m3;
        if (!j94Var.f) {
            boolean h = h13.e().h(motionEvent, this, j94Var.j2, this.r2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        j94 j94Var = this.m3;
        if (j94Var.h0 && j94Var.g0) {
            this.i3 = true;
            j94Var.U.g1(0, 0);
            j94Var.g0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        j94Var.h(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.i3 = true;
        int size = View.MeasureSpec.getSize(i);
        j94 j94Var = this.m3;
        l74 l74Var = j94Var.U;
        int i3 = l74Var.J;
        if (an.S1()) {
            f = 60.0f;
        } else {
            f = 45.0f;
        }
        l74Var.x1(Math.max(1, size / an.M(f)));
        this.i3 = false;
        super.onMeasure(i, i2);
        if (i3 != l74Var.J) {
            j94Var.V.F(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        j94 j94Var = this.m3;
        int[] iArr = j94Var.H1;
        a44 a44Var = j94Var.F1;
        if (j94Var.V1 != null && a44Var != null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    float f = j94Var.Y1;
                    if (f != -10000.0f) {
                        if (Math.abs(f - motionEvent.getX()) > an.d1(true, 0.2f) || Math.abs(j94Var.Z1 - motionEvent.getY()) > an.d1(false, 0.2f)) {
                            j94Var.Y1 = -10000.0f;
                            j94Var.Z1 = -10000.0f;
                        }
                    }
                    getLocationOnScreen(iArr);
                    float x = motionEvent.getX() + iArr[0];
                    a44Var.c.getLocationOnScreen(iArr);
                    int M = (int) (x - (an.M(3.0f) + iArr[0]));
                    boolean z = a44Var.d;
                    z34 z34Var = a44Var.c;
                    if (!z) {
                        int max = Math.max(0, Math.min(5, M / (an.M(4.0f) + a44Var.e)));
                        if (z34Var.n[0] != max) {
                            an.c4(z34Var);
                            int[] iArr2 = z34Var.n;
                            if (iArr2[0] != max) {
                                iArr2[0] = max;
                                z34Var.invalidate();
                            }
                        }
                    }
                }
            } else {
                if (a44Var != null && a44Var.isShowing() && !a44Var.d) {
                    a44Var.dismiss();
                    int i = a44Var.c.n[0];
                    if (i >= 1 && i <= 5) {
                        str = (String) aw2.a.get(i - 1);
                    } else {
                        str = null;
                    }
                    String str2 = (String) j94Var.V1.getTag();
                    if (!j94Var.V1.b) {
                        if (str != null) {
                            p24.j.put(str2, str);
                            str2 = j94.a(str2, str);
                        } else {
                            p24.j.remove(str2);
                        }
                        j94Var.V1.a(p24.f(str2), j94Var.V1.b);
                        j94Var.F(j94Var.V1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        p24.r();
                    } else {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        s84 s84Var = j94Var.V1;
                        if (str != null) {
                            j94Var.F(s84Var, j94.a(replace, str));
                        } else {
                            j94Var.F(s84Var, replace);
                        }
                    }
                }
                if (a44Var == null || !a44Var.d) {
                    j94Var.V1 = null;
                }
                j94Var.Y1 = -10000.0f;
                j94Var.Z1 = -10000.0f;
            }
            if (a44Var == null || !a44Var.d || a44Var.isShowing()) {
                return true;
            }
        }
        j94Var.W1 = motionEvent.getX();
        j94Var.X1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void p0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            j94 j94Var = this.m3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                j94Var.K(true);
            }
            if (!canScrollVertically(1)) {
                j94Var.o(1, an.M(36.0f));
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }
}
