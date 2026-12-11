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
public final class wl3 extends bn0 implements seb {
    public static final int D3 = 0;
    public ojc A3;
    public int B3;
    public final am3 C3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public final zl3 o3;
    public int p3;
    public float q3;
    public final Paint r3;
    public final RectF s3;
    public qk3 t3;
    public LongSparseArray u3;
    public Paint v3;
    public float w3;
    public float x3;
    public float y3;
    public boolean z3;

    public wl3(am3 am3Var, Context context, zl3 zl3Var) {
        super(context, null);
        this.C3 = am3Var;
        this.m3 = true;
        this.r3 = new Paint();
        this.s3 = new RectF();
        this.x3 = 1.0f;
        this.o3 = zl3Var;
        this.j3 = am.M(200.0f);
    }

    @Override
    public final boolean D1() {
        return true;
    }

    @Override
    public final int G1() {
        return am.M(48.0f);
    }

    public final void I1(defpackage.qk3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl3.I1(qk3, float, boolean):void");
    }

    public final void J1(boolean z, xh3 xh3Var) {
        uma.l1 = !uma.l1;
        SharedPreferences.Editor edit = li7.e1().edit();
        edit.putBoolean("archiveHidden", uma.l1);
        edit.apply();
        am3 am3Var = this.C3;
        UndoView w3 = am3Var.w3();
        if (uma.l1) {
            if (xh3Var != null) {
                am3Var.g2 = true;
                am3Var.d1 = true;
                int top = (xh3Var.getTop() - getPaddingTop()) + xh3Var.getMeasuredHeight();
                if (am3Var.L && !am3Var.F0.g()) {
                    am3Var.S = true;
                    top += am.M(81.0f);
                }
                A0(0, top, r63.g);
                if (z) {
                    am3Var.f1 = true;
                } else {
                    K1();
                }
            }
            w3.l(0L, 6, null, null);
            return;
        }
        w3.l(0L, 7, null, null);
        K1();
        if (z && xh3Var != null) {
            xh3Var.b0();
            xh3Var.invalidate();
        }
    }

