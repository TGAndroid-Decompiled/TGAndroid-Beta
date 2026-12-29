package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class wm3 extends sn0 implements dgb {
    public static final int F3 = 0;
    public float A3;
    public boolean B3;
    public fs6 C3;
    public int D3;
    public final an3 E3;
    public boolean n3;
    public boolean o3;
    public boolean p3;
    public final zm3 q3;
    public int r3;
    public float s3;
    public final Paint t3;
    public final RectF u3;
    public sl3 v3;
    public LongSparseArray w3;
    public Paint x3;
    public float y3;
    public float z3;

    public wm3(an3 an3Var, Context context, zm3 zm3Var) {
        super(context, null);
        this.E3 = an3Var;
        this.o3 = true;
        this.t3 = new Paint();
        this.u3 = new RectF();
        this.z3 = 1.0f;
        this.q3 = zm3Var;
        this.l3 = nm.M(200.0f);
    }

    @Override
    public final boolean E1() {
        return true;
    }

    @Override
    public final int I1() {
        return nm.M(48.0f);
    }

    public final void K1(defpackage.sl3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm3.K1(sl3, float, boolean):void");
    }

    public final void L1(boolean z, yi3 yi3Var) {
        apa.m1 = !apa.m1;
        SharedPreferences.Editor edit = mk7.g1().edit();
        edit.putBoolean("archiveHidden", apa.m1);
        edit.apply();
        an3 an3Var = this.E3;
        UndoView D3 = an3Var.D3();
        if (apa.m1) {
            if (yi3Var != null) {
                an3Var.j2 = true;
                an3Var.g1 = true;
                int top = (yi3Var.getTop() - getPaddingTop()) + yi3Var.getMeasuredHeight();
                if (an3Var.O && !an3Var.I0.g()) {
                    an3Var.V = true;
                    top += nm.M(81.0f);
                }
                C0(0, top, i63.g);
                if (z) {
                    an3Var.i1 = true;
                } else {
                    M1();
                }
            }
            D3.l(0L, 6, null, null);
            return;
        }
        D3.l(0L, 7, null, null);
        M1();
        if (z && yi3Var != null) {
            yi3Var.b0();
            yi3Var.invalidate();
        }
    }

    @Override
    public final boolean M0(View view) {
        if ((view instanceof bm5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    public final void M1() {
        byte b;
        boolean z = false;
        if (apa.m1) {
            b = 2;
        } else {
            b = 0;
        }
        zm3 zm3Var = this.q3;
        zm3Var.w = b;
        gl3 gl3Var = zm3Var.n;
        if (gl3Var != null) {
            if (b != 0) {
                z = true;
            }
            gl3Var.X = z;
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(an3.L4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.E3.R);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < getPaddingTop() + this.E3.R) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof yi3) && ((yi3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return an3.L4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zm3 zm3Var = this.q3;
        if (zm3Var.n != null && an3.L4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            zm3Var.n.c(canvas, true);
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
            an3 an3Var = this.E3;
            if (!an3Var.g1 && !this.q3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) an3Var).actionBar;
                    an3Var.h1 = !aVar.D();
                }
                return super.onInterceptTouchEvent(motionEvent);
            }
            return false;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.r3 = getPaddingTop();
        this.E3.D3 = 0.0f;
        this.q3.getClass();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        a aVar;
        int i4;
        float f;
        zm3[] zm3VarArr;
        AnimatorSet animatorSet;
        zm3 zm3Var = this.q3;
        int K0 = zm3Var.c.K0();
        float f2 = 0.0f;
        an3 an3Var = this.E3;
        if (K0 != -1 && zm3Var.e.H == 0 && zm3Var.c.y < 0 && zm3Var.a.getScrollState() != 1) {
            ci9 N = zm3Var.a.N(K0);
            if (N == null) {
                N = zm3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (zm3Var.s == 0 && an3Var.F3() && zm3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.p3 = true;
                zm3Var.c.g1(K0, (int) ((top - this.r3) + an3Var.D3 + 0.0f));
                this.p3 = false;
            }
        } else if (K0 == -1 && this.o3) {
            dl3 dl3Var = zm3Var.c;
            if (zm3Var.s == 0 && an3Var.F3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            dl3Var.g1(i3, (int) an3Var.R);
        }
        this.p3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) an3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = nm.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (an3Var.O && !an3Var.S) {
            i5 += nm.M(81.0f);
        }
        if (!an3Var.S) {
            i5 += nm.M(48.0f);
        }
        this.D3 = 0;
        float w3 = an3Var.w3(false);
        dn3 dn3Var = an3Var.O1;
        if (dn3Var != null) {
            f = dn3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = nm.M(50.0f);
        om3 om3Var = an3Var.D0;
        if (om3Var != null) {
            f2 = om3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * w3);
        int i7 = i5 + i6;
        this.D3 += i6;
        dn3 dn3Var2 = an3Var.O1;
        if (dn3Var2 != null) {
            int c = (int) dn3Var2.c(nm.V1(nm.M(14.0f), nm.M(7.0f), w3));
            i7 += c;
            this.D3 += c;
        }
        int M2 = i7 - nm.M(Math.max(w3, f) * 5.0f);
        this.D3 -= nm.M(Math.max(w3, f) * 5.0f);
        int M22 = an3Var.M2();
        if (M2 != this.j3 || M22 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, M22);
            boolean z = an3Var.O;
            lp4 lp4Var = zm3Var.x;
            if (z) {
                lp4Var.setPaddingTop(M2 - nm.M(81.0f));
            } else {
                lp4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof kn3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.p3 = false;
        if (this.o3 && an3Var.getMessagesController().W1) {
            if (zm3Var.s == 0 && an3Var.F3()) {
                this.p3 = true;
                ((xb6) getLayoutManager()).g1(1, (int) an3Var.R);
                this.p3 = false;
            }
            this.o3 = false;
        }
        super.onMeasure(i, i2);
        if (!an3Var.q2 && M2 != 0 && (zm3VarArr = an3Var.i0) != null && zm3VarArr.length > 1 && !an3Var.r3 && (animatorSet = an3Var.l3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ci9 ci9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        int i8;
        if (!this.Z1) {
            an3 an3Var = this.E3;
            if (!an3Var.g1 && !an3Var.H) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                zm3 zm3Var = this.q3;
                if (action == 1 || action == 3) {
                    n16 n16Var = zm3Var.e;
                    if (n16Var.H != 0) {
                        ym3 ym3Var = zm3Var.f;
                        if (ym3Var.f) {
                            ym3Var.g = true;
                            if (n16Var.i(null, 4) != 0 && (ci9Var = zm3Var.f.e) != null) {
                                View view = ci9Var.a;
                                if (view instanceof yi3) {
                                    yi3 yi3Var = (yi3) view;
                                    long dialogId = yi3Var.getDialogId();
                                    if (gj3.C(dialogId)) {
                                        L1(false, yi3Var);
                                    } else {
                                        g0c g0cVar = (g0c) an3Var.getMessagesController().W.f(dialogId);
                                        if (g0cVar != null) {
                                            if (!qe2.Y(an3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                                i = ((e) an3Var).currentAccount;
                                                if (apa.m(i) != 1) {
                                                    i2 = ((e) an3Var).currentAccount;
                                                    if (apa.m(i2) != 3) {
                                                        i3 = ((e) an3Var).currentAccount;
                                                        if (apa.m(i3) != 0) {
                                                            i4 = ((e) an3Var).currentAccount;
                                                            if (apa.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                an3Var.S4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            an3Var.T2 = !an3Var.P3(g0cVar);
                                                            an3Var.S4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!an3Var.getMessagesController().t2(dialogId, 0L, null)) {
                                                        dz7.n(t9f.w0).T(dialogId, 3, 0L);
                                                        if (v41.a(an3Var)) {
                                                            v41.z(an3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) an3Var).currentAccount;
                                                        an3Var.U2 = !mk7.w1(i5).t2(dialogId, 0L, null);
                                                        if (an3Var.U2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        an3Var.V2 = i6;
                                                        an3Var.S4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (g0cVar.unread_count <= 0 && !g0cVar.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    an3Var.S2 = i7;
                                                    an3Var.S4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                an3Var.S4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (zm3Var.s == 0 && ((action == 1 || action == 3) && zm3Var.w == 2 && an3Var.F3() && ((xb6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    yi3 u3 = an3.u3(zm3Var);
                    if (u3 != null) {
                        if (apa.l1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (nm.M(f) * 0.85f);
                        int measuredHeight = u3.getMeasuredHeight() + (u3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - an3Var.i3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (zm3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    an3Var.j2 = true;
                                    C0(0, u3.getTop() - paddingTop, i63.h);
                                }
                                if (!an3Var.k3) {
                                    an3Var.k3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    gl3 gl3Var = zm3Var.n;
                                    if (gl3Var != null) {
                                        gl3Var.a(true);
                                    }
                                }
                                u3.i0();
                                zm3Var.w = (byte) 1;
                                if (nm.E1()) {
                                    nm.k2(fj6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            an3Var.j2 = true;
                            C0(0, measuredHeight, i63.h);
                            i8 = 2;
                            zm3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new jt1(this, (byte) 21));
                            ofFloat.setDuration(Math.max(100L, mob.x(getViewOffset(), nm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(i63.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new dh2(this, (byte) 14));
                            ofFloat.start();
                        }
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
        if (this.p3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setAdapter(gh9 gh9Var) {
        super.setAdapter(gh9Var);
        this.o3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.s3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        an3.L4 = f;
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
