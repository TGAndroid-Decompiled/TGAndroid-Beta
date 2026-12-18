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
public final class xo3 extends sn0 implements bob {
    public static final int G3 = 0;
    public float A3;
    public float B3;
    public boolean C3;
    public juc D3;
    public int E3;
    public final bp3 F3;
    public boolean o3;
    public boolean p3;
    public boolean q3;
    public final ap3 r3;
    public int s3;
    public float t3;
    public final Paint u3;
    public final RectF v3;
    public rn3 w3;
    public LongSparseArray x3;
    public Paint y3;
    public float z3;

    public xo3(bp3 bp3Var, Context context, ap3 ap3Var) {
        super(context, null);
        this.F3 = bp3Var;
        this.p3 = true;
        this.u3 = new Paint();
        this.v3 = new RectF();
        this.A3 = 1.0f;
        this.r3 = ap3Var;
        this.m3 = cm.M(200.0f);
    }

    @Override
    public final boolean D1() {
        return true;
    }

    @Override
    public final int G1() {
        return cm.M(48.0f);
    }

    public final void I1(defpackage.rn3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xo3.I1(rn3, float, boolean):void");
    }

    public final void J1(boolean z, yk3 yk3Var) {
        hwa.m1 = !hwa.m1;
        SharedPreferences.Editor edit = ep7.e1().edit();
        edit.putBoolean("archiveHidden", hwa.m1);
        edit.apply();
        bp3 bp3Var = this.F3;
        UndoView D3 = bp3Var.D3();
        if (hwa.m1) {
            if (yk3Var != null) {
                bp3Var.j2 = true;
                bp3Var.g1 = true;
                int top = (yk3Var.getTop() - getPaddingTop()) + yk3Var.getMeasuredHeight();
                if (bp3Var.O && !bp3Var.I0.g()) {
                    bp3Var.V = true;
                    top += cm.M(81.0f);
                }
                C0(0, top, i83.g);
                if (z) {
                    bp3Var.i1 = true;
                } else {
                    K1();
                }
            }
            D3.l(0L, 6, null, null);
            return;
        }
        D3.l(0L, 7, null, null);
        K1();
        if (z && yk3Var != null) {
            yk3Var.a0();
            yk3Var.invalidate();
        }
    }

    public final void K1() {
        byte b;
        boolean z = false;
        if (hwa.m1) {
            b = 2;
        } else {
            b = 0;
        }
        ap3 ap3Var = this.r3;
        ap3Var.w = b;
        fn3 fn3Var = ap3Var.n;
        if (fn3Var != null) {
            if (b != 0) {
                z = true;
            }
            fn3Var.X = z;
        }
    }

