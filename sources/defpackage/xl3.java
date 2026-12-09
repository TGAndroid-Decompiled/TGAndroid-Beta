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
public final class xl3 extends an0 implements xeb {
    public static final int D3 = 0;
    public yjc A3;
    public int B3;
    public final bm3 C3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public final am3 o3;
    public int p3;
    public float q3;
    public final Paint r3;
    public final RectF s3;
    public rk3 t3;
    public LongSparseArray u3;
    public Paint v3;
    public float w3;
    public float x3;
    public float y3;
    public boolean z3;

    public xl3(bm3 bm3Var, Context context, am3 am3Var) {
        super(context, null);
        this.C3 = bm3Var;
        this.m3 = true;
        this.r3 = new Paint();
        this.s3 = new RectF();
        this.x3 = 1.0f;
        this.o3 = am3Var;
        this.j3 = bm.M(200.0f);
    }

    @Override
    public final boolean D1() {
        return true;
    }

    @Override
    public final int G1() {
        return bm.M(48.0f);
    }

    public final void I1(defpackage.rk3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.I1(rk3, float, boolean):void");
    }

    public final void J1(boolean z, yh3 yh3Var) {
        bna.l1 = !bna.l1;
        SharedPreferences.Editor edit = xi7.e1().edit();
        edit.putBoolean("archiveHidden", bna.l1);
        edit.apply();
        bm3 bm3Var = this.C3;
        UndoView v3 = bm3Var.v3();
        if (bna.l1) {
            if (yh3Var != null) {
                bm3Var.g2 = true;
                bm3Var.d1 = true;
                int top = (yh3Var.getTop() - getPaddingTop()) + yh3Var.getMeasuredHeight();
                if (bm3Var.L && !bm3Var.F0.g()) {
                    bm3Var.S = true;
                    top += bm.M(81.0f);
                }
                A0(0, top, t63.g);
                if (z) {
                    bm3Var.f1 = true;
                } else {
                    K1();
                }
            }
            v3.l(0L, 6, null, null);
            return;
        }
        v3.l(0L, 7, null, null);
        K1();
        if (z && yh3Var != null) {
            yh3Var.b0();
            yh3Var.invalidate();
        }
    }

