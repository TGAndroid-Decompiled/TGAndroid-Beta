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
public final class zla extends koa {
    public float v3;
    public float w3;
    public final wla x3;
    public final xla y3;
    public final uoa z3;

    public zla(uoa uoaVar, Context context, stb stbVar, wla wlaVar, xla xlaVar) {
        super(context, stbVar);
        this.z3 = uoaVar;
        this.x3 = wlaVar;
        this.y3 = xlaVar;
    }

    @Override
    public final void G1(yoa yoaVar) {
        float f;
        int messageId = yoaVar.getMessageId();
        wla wlaVar = this.x3;
        if (messageId == wlaVar.J && yoaVar.c.B()) {
            if (!wlaVar.K) {
                wlaVar.L = 0.0f;
                wlaVar.K = true;
            }
            float f2 = wlaVar.L;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            yoaVar.setHighlightProgress(f);
            return;
        }
        yoaVar.setHighlightProgress(0.0f);
    }

    @Override
    public final boolean H1() {
        return this.z3.r1;
    }

    @Override
    public final boolean I1() {
        return uoa.m0(this.z3.s1);
    }

    @Override
    public final boolean J1() {
        if (this == this.x3.h) {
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
            ve4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer a1(int i) {
        sc9 adapter = getAdapter();
        gna gnaVar = this.z3.T;
        if (adapter == gnaVar && gnaVar.e > 0 && i == gnaVar.d.size() - 1) {
            return 0;
        }
        return super.a1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        int i;
        int i2;
        View childAt2;
        sc9 adapter = getAdapter();
        uoa uoaVar = this.z3;
        e eVar = uoaVar.y1;
        ena enaVar = uoaVar.f0;
        qla qlaVar = uoaVar.h0;
        wla wlaVar = this.x3;
        if ((adapter == qlaVar || getAdapter() == enaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (uoaVar.r1) {
                int i3 = uoaVar.s1;
                if (getAdapter() == enaVar) {
                    i2 = 8;
                } else {
                    i2 = 9;
                }
                if (i3 == i2 && wlaVar.n.getChildCount() > 0 && (childAt2 = wlaVar.n.getChildAt(0)) != null) {
                    wlaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = pl.W1(uoaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != enaVar && getMeasuredWidth() > pl.M(60.0f)) {
                boolean z = true;
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(pl.M(14.0f));
                    this.o3.setColor(wtb.v0(wtb.z6, this.o2));
                }
                int measuredWidth = getMeasuredWidth() - pl.M(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !oe2.V(eVar.getMessagesController().M0(Long.valueOf(-uoaVar.m1)))) ? false : false;
                    if (uoaVar.n0()) {
                        if (z) {
                            i = 2131746347;
                        } else {
                            i = 2131746343;
                        }
                    } else {
                        i = 2131746342;
                    }
                    this.p3 = new StaticLayout(qf6.M0(i, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i4 = 0; i4 < this.p3.getLineCount(); i4++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i4));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i4));
                    }
                }
                canvas.save();
                ep9.m(this.p3.getHeight() + pl.M(64.0f), 2.0f, top, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
                this.p3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (wlaVar.K) {
            float f = wlaVar.L + 0.010666667f;
            wlaVar.L = f;
            if (f >= 1.0f) {
                wlaVar.L = 0.0f;
                wlaVar.K = false;
                wlaVar.J = 0;
            }
            invalidate();
        }
        ihc ihcVar = this.s3;
        if (ihcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            ihc[] ihcVarArr = ihc.f;
            if (ihcVarArr[currentAccount] == null) {
                ihcVarArr[currentAccount] = new ihc(currentAccount);
            }
            ihcVar = ihcVarArr[currentAccount];
            this.s3 = ihcVar;
        }
        ihcVar.a(this);
        if (!uoaVar.r1) {
            uoaVar.s1 = -1;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.z3.y1;
        if (eVar != null && eVar.isInPreviewMode()) {
            this.v3 = motionEvent.getY();
            if (motionEvent.getAction() == 1) {
                eVar.finishPreviewFragment();
                return true;
            }
            if (motionEvent.getAction() == 2) {
                float f = this.w3 - this.v3;
                eVar.movePreviewFragment(f);
                if (f < 0.0f) {
                    this.w3 = this.v3;
                }
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int getAnimateToColumnsCount() {
        return this.z3.t1;
    }

    @Override
    public final float getChangeColumnsProgress() {
        return this.z3.q1;
    }

    @Override
    public final int getColumnsCount() {
        uoa uoaVar = this.z3;
        boolean m0 = uoa.m0(uoaVar.s1);
        int[] iArr = uoaVar.p1;
        if (m0) {
            return iArr[1];
        }
        return iArr[0];
    }

    @Override
    public final SparseArray getMessageAlphaEnter() {
        return this.z3.U1;
    }

    @Override
    public final ub9 getMovingAdapter() {
        uoa uoaVar = this.z3;
        if (uoa.m0(uoaVar.s1)) {
            return uoaVar.A1(uoaVar.s1);
        }
        return uoaVar.K;
    }

    @Override
    public final ub9 getSupportingAdapter() {
        uoa uoaVar = this.z3;
        if (uoa.m0(uoaVar.s1)) {
            return uoaVar.B1(uoaVar.s1);
        }
        return uoaVar.L;
    }

    @Override
    public final ona getSupportingListView() {
        return this.x3.n;
    }

    @Override
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        uoa uoaVar = this.z3;
        if (z && uoaVar.getSelectedTab() == 11 && (eVar = uoaVar.y1) != null) {
            pl.v1(eVar.getParentActivity().getCurrentFocus());
        }
        uoaVar.D();
        sc9 adapter = getAdapter();
        coa coaVar = uoaVar.Q;
        if (adapter == coaVar) {
            ArrayList arrayList = coaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof md2) {
                    arrayList.add(((md2) childAt).getMessageObject());
                }
            }
            ah7.s1(coaVar.d).i(arrayList, coaVar.s.m1);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        wla wlaVar = this.x3;
        this.z3.A(wlaVar, wlaVar.h, this.y3);
        if (wlaVar.F == 0) {
            PhotoViewer.r0().r();
        }
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zla.performAccessibilityAction(int, android.os.Bundle):boolean");
    }
}
