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
public final class xla extends joa {
    public float v3;
    public float w3;
    public final ula x3;
    public final vla y3;
    public final toa z3;

    public xla(toa toaVar, Context context, rtb rtbVar, ula ulaVar, vla vlaVar) {
        super(context, rtbVar);
        this.z3 = toaVar;
        this.x3 = ulaVar;
        this.y3 = vlaVar;
    }

    @Override
    public final void G1(xoa xoaVar) {
        float f;
        int messageId = xoaVar.getMessageId();
        ula ulaVar = this.x3;
        if (messageId == ulaVar.J && xoaVar.c.B()) {
            if (!ulaVar.K) {
                ulaVar.L = 0.0f;
                ulaVar.K = true;
            }
            float f2 = ulaVar.L;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            xoaVar.setHighlightProgress(f);
            return;
        }
        xoaVar.setHighlightProgress(0.0f);
    }

    @Override
    public final boolean H1() {
        return this.z3.r1;
    }

    @Override
    public final boolean I1() {
        return toa.j0(this.z3.s1);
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
            ue4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer a1(int i) {
        rc9 adapter = getAdapter();
        ena enaVar = this.z3.T;
        if (adapter == enaVar && enaVar.e > 0 && i == enaVar.d.size() - 1) {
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
        rc9 adapter = getAdapter();
        toa toaVar = this.z3;
        e eVar = toaVar.y1;
        cna cnaVar = toaVar.f0;
        ola olaVar = toaVar.h0;
        ula ulaVar = this.x3;
        if ((adapter == olaVar || getAdapter() == cnaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (toaVar.r1) {
                int i3 = toaVar.s1;
                if (getAdapter() == cnaVar) {
                    i2 = 8;
                } else {
                    i2 = 9;
                }
                if (i3 == i2 && ulaVar.n.getChildCount() > 0 && (childAt2 = ulaVar.n.getChildAt(0)) != null) {
                    ulaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = ol.V1(toaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != cnaVar && getMeasuredWidth() > ol.M(60.0f)) {
                boolean z = true;
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(ol.M(14.0f));
                    this.o3.setColor(wtb.v0(wtb.z6, this.o2));
                }
                int measuredWidth = getMeasuredWidth() - ol.M(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !ne2.V(eVar.getMessagesController().M0(Long.valueOf(-toaVar.m1)))) ? false : false;
                    if (toaVar.k0()) {
                        if (z) {
                            i = 2131746347;
                        } else {
                            i = 2131746343;
                        }
                    } else {
                        i = 2131746342;
                    }
                    this.p3 = new StaticLayout(of6.M0(i, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i4 = 0; i4 < this.p3.getLineCount(); i4++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i4));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i4));
                    }
                }
                canvas.save();
                cn9.n(this.p3.getHeight() + ol.M(64.0f), 2.0f, top, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
                this.p3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (ulaVar.K) {
            float f = ulaVar.L + 0.010666667f;
            ulaVar.L = f;
            if (f >= 1.0f) {
                ulaVar.L = 0.0f;
                ulaVar.K = false;
                ulaVar.J = 0;
            }
            invalidate();
        }
        hhc hhcVar = this.s3;
        if (hhcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            hhc[] hhcVarArr = hhc.f;
            if (hhcVarArr[currentAccount] == null) {
                hhcVarArr[currentAccount] = new hhc(currentAccount);
            }
            hhcVar = hhcVarArr[currentAccount];
            this.s3 = hhcVar;
        }
        hhcVar.a(this);
        if (!toaVar.r1) {
            toaVar.s1 = -1;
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
        toa toaVar = this.z3;
        boolean j0 = toa.j0(toaVar.s1);
        int[] iArr = toaVar.p1;
        if (j0) {
            return iArr[1];
        }
        return iArr[0];
    }

    @Override
    public final SparseArray getMessageAlphaEnter() {
        return this.z3.S1;
    }

    @Override
    public final tb9 getMovingAdapter() {
        toa toaVar = this.z3;
        if (toa.j0(toaVar.s1)) {
            return toaVar.v1(toaVar.s1);
        }
        return toaVar.K;
    }

    @Override
    public final tb9 getSupportingAdapter() {
        toa toaVar = this.z3;
        if (toa.j0(toaVar.s1)) {
            return toaVar.w1(toaVar.s1);
        }
        return toaVar.L;
    }

    @Override
    public final mna getSupportingListView() {
        return this.x3.n;
    }

    @Override
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        toa toaVar = this.z3;
        if (z && toaVar.getSelectedTab() == 11 && (eVar = toaVar.y1) != null) {
            ol.u1(eVar.getParentActivity().getCurrentFocus());
        }
        toaVar.C();
        rc9 adapter = getAdapter();
        boa boaVar = toaVar.Q;
        if (adapter == boaVar) {
            ArrayList arrayList = boaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof ld2) {
                    arrayList.add(((ld2) childAt).getMessageObject());
                }
            }
            yg7.s1(boaVar.d).i(arrayList, boaVar.s.m1);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ula ulaVar = this.x3;
        this.z3.z(ulaVar, ulaVar.h, this.y3);
        if (ulaVar.F == 0) {
            PhotoViewer.r0().r();
        }
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xla.performAccessibilityAction(int, android.os.Bundle):boolean");
    }
}