    @Override
    public final boolean L0(View view) {
        if ((view instanceof qq5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(bp3.L4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.F3.R);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xo3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < getPaddingTop() + this.F3.R) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof yk3) && ((yk3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return bp3.L4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ap3 ap3Var = this.r3;
        if (ap3Var.n != null && bp3.L4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            ap3Var.n.c(canvas, true);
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
            bp3 bp3Var = this.F3;
            if (!bp3Var.g1 && !this.r3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) bp3Var).actionBar;
                    bp3Var.h1 = !aVar.B();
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
        this.s3 = getPaddingTop();
        this.F3.D3 = 0.0f;
        this.r3.getClass();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        a aVar;
        int i4;
        float f;
        ap3[] ap3VarArr;
        AnimatorSet animatorSet;
        ap3 ap3Var = this.r3;
        int K0 = ap3Var.c.K0();
        float f2 = 0.0f;
        bp3 bp3Var = this.F3;
        if (K0 != -1 && ap3Var.e.H == 0 && ap3Var.c.y < 0 && ap3Var.a.getScrollState() != 1) {
            co9 N = ap3Var.a.N(K0);
            if (N == null) {
                N = ap3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (ap3Var.s == 0 && bp3Var.F3() && ap3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.q3 = true;
                ap3Var.c.g1(K0, (int) ((top - this.s3) + bp3Var.D3 + 0.0f));
                this.q3 = false;
            }
        } else if (K0 == -1 && this.p3) {
            cn3 cn3Var = ap3Var.c;
            if (ap3Var.s == 0 && bp3Var.F3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            cn3Var.g1(i3, (int) bp3Var.R);
        }
        this.q3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) bp3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = cm.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (bp3Var.O && !bp3Var.S) {
            i5 += cm.M(81.0f);
        }
        if (!bp3Var.S) {
            i5 += cm.M(48.0f);
        }
        this.E3 = 0;
        float w3 = bp3Var.w3(false);
        ep3 ep3Var = bp3Var.O1;
        if (ep3Var != null) {
            f = ep3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = cm.M(50.0f);
        po3 po3Var = bp3Var.D0;
        if (po3Var != null) {
            f2 = po3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * w3);
        int i7 = i5 + i6;
        this.E3 += i6;
        ep3 ep3Var2 = bp3Var.O1;
        if (ep3Var2 != null) {
            int c = (int) ep3Var2.c(cm.U1(cm.M(14.0f), cm.M(7.0f), w3));
            i7 += c;
            this.E3 += c;
        }
        int M2 = i7 - cm.M(Math.max(w3, f) * 5.0f);
        this.E3 -= cm.M(Math.max(w3, f) * 5.0f);
        int M22 = bp3Var.M2();
        if (M2 != this.k3 || M22 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, M22);
            boolean z = bp3Var.O;
            js4 js4Var = ap3Var.x;
            if (z) {
                js4Var.setPaddingTop(M2 - cm.M(81.0f));
            } else {
                js4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof lp3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.q3 = false;
        if (this.p3 && bp3Var.getMessagesController().W1) {
            if (ap3Var.s == 0 && bp3Var.F3()) {
                this.q3 = true;
                ((ug6) getLayoutManager()).g1(1, (int) bp3Var.R);
                this.q3 = false;
            }
            this.p3 = false;
        }
        super.onMeasure(i, i2);
        if (!bp3Var.q2 && M2 != 0 && (ap3VarArr = bp3Var.i0) != null && ap3VarArr.length > 1 && !bp3Var.r3 && (animatorSet = bp3Var.l3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        co9 co9Var;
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
            bp3 bp3Var = this.F3;
            if (!bp3Var.g1 && !bp3Var.H) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                ap3 ap3Var = this.r3;
                if (action == 1 || action == 3) {
                    e66 e66Var = ap3Var.e;
                    if (e66Var.H != 0) {
                        zo3 zo3Var = ap3Var.f;
                        if (zo3Var.f) {
                            zo3Var.g = true;
                            if (e66Var.i(null, 4) != 0 && (co9Var = ap3Var.f.e) != null) {
                                View view = co9Var.a;
                                if (view instanceof yk3) {
                                    yk3 yk3Var = (yk3) view;
                                    long dialogId = yk3Var.getDialogId();
                                    if (gl3.C(dialogId)) {
                                        J1(false, yk3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) bp3Var.getMessagesController().W.f(dialogId);
                                        if (dialog != null) {
                                            if (!dg2.Y(bp3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                i = ((e) bp3Var).currentAccount;
                                                if (hwa.m(i) != 1) {
                                                    i2 = ((e) bp3Var).currentAccount;
                                                    if (hwa.m(i2) != 3) {
                                                        i3 = ((e) bp3Var).currentAccount;
                                                        if (hwa.m(i3) != 0) {
                                                            i4 = ((e) bp3Var).currentAccount;
                                                            if (hwa.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                bp3Var.S4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            bp3Var.T2 = !bp3Var.P3(dialog);
                                                            bp3Var.S4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!bp3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        t38.n(ztc.w0).T(dialogId, 3, 0L);
                                                        if (d51.a(bp3Var)) {
                                                            d51.z(bp3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) bp3Var).currentAccount;
                                                        bp3Var.U2 = !ep7.s1(i5).p2(dialogId, 0L, null);
                                                        if (bp3Var.U2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        bp3Var.V2 = i6;
                                                        bp3Var.S4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    bp3Var.S2 = i7;
                                                    bp3Var.S4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                bp3Var.S4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (ap3Var.s == 0 && ((action == 1 || action == 3) && ap3Var.w == 2 && bp3Var.F3() && ((ug6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    yk3 u3 = bp3.u3(ap3Var);
                    if (u3 != null) {
                        if (hwa.l1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (cm.M(f) * 0.85f);
                        int measuredHeight = u3.getMeasuredHeight() + (u3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - bp3Var.i3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (ap3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    bp3Var.j2 = true;
                                    C0(0, u3.getTop() - paddingTop, i83.h);
                                }
                                if (!bp3Var.k3) {
                                    bp3Var.k3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    fn3 fn3Var = ap3Var.n;
                                    if (fn3Var != null) {
                                        fn3Var.a(true);
                                    }
                                }
                                u3.g0();
                                ap3Var.w = (byte) 1;
                                if (cm.D1()) {
                                    cm.j2(on6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            bp3Var.j2 = true;
                            C0(0, measuredHeight, i83.h);
                            i8 = 2;
                            ap3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new h12(this, (byte) 20));
                            ofFloat.setDuration(Math.max(100L, cyb.x(getViewOffset(), cm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(i83.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new bk2(this, (byte) 13));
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
        if (this.q3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setAdapter(gn9 gn9Var) {
        super.setAdapter(gn9Var);
        this.p3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.t3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        bp3.L4 = f;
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
