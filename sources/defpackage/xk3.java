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
public final class xk3 extends sm0 implements g9b {
    public static final int C3 = 0;
    public int A3;
    public final bl3 B3;
    public boolean k3;
    public boolean l3;
    public boolean m3;
    public final al3 n3;
    public int o3;
    public float p3;
    public final Paint q3;
    public final RectF r3;
    public qj3 s3;
    public LongSparseArray t3;
    public Paint u3;
    public float v3;
    public float w3;
    public float x3;
    public boolean y3;
    public kec z3;

    public xk3(bl3 bl3Var, Context context, al3 al3Var) {
        super(context, null);
        this.B3 = bl3Var;
        this.l3 = true;
        this.q3 = new Paint();
        this.r3 = new RectF();
        this.w3 = 1.0f;
        this.n3 = al3Var;
        this.i3 = hm.L(200.0f);
    }

    @Override
    public final int B1() {
        return hm.L(48.0f);
    }

    public final void D1(defpackage.qj3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk3.D1(qj3, float, boolean):void");
    }

    public final void E1(boolean z, xg3 xg3Var) {
        rha.m1 = !rha.m1;
        SharedPreferences.Editor edit = ye7.f1().edit();
        edit.putBoolean("archiveHidden", rha.m1);
        edit.apply();
        bl3 bl3Var = this.B3;
        UndoView w3 = bl3Var.w3();
        if (rha.m1) {
            if (xg3Var != null) {
                bl3Var.g2 = true;
                bl3Var.d1 = true;
                int top = (xg3Var.getTop() - getPaddingTop()) + xg3Var.getMeasuredHeight();
                if (bl3Var.L && !bl3Var.F0.g()) {
                    bl3Var.S = true;
                    top += hm.L(81.0f);
                }
                y0(0, top, r53.g);
                if (z) {
                    bl3Var.f1 = true;
                } else {
                    F1();
                }
            }
            w3.l(0L, 6, null, null);
            return;
        }
        w3.l(0L, 7, null, null);
        F1();
        if (z && xg3Var != null) {
            xg3Var.d0();
            xg3Var.invalidate();
        }
    }

    public final void F1() {
        byte b;
        boolean z = false;
        if (rha.m1) {
            b = 2;
        } else {
            b = 0;
        }
        al3 al3Var = this.n3;
        al3Var.w = b;
        ej3 ej3Var = al3Var.n;
        if (ej3Var != null) {
            if (b != 0) {
                z = true;
            }
            ej3Var.X = z;
        }
    }