    @Override
    public final boolean K0(View view) {
        if ((view instanceof yk5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    public final void K1() {
        byte b;
        boolean z = false;
        if (uma.l1) {
            b = 2;
        } else {
            b = 0;
        }
        zl3 zl3Var = this.o3;
        zl3Var.w = b;
        ek3 ek3Var = zl3Var.n;
        if (ek3Var != null) {
            if (b != 0) {
                z = true;
            }
            ek3Var.X = z;
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(am3.I4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.C3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < getPaddingTop() + this.C3.O) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof xh3) && ((xh3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return am3.I4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zl3 zl3Var = this.o3;
        if (zl3Var.n != null && am3.I4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            zl3Var.n.c(canvas, true);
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
            am3 am3Var = this.C3;
            if (!am3Var.d1 && !this.o3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) am3Var).actionBar;
                    am3Var.e1 = !aVar.C();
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
        this.p3 = getPaddingTop();
        this.C3.A3 = 0.0f;
        this.o3.getClass();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        a aVar;
        int i4;
        float f;
        zl3[] zl3VarArr;
        AnimatorSet animatorSet;
        zl3 zl3Var = this.o3;
        int K0 = zl3Var.c.K0();
        float f2 = 0.0f;
        am3 am3Var = this.C3;
        if (K0 != -1 && zl3Var.e.E == 0 && zl3Var.c.y < 0 && zl3Var.a.getScrollState() != 1) {
            zf9 L = zl3Var.a.L(K0);
            if (L == null) {
                L = zl3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (zl3Var.s == 0 && am3Var.y3() && zl3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.n3 = true;
                zl3Var.c.g1(K0, (int) ((top - this.p3) + am3Var.A3 + 0.0f));
                this.n3 = false;
            }
        } else if (K0 == -1 && this.m3) {
            bk3 bk3Var = zl3Var.c;
            if (zl3Var.s == 0 && am3Var.y3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            bk3Var.g1(i3, (int) am3Var.O);
        }
        this.n3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) am3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = am.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (am3Var.L && !am3Var.P) {
            i5 += am.M(81.0f);
        }
        if (!am3Var.P) {
            i5 += am.M(48.0f);
        }
        this.B3 = 0;
        float p3 = am3Var.p3(false);
        dm3 dm3Var = am3Var.L1;
        if (dm3Var != null) {
            f = dm3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = am.M(50.0f);
        ol3 ol3Var = am3Var.A0;
        if (ol3Var != null) {
            f2 = ol3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * p3);
        int i7 = i5 + i6;
        this.B3 += i6;
        dm3 dm3Var2 = am3Var.L1;
        if (dm3Var2 != null) {
            int c = (int) dm3Var2.c(am.U1(am.M(14.0f), am.M(7.0f), p3));
            i7 += c;
            this.B3 += c;
        }
        int M2 = i7 - am.M(Math.max(p3, f) * 5.0f);
        this.B3 -= am.M(Math.max(p3, f) * 5.0f);
        int F2 = am3Var.F2();
        if (M2 != this.h3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, F2);
            boolean z = am3Var.L;
            ao4 ao4Var = zl3Var.x;
            if (z) {
                ao4Var.setPaddingTop(M2 - am.M(81.0f));
            } else {
                ao4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof km3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.n3 = false;
        if (this.m3 && am3Var.getMessagesController().T1) {
            if (zl3Var.s == 0 && am3Var.y3()) {
                this.n3 = true;
                ((pa6) getLayoutManager()).g1(1, (int) am3Var.O);
                this.n3 = false;
            }
            this.m3 = false;
        }
        super.onMeasure(i, i2);
        if (!am3Var.n2 && M2 != 0 && (zl3VarArr = am3Var.f0) != null && zl3VarArr.length > 1 && !am3Var.o3 && (animatorSet = am3Var.i3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zf9 zf9Var;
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
            am3 am3Var = this.C3;
            if (!am3Var.d1 && !am3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                zl3 zl3Var = this.o3;
                if (action == 1 || action == 3) {
                    a06 a06Var = zl3Var.e;
                    if (a06Var.E != 0) {
                        yl3 yl3Var = zl3Var.f;
                        if (yl3Var.f) {
                            yl3Var.g = true;
                            if (a06Var.i(null, 4) != 0 && (zf9Var = zl3Var.f.e) != null) {
                                View view = zf9Var.a;
                                if (view instanceof xh3) {
                                    xh3 xh3Var = (xh3) view;
                                    long dialogId = xh3Var.getDialogId();
                                    if (fi3.C(dialogId)) {
                                        J1(false, xh3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) am3Var.getMessagesController().T.f(dialogId);
                                        if (dialog != null) {
                                            if (!ve2.Y(am3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                i = ((e) am3Var).currentAccount;
                                                if (uma.m(i) != 1) {
                                                    i2 = ((e) am3Var).currentAccount;
                                                    if (uma.m(i2) != 3) {
                                                        i3 = ((e) am3Var).currentAccount;
                                                        if (uma.m(i3) != 0) {
                                                            i4 = ((e) am3Var).currentAccount;
                                                            if (uma.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                am3Var.L4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            am3Var.Q2 = !am3Var.I3(dialog);
                                                            am3Var.L4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!am3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        pw7.n(djc.t0).T(dialogId, 3, 0L);
                                                        if (m41.a(am3Var)) {
                                                            m41.z(am3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) am3Var).currentAccount;
                                                        am3Var.R2 = !li7.s1(i5).p2(dialogId, 0L, null);
                                                        if (am3Var.R2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        am3Var.S2 = i6;
                                                        am3Var.L4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    am3Var.P2 = i7;
                                                    am3Var.L4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                am3Var.L4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (zl3Var.s == 0 && ((action == 1 || action == 3) && zl3Var.w == 2 && am3Var.y3() && ((pa6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    xh3 n3 = am3.n3(zl3Var);
                    if (n3 != null) {
                        if (uma.k1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (am.M(f) * 0.85f);
                        int measuredHeight = n3.getMeasuredHeight() + (n3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - am3Var.f3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (zl3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    am3Var.g2 = true;
                                    A0(0, n3.getTop() - paddingTop, r63.h);
                                }
                                if (!am3Var.h3) {
                                    am3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    ek3 ek3Var = zl3Var.n;
                                    if (ek3Var != null) {
                                        ek3Var.a(true);
                                    }
                                }
                                n3.h0();
                                zl3Var.w = (byte) 1;
                                if (am.D1()) {
                                    am.j2(jh6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            am3Var.g2 = true;
                            A0(0, measuredHeight, r63.h);
                            i8 = 2;
                            zl3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new h02(this, (byte) 19));
                            ofFloat.setDuration(Math.max(100L, gp9.x(getViewOffset(), am.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(r63.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new ni2(this, (byte) 12));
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
        if (this.n3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setAdapter(df9 df9Var) {
        super.setAdapter(df9Var);
        this.m3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.q3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        am3.I4 = f;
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