    @Override
    public final boolean K0(View view) {
        if ((view instanceof zk5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    public final void K1() {
        byte b;
        boolean z = false;
        if (bna.l1) {
            b = 2;
        } else {
            b = 0;
        }
        am3 am3Var = this.o3;
        am3Var.w = b;
        fk3 fk3Var = am3Var.n;
        if (fk3Var != null) {
            if (b != 0) {
                z = true;
            }
            fk3Var.X = z;
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(bm3.I4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.dispatchDraw(android.graphics.Canvas):void");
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
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof yh3) && ((yh3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return bm3.I4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        am3 am3Var = this.o3;
        if (am3Var.n != null && bm3.I4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            am3Var.n.c(canvas, true);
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
            bm3 bm3Var = this.C3;
            if (!bm3Var.d1 && !this.o3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) bm3Var).actionBar;
                    bm3Var.e1 = !aVar.C();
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
        am3[] am3VarArr;
        AnimatorSet animatorSet;
        am3 am3Var = this.o3;
        int K0 = am3Var.c.K0();
        float f2 = 0.0f;
        bm3 bm3Var = this.C3;
        if (K0 != -1 && am3Var.e.E == 0 && am3Var.c.y < 0 && am3Var.a.getScrollState() != 1) {
            ig9 L = am3Var.a.L(K0);
            if (L == null) {
                L = am3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (am3Var.s == 0 && bm3Var.x3() && am3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.n3 = true;
                am3Var.c.g1(K0, (int) ((top - this.p3) + bm3Var.A3 + 0.0f));
                this.n3 = false;
            }
        } else if (K0 == -1 && this.m3) {
            ck3 ck3Var = am3Var.c;
            if (am3Var.s == 0 && bm3Var.x3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            ck3Var.g1(i3, (int) bm3Var.O);
        }
        this.n3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) bm3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = bm.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (bm3Var.L && !bm3Var.P) {
            i5 += bm.M(81.0f);
        }
        if (!bm3Var.P) {
            i5 += bm.M(48.0f);
        }
        this.B3 = 0;
        float o3 = bm3Var.o3(false);
        em3 em3Var = bm3Var.L1;
        if (em3Var != null) {
            f = em3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = bm.M(50.0f);
        pl3 pl3Var = bm3Var.A0;
        if (pl3Var != null) {
            f2 = pl3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * o3);
        int i7 = i5 + i6;
        this.B3 += i6;
        em3 em3Var2 = bm3Var.L1;
        if (em3Var2 != null) {
            int c = (int) em3Var2.c(bm.U1(bm.M(14.0f), bm.M(7.0f), o3));
            i7 += c;
            this.B3 += c;
        }
        int M2 = i7 - bm.M(Math.max(o3, f) * 5.0f);
        this.B3 -= bm.M(Math.max(o3, f) * 5.0f);
        int E2 = bm3Var.E2();
        if (M2 != this.h3 || E2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, E2);
            boolean z = bm3Var.L;
            bo4 bo4Var = am3Var.x;
            if (z) {
                bo4Var.setPaddingTop(M2 - bm.M(81.0f));
            } else {
                bo4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof lm3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.n3 = false;
        if (this.m3 && bm3Var.getMessagesController().T1) {
            if (am3Var.s == 0 && bm3Var.x3()) {
                this.n3 = true;
                ((ra6) getLayoutManager()).g1(1, (int) bm3Var.O);
                this.n3 = false;
            }
            this.m3 = false;
        }
        super.onMeasure(i, i2);
        if (!bm3Var.n2 && M2 != 0 && (am3VarArr = bm3Var.f0) != null && am3VarArr.length > 1 && !bm3Var.o3 && (animatorSet = bm3Var.i3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ig9 ig9Var;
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
            bm3 bm3Var = this.C3;
            if (!bm3Var.d1 && !bm3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                am3 am3Var = this.o3;
                if (action == 1 || action == 3) {
                    c06 c06Var = am3Var.e;
                    if (c06Var.E != 0) {
                        zl3 zl3Var = am3Var.f;
                        if (zl3Var.f) {
                            zl3Var.g = true;
                            if (c06Var.i(null, 4) != 0 && (ig9Var = am3Var.f.e) != null) {
                                View view = ig9Var.a;
                                if (view instanceof yh3) {
                                    yh3 yh3Var = (yh3) view;
                                    long dialogId = yh3Var.getDialogId();
                                    if (gi3.C(dialogId)) {
                                        J1(false, yh3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) bm3Var.getMessagesController().T.f(dialogId);
                                        if (dialog != null) {
                                            if (!we2.Y(bm3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                i = ((e) bm3Var).currentAccount;
                                                if (bna.m(i) != 1) {
                                                    i2 = ((e) bm3Var).currentAccount;
                                                    if (bna.m(i2) != 3) {
                                                        i3 = ((e) bm3Var).currentAccount;
                                                        if (bna.m(i3) != 0) {
                                                            i4 = ((e) bm3Var).currentAccount;
                                                            if (bna.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                bm3Var.K4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            bm3Var.Q2 = !bm3Var.H3(dialog);
                                                            bm3Var.K4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!bm3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        cx7.n(njc.t0).T(dialogId, 3, 0L);
                                                        if (m41.a(bm3Var)) {
                                                            m41.z(bm3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) bm3Var).currentAccount;
                                                        bm3Var.R2 = !xi7.s1(i5).p2(dialogId, 0L, null);
                                                        if (bm3Var.R2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        bm3Var.S2 = i6;
                                                        bm3Var.K4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    bm3Var.P2 = i7;
                                                    bm3Var.K4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                bm3Var.K4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (am3Var.s == 0 && ((action == 1 || action == 3) && am3Var.w == 2 && bm3Var.x3() && ((ra6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    yh3 m3 = bm3.m3(am3Var);
                    if (m3 != null) {
                        if (bna.k1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (bm.M(f) * 0.85f);
                        int measuredHeight = m3.getMeasuredHeight() + (m3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - bm3Var.f3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (am3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    bm3Var.g2 = true;
                                    A0(0, m3.getTop() - paddingTop, t63.h);
                                }
                                if (!bm3Var.h3) {
                                    bm3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    fk3 fk3Var = am3Var.n;
                                    if (fk3Var != null) {
                                        fk3Var.a(true);
                                    }
                                }
                                m3.h0();
                                am3Var.w = (byte) 1;
                                if (bm.D1()) {
                                    bm.j2(kh6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            bm3Var.g2 = true;
                            A0(0, measuredHeight, t63.h);
                            i8 = 2;
                            am3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new eq1(this, (byte) 21));
                            ofFloat.setDuration(Math.max(100L, op9.x(getViewOffset(), bm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(t63.h);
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
    public void setAdapter(mf9 mf9Var) {
        super.setAdapter(mf9Var);
        this.m3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.q3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        bm3.I4 = f;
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
