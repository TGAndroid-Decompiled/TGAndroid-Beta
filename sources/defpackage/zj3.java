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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class zj3 extends sl0 implements y8b {
    public static final int C3 = 0;
    public int A3;
    public final dk3 B3;
    public boolean k3;
    public boolean l3;
    public boolean m3;
    public final ck3 n3;
    public int o3;
    public float p3;
    public final Paint q3;
    public final RectF r3;
    public si3 s3;
    public LongSparseArray t3;
    public Paint u3;
    public float v3;
    public float w3;
    public float x3;
    public boolean y3;
    public zdc z3;

    public zj3(dk3 dk3Var, Context context, ck3 ck3Var) {
        super(context, null);
        this.B3 = dk3Var;
        this.l3 = true;
        this.q3 = new Paint();
        this.r3 = new RectF();
        this.w3 = 1.0f;
        this.n3 = ck3Var;
        this.i3 = gl.M(200.0f);
    }

    @Override
    public final int C1() {
        return gl.M(48.0f);
    }

    public final void E1(defpackage.si3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj3.E1(si3, float, boolean):void");
    }

    public final void F1(boolean z, xf3 xf3Var) {
        kha.m1 = !kha.m1;
        SharedPreferences.Editor edit = ce7.e1().edit();
        edit.putBoolean("archiveHidden", kha.m1);
        edit.apply();
        dk3 dk3Var = this.B3;
        UndoView v3 = dk3Var.v3();
        if (kha.m1) {
            if (xf3Var != null) {
                dk3Var.g2 = true;
                dk3Var.d1 = true;
                int top = (xf3Var.getTop() - getPaddingTop()) + xf3Var.getMeasuredHeight();
                if (dk3Var.L && !dk3Var.F0.g()) {
                    dk3Var.S = true;
                    top += gl.M(81.0f);
                }
                z0(0, top, t43.g);
                if (z) {
                    dk3Var.f1 = true;
                } else {
                    G1();
                }
            }
            v3.l(0L, 6, null, null);
            return;
        }
        v3.l(0L, 7, null, null);
        G1();
        if (z && xf3Var != null) {
            xf3Var.c0();
            xf3Var.invalidate();
        }
    }

    public final void G1() {
        byte b;
        boolean z = false;
        if (kha.m1) {
            b = 2;
        } else {
            b = 0;
        }
        ck3 ck3Var = this.n3;
        ck3Var.w = b;
        gi3 gi3Var = ck3Var.n;
        if (gi3Var != null) {
            if (b != 0) {
                z = true;
            }
            gi3Var.X = z;
        }
    }

    @Override
    public final boolean I0(View view) {
        if ((view instanceof kg5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(dk3.H4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.B3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < getPaddingTop() + this.B3.O) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof xf3) && ((xf3) view).r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return dk3.H4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ck3 ck3Var = this.n3;
        if (ck3Var.n != null && dk3.H4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            ck3Var.n.c(canvas, true);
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
            dk3 dk3Var = this.B3;
            if (!dk3Var.d1 && !this.n3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) dk3Var).actionBar;
                    dk3Var.e1 = !aVar.z();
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
        this.o3 = getPaddingTop();
        this.B3.A3 = 0.0f;
        this.n3.getClass();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        a aVar;
        int i4;
        float f;
        ck3[] ck3VarArr;
        AnimatorSet animatorSet;
        ck3 ck3Var = this.n3;
        int K0 = ck3Var.c.K0();
        float f2 = 0.0f;
        dk3 dk3Var = this.B3;
        if (K0 != -1 && ck3Var.e.E == 0 && ck3Var.c.y < 0 && ck3Var.a.getScrollState() != 1) {
            na9 L = ck3Var.a.L(K0);
            if (L == null) {
                L = ck3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (ck3Var.s == 0 && dk3Var.x3() && ck3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.m3 = true;
                ck3Var.c.g1(K0, (int) ((top - this.o3) + dk3Var.A3 + 0.0f));
                this.m3 = false;
            }
        } else if (K0 == -1 && this.l3) {
            di3 di3Var = ck3Var.c;
            if (ck3Var.s == 0 && dk3Var.x3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            di3Var.g1(i3, (int) dk3Var.O);
        }
        this.m3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) dk3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = gl.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (dk3Var.L && !dk3Var.P) {
            i5 += gl.M(81.0f);
        }
        if (!dk3Var.P) {
            i5 += gl.M(48.0f);
        }
        this.A3 = 0;
        float o3 = dk3Var.o3(false);
        gk3 gk3Var = dk3Var.L1;
        if (gk3Var != null) {
            f = gk3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = gl.M(50.0f);
        rj3 rj3Var = dk3Var.A0;
        if (rj3Var != null) {
            f2 = rj3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * o3);
        int i7 = i5 + i6;
        this.A3 += i6;
        gk3 gk3Var2 = dk3Var.L1;
        if (gk3Var2 != null) {
            int c = (int) gk3Var2.c(gl.S1(gl.M(14.0f), gl.M(7.0f), o3));
            i7 += c;
            this.A3 += c;
        }
        int M2 = i7 - gl.M(Math.max(o3, f) * 5.0f);
        this.A3 -= gl.M(Math.max(o3, f) * 5.0f);
        int E2 = dk3Var.E2();
        if (M2 != this.g3 || E2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, E2);
            boolean z = dk3Var.L;
            pl4 pl4Var = ck3Var.x;
            if (z) {
                pl4Var.setPaddingTop(M2 - gl.M(81.0f));
            } else {
                pl4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof ok3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.m3 = false;
        if (this.l3 && dk3Var.getMessagesController().R1) {
            if (ck3Var.s == 0 && dk3Var.x3()) {
                this.m3 = true;
                ((a66) getLayoutManager()).g1(1, (int) dk3Var.O);
                this.m3 = false;
            }
            this.l3 = false;
        }
        super.onMeasure(i, i2);
        if (!dk3Var.n2 && M2 != 0 && (ck3VarArr = dk3Var.f0) != null && ck3VarArr.length > 1 && !dk3Var.o3 && (animatorSet = dk3Var.i3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        na9 na9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        int i8;
        if (!this.W1) {
            dk3 dk3Var = this.B3;
            if (!dk3Var.d1 && !dk3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                ck3 ck3Var = this.n3;
                if (action == 1 || action == 3) {
                    mv5 mv5Var = ck3Var.e;
                    if (mv5Var.E != 0) {
                        bk3 bk3Var = ck3Var.f;
                        if (bk3Var.f) {
                            bk3Var.g = true;
                            if (mv5Var.i(null, 4) != 0 && (na9Var = ck3Var.f.e) != null) {
                                View view = na9Var.a;
                                if (view instanceof xf3) {
                                    xf3 xf3Var = (xf3) view;
                                    long dialogId = xf3Var.getDialogId();
                                    if (fg3.C(dialogId)) {
                                        F1(false, xf3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) dk3Var.getMessagesController().R.f(dialogId);
                                        if (dialog != null) {
                                            if (!fd2.Y(dk3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                i = ((e) dk3Var).currentAccount;
                                                if (kha.m(i) != 1) {
                                                    i2 = ((e) dk3Var).currentAccount;
                                                    if (kha.m(i2) != 3) {
                                                        i3 = ((e) dk3Var).currentAccount;
                                                        if (kha.m(i3) != 0) {
                                                            i4 = ((e) dk3Var).currentAccount;
                                                            if (kha.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                dk3Var.J4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            dk3Var.Q2 = !dk3Var.G3(dialog);
                                                            dk3Var.J4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!dk3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        dr7.n(pdc.t0).T(dialogId, 3, 0L);
                                                        if (e31.a(dk3Var)) {
                                                            e31.z(dk3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) dk3Var).currentAccount;
                                                        dk3Var.R2 = !ce7.s1(i5).p2(dialogId, 0L, null);
                                                        if (dk3Var.R2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        dk3Var.S2 = i6;
                                                        dk3Var.J4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    dk3Var.P2 = i7;
                                                    dk3Var.J4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                dk3Var.J4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (ck3Var.s == 0 && ((action == 1 || action == 3) && ck3Var.w == 2 && dk3Var.x3() && ((a66) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    xf3 m3 = dk3.m3(ck3Var);
                    if (m3 != null) {
                        if (kha.l1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (gl.M(f) * 0.85f);
                        int measuredHeight = m3.getMeasuredHeight() + (m3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - dk3Var.f3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (ck3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    dk3Var.g2 = true;
                                    z0(0, m3.getTop() - paddingTop, t43.h);
                                }
                                if (!dk3Var.h3) {
                                    dk3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    gi3 gi3Var = ck3Var.n;
                                    if (gi3Var != null) {
                                        gi3Var.a(true);
                                    }
                                }
                                m3.i0();
                                ck3Var.w = (byte) 1;
                                if (gl.B1()) {
                                    gl.h2(sc6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            dk3Var.g2 = true;
                            z0(0, measuredHeight, t43.h);
                            i8 = 2;
                            ck3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new dz1(this, (byte) 17));
                            ofFloat.setDuration(Math.max(100L, ck9.x(getViewOffset(), gl.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(t43.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new ln2(this, (byte) 10));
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
        if (this.m3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setAdapter(r99 r99Var) {
        super.setAdapter(r99Var);
        this.l3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.p3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        dk3.H4 = f;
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

    @Override
    public final boolean z1() {
        return true;
    }
}