    @Override
    public final boolean H0(View view) {
        if ((view instanceof fh5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(bl3.H4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk3.dispatchDraw(android.graphics.Canvas):void");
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
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof xg3) && ((xg3) view).r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return bl3.H4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        al3 al3Var = this.n3;
        if (al3Var.n != null && bl3.H4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            al3Var.n.c(canvas, true);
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
            bl3 bl3Var = this.B3;
            if (!bl3Var.d1 && !this.n3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) bl3Var).actionBar;
                    bl3Var.e1 = !aVar.z();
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
        al3[] al3VarArr;
        AnimatorSet animatorSet;
        al3 al3Var = this.n3;
        int K0 = al3Var.c.K0();
        float f2 = 0.0f;
        bl3 bl3Var = this.B3;
        if (K0 != -1 && al3Var.e.E == 0 && al3Var.c.y < 0 && al3Var.a.getScrollState() != 1) {
            xa9 L = al3Var.a.L(K0);
            if (L == null) {
                L = al3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (al3Var.s == 0 && bl3Var.y3() && al3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.m3 = true;
                al3Var.c.g1(K0, (int) ((top - this.o3) + bl3Var.A3 + 0.0f));
                this.m3 = false;
            }
        } else if (K0 == -1 && this.l3) {
            bj3 bj3Var = al3Var.c;
            if (al3Var.s == 0 && bl3Var.y3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            bj3Var.g1(i3, (int) bl3Var.O);
        }
        this.m3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) bl3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = hm.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (bl3Var.L && !bl3Var.P) {
            i5 += hm.L(81.0f);
        }
        if (!bl3Var.P) {
            i5 += hm.L(48.0f);
        }
        this.A3 = 0;
        float p3 = bl3Var.p3(false);
        el3 el3Var = bl3Var.L1;
        if (el3Var != null) {
            f = el3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float L2 = hm.L(50.0f);
        ok3 ok3Var = bl3Var.A0;
        if (ok3Var != null) {
            f2 = ok3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((L2 + f2) * p3);
        int i7 = i5 + i6;
        this.A3 += i6;
        el3 el3Var2 = bl3Var.L1;
        if (el3Var2 != null) {
            int c = (int) el3Var2.c(hm.R1(hm.L(14.0f), hm.L(7.0f), p3));
            i7 += c;
            this.A3 += c;
        }
        int L3 = i7 - hm.L(Math.max(p3, f) * 5.0f);
        this.A3 -= hm.L(Math.max(p3, f) * 5.0f);
        int F2 = bl3Var.F2();
        if (L3 != this.g3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(L3);
            setPadding(0, L3, 0, F2);
            boolean z = bl3Var.L;
            xl4 xl4Var = al3Var.x;
            if (z) {
                xl4Var.setPaddingTop(L3 - hm.L(81.0f));
            } else {
                xl4Var.setPaddingTop(L3);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof ll3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.m3 = false;
        if (this.l3 && bl3Var.getMessagesController().R1) {
            if (al3Var.s == 0 && bl3Var.y3()) {
                this.m3 = true;
                ((v66) getLayoutManager()).g1(1, (int) bl3Var.O);
                this.m3 = false;
            }
            this.l3 = false;
        }
        super.onMeasure(i, i2);
        if (!bl3Var.n2 && L3 != 0 && (al3VarArr = bl3Var.f0) != null && al3VarArr.length > 1 && !bl3Var.o3 && (animatorSet = bl3Var.i3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xa9 xa9Var;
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
            bl3 bl3Var = this.B3;
            if (!bl3Var.d1 && !bl3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                al3 al3Var = this.n3;
                if (action == 1 || action == 3) {
                    hw5 hw5Var = al3Var.e;
                    if (hw5Var.E != 0) {
                        zk3 zk3Var = al3Var.f;
                        if (zk3Var.f) {
                            zk3Var.g = true;
                            if (hw5Var.i(null, 4) != 0 && (xa9Var = al3Var.f.e) != null) {
                                View view = xa9Var.a;
                                if (view instanceof xg3) {
                                    xg3 xg3Var = (xg3) view;
                                    long dialogId = xg3Var.getDialogId();
                                    if (fh3.C(dialogId)) {
                                        E1(false, xg3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) bl3Var.getMessagesController().R.f(dialogId);
                                        if (dialog != null) {
                                            if (!de2.Y(bl3Var.getMessagesController().N0(Long.valueOf(-dialogId)))) {
                                                i = ((e) bl3Var).currentAccount;
                                                if (rha.m(i) != 1) {
                                                    i2 = ((e) bl3Var).currentAccount;
                                                    if (rha.m(i2) != 3) {
                                                        i3 = ((e) bl3Var).currentAccount;
                                                        if (rha.m(i3) != 0) {
                                                            i4 = ((e) bl3Var).currentAccount;
                                                            if (rha.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                bl3Var.K4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            bl3Var.Q2 = !bl3Var.H3(dialog);
                                                            bl3Var.K4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!bl3Var.getMessagesController().q2(dialogId, 0L, null)) {
                                                        nr7.n(aec.t0).T(dialogId, 3, 0L);
                                                        if (d41.a(bl3Var)) {
                                                            d41.z(bl3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) bl3Var).currentAccount;
                                                        bl3Var.R2 = !ye7.t1(i5).q2(dialogId, 0L, null);
                                                        if (bl3Var.R2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        bl3Var.S2 = i6;
                                                        bl3Var.K4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    bl3Var.P2 = i7;
                                                    bl3Var.K4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                bl3Var.K4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (al3Var.s == 0 && ((action == 1 || action == 3) && al3Var.w == 2 && bl3Var.y3() && ((v66) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    xg3 n3 = bl3.n3(al3Var);
                    if (n3 != null) {
                        if (rha.l1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int L = (int) (hm.L(f) * 0.85f);
                        int measuredHeight = n3.getMeasuredHeight() + (n3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - bl3Var.f3;
                        if (measuredHeight >= L && currentTimeMillis >= 200) {
                            if (al3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    bl3Var.g2 = true;
                                    y0(0, n3.getTop() - paddingTop, r53.h);
                                }
                                if (!bl3Var.h3) {
                                    bl3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    ej3 ej3Var = al3Var.n;
                                    if (ej3Var != null) {
                                        ej3Var.a(true);
                                    }
                                }
                                n3.j0();
                                al3Var.w = (byte) 1;
                                if (hm.A1()) {
                                    hm.g2(nd6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            bl3Var.g2 = true;
                            y0(0, measuredHeight, r53.h);
                            i8 = 2;
                            al3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new ft1(this, (byte) 18));
                            ofFloat.setDuration(Math.max(100L, mk9.x(getViewOffset(), hm.L(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(r53.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new wh2(this, (byte) 12));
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
    public void setAdapter(aa9 aa9Var) {
        super.setAdapter(aa9Var);
        this.l3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.p3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        bl3.H4 = f;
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
    public final boolean y1() {
        return true;
    }
}
