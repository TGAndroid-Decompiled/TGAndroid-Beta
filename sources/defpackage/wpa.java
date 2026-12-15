package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class wpa extends jsa {
    public final tsa A3;
    public float w3;
    public float x3;
    public final tpa y3;
    public final upa z3;

    public wpa(tsa tsaVar, Context context, cyb cybVar, tpa tpaVar, upa upaVar) {
        super(context, cybVar);
        this.A3 = tsaVar;
        this.y3 = tpaVar;
        this.z3 = upaVar;
    }

    @Override
    public final void G1(wsa wsaVar) {
        float f;
        int messageId = wsaVar.getMessageId();
        tpa tpaVar = this.y3;
        if (messageId == tpaVar.J && wsaVar.c.B()) {
            if (!tpaVar.K) {
                tpaVar.L = 0.0f;
                tpaVar.K = true;
            }
            float f2 = tpaVar.L;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            wsaVar.setHighlightProgress(f);
            return;
        }
        wsaVar.setHighlightProgress(0.0f);
    }

    @Override
    public final boolean H1() {
        return this.A3.r1;
    }

    @Override
    public final boolean I1() {
        return tsa.m0(this.A3.s1);
    }

    @Override
    public final boolean J1() {
        if (this == this.y3.h) {
            return true;
        }
        return false;
    }

    public final View K1() {
        try {
            for (ViewParent parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            cg4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer c1(int i) {
        lg9 adapter = getAdapter();
        era eraVar = this.A3.T;
        if (adapter == eraVar && eraVar.e > 0 && i == eraVar.d.size() - 1) {
            return 0;
        }
        return super.c1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        int i;
        int i2;
        View childAt2;
        lg9 adapter = getAdapter();
        tsa tsaVar = this.A3;
        e eVar = tsaVar.y1;
        bra braVar = tsaVar.f0;
        mpa mpaVar = tsaVar.h0;
        tpa tpaVar = this.y3;
        if ((adapter == mpaVar || getAdapter() == braVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.T(childAt) == 0) {
            int top = childAt.getTop();
            if (tsaVar.r1) {
                int i3 = tsaVar.s1;
                if (getAdapter() == braVar) {
                    i2 = 8;
                } else {
                    i2 = 9;
                }
                if (i3 == i2 && tpaVar.n.getChildCount() > 0 && (childAt2 = tpaVar.n.getChildAt(0)) != null) {
                    tpaVar.n.getClass();
                    if (RecyclerView.T(childAt2) == 0) {
                        top = bm.X1(tsaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != braVar && getMeasuredWidth() > bm.M(60.0f)) {
                boolean z = true;
                if (this.p3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.p3 = textPaint;
                    textPaint.setTextSize(bm.M(14.0f));
                }
                this.p3.setColor(gyb.u0(gyb.t6, this.o2));
                int measuredWidth = getMeasuredWidth() - bm.M(60.0f);
                StaticLayout staticLayout = this.q3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !bf2.V(eVar.getMessagesController().M0(Long.valueOf(-tsaVar.m1)))) ? false : false;
                    if (tsaVar.n0()) {
                        if (z) {
                            i = 2131746275;
                        } else {
                            i = 2131746271;
                        }
                    } else {
                        i = 2131746270;
                    }
                    this.q3 = new StaticLayout(ki6.M0(i, null), this.p3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.r3 = 0.0f;
                    this.s3 = measuredWidth;
                    for (int i4 = 0; i4 < this.q3.getLineCount(); i4++) {
                        this.r3 = Math.max(this.r3, this.q3.getLineWidth(i4));
                        this.s3 = Math.min(this.s3, this.q3.getLineLeft(i4));
                    }
                }
                canvas.save();
                ss9.m(this.q3.getHeight() + bm.M(64.0f), 2.0f, top, ((getWidth() - this.r3) / 2.0f) - this.s3, canvas);
                this.q3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (tpaVar.K) {
            float f = tpaVar.L + 0.010666667f;
            tpaVar.L = f;
            if (f >= 1.0f) {
                tpaVar.L = 0.0f;
                tpaVar.K = false;
                tpaVar.J = 0;
            }
            invalidate();
        }
        slc slcVar = this.t3;
        if (slcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            slc[] slcVarArr = slc.f;
            if (slcVarArr[currentAccount] == null) {
                slcVarArr[currentAccount] = new slc(currentAccount);
            }
            slcVar = slcVarArr[currentAccount];
            this.t3 = slcVar;
        }
        slcVar.a(this);
        if (!tsaVar.r1) {
            tsaVar.s1 = -1;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.A3.y1;
        if (eVar != null && eVar.isInPreviewMode()) {
            this.w3 = motionEvent.getY();
            if (motionEvent.getAction() == 1) {
                eVar.finishPreviewFragment();
                return true;
            }
            if (motionEvent.getAction() == 2) {
                float f = this.x3 - this.w3;
                eVar.movePreviewFragment(f);
                if (f < 0.0f) {
                    this.x3 = this.w3;
                }
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int getAnimateToColumnsCount() {
        return this.A3.t1;
    }

    @Override
    public final float getChangeColumnsProgress() {
        return this.A3.q1;
    }

    @Override
    public final int getColumnsCount() {
        tsa tsaVar = this.A3;
        boolean m0 = tsa.m0(tsaVar.s1);
        int[] iArr = tsaVar.p1;
        if (m0) {
            return iArr[1];
        }
        return iArr[0];
    }

    @Override
    public final SparseArray getMessageAlphaEnter() {
        return this.A3.U1;
    }

    @Override
    public final of9 getMovingAdapter() {
        tsa tsaVar = this.A3;
        if (tsa.m0(tsaVar.s1)) {
            return tsaVar.A1(tsaVar.s1);
        }
        return tsaVar.K;
    }

    @Override
    public final of9 getSupportingAdapter() {
        tsa tsaVar = this.A3;
        if (tsa.m0(tsaVar.s1)) {
            return tsaVar.B1(tsaVar.s1);
        }
        return tsaVar.L;
    }

    @Override
    public final mra getSupportingListView() {
        return this.y3.n;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        tpa tpaVar = this.y3;
        this.A3.A(tpaVar, tpaVar.h, this.z3);
        if (tpaVar.F == 0) {
            PhotoViewer.r0().r();
        }
    }

    @Override
    public final void p0(int i) {
        e eVar;
        boolean z = this.J1;
        tsa tsaVar = this.A3;
        if (z && tsaVar.getSelectedTab() == 11 && (eVar = tsaVar.y1) != null) {
            bm.w1(eVar.getParentActivity().getCurrentFocus());
        }
        tsaVar.D();
        lg9 adapter = getAdapter();
        csa csaVar = tsaVar.Q;
        if (adapter == csaVar) {
            ArrayList arrayList = csaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof yd2) {
                    arrayList.add(((yd2) childAt).getMessageObject());
                }
            }
            oj7.s1(csaVar.d).i(arrayList, csaVar.s.m1);
        }
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wpa.performAccessibilityAction(int, android.os.Bundle):boolean");
    }
}
