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
public final class xia extends ila {
    public float v3;
    public float w3;
    public final uia x3;
    public final via y3;
    public final sla z3;

    public xia(sla slaVar, Context context, kqb kqbVar, uia uiaVar, via viaVar) {
        super(context, kqbVar);
        this.z3 = slaVar;
        this.x3 = uiaVar;
        this.y3 = viaVar;
    }

    @Override
    public final void C1(vla vlaVar) {
        float f;
        int messageId = vlaVar.getMessageId();
        uia uiaVar = this.x3;
        if (messageId == uiaVar.J && vlaVar.c.B()) {
            if (!uiaVar.K) {
                uiaVar.L = 0.0f;
                uiaVar.K = true;
            }
            float f2 = uiaVar.L;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            vlaVar.setHighlightProgress(f);
            return;
        }
        vlaVar.setHighlightProgress(0.0f);
    }

    @Override
    public final boolean D1() {
        return this.z3.r1;
    }

    @Override
    public final boolean E1() {
        return sla.j0(this.z3.s1);
    }

    @Override
    public final boolean F1() {
        if (this == this.x3.h) {
            return true;
        }
        return false;
    }

    public final View G1() {
        try {
            for (ViewParent parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            yc4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer Z0(int i) {
        r99 adapter = getAdapter();
        eka ekaVar = this.z3.T;
        if (adapter == ekaVar && ekaVar.e > 0 && i == ekaVar.d.size() - 1) {
            return 0;
        }
        return super.Z0(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        int i;
        int i2;
        View childAt2;
        r99 adapter = getAdapter();
        sla slaVar = this.z3;
        e eVar = slaVar.y1;
        cka ckaVar = slaVar.f0;
        nia niaVar = slaVar.h0;
        uia uiaVar = this.x3;
        if ((adapter == niaVar || getAdapter() == ckaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (slaVar.r1) {
                int i3 = slaVar.s1;
                if (getAdapter() == ckaVar) {
                    i2 = 8;
                } else {
                    i2 = 9;
                }
                if (i3 == i2 && uiaVar.n.getChildCount() > 0 && (childAt2 = uiaVar.n.getChildAt(0)) != null) {
                    uiaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = gl.V1(slaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != ckaVar && getMeasuredWidth() > gl.M(60.0f)) {
                boolean z = true;
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(gl.M(14.0f));
                    this.o3.setColor(pqb.v0(pqb.z6, this.o2));
                }
                int measuredWidth = getMeasuredWidth() - gl.M(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !fd2.V(eVar.getMessagesController().M0(Long.valueOf(-slaVar.m1)))) ? false : false;
                    if (slaVar.k0()) {
                        if (z) {
                            i = 2131746352;
                        } else {
                            i = 2131746348;
                        }
                    } else {
                        i = 2131746347;
                    }
                    this.p3 = new StaticLayout(sc6.M0(i, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i4 = 0; i4 < this.p3.getLineCount(); i4++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i4));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i4));
                    }
                }
                canvas.save();
                ck9.n(this.p3.getHeight() + gl.M(64.0f), 2.0f, top, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
                this.p3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (uiaVar.K) {
            float f = uiaVar.L + 0.010666667f;
            uiaVar.L = f;
            if (f >= 1.0f) {
                uiaVar.L = 0.0f;
                uiaVar.K = false;
                uiaVar.J = 0;
            }
            invalidate();
        }
        zdc zdcVar = this.s3;
        if (zdcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            zdc[] zdcVarArr = zdc.f;
            if (zdcVarArr[currentAccount] == null) {
                zdcVarArr[currentAccount] = new zdc(currentAccount);
            }
            zdcVar = zdcVarArr[currentAccount];
            this.s3 = zdcVar;
        }
        zdcVar.a(this);
        if (!slaVar.r1) {
            slaVar.s1 = -1;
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
        sla slaVar = this.z3;
        boolean j0 = sla.j0(slaVar.s1);
        int[] iArr = slaVar.p1;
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
    public final t89 getMovingAdapter() {
        sla slaVar = this.z3;
        if (sla.j0(slaVar.s1)) {
            return slaVar.v1(slaVar.s1);
        }
        return slaVar.K;
    }

    @Override
    public final t89 getSupportingAdapter() {
        sla slaVar = this.z3;
        if (sla.j0(slaVar.s1)) {
            return slaVar.w1(slaVar.s1);
        }
        return slaVar.L;
    }

    @Override
    public final mka getSupportingListView() {
        return this.x3.n;
    }

    @Override
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        sla slaVar = this.z3;
        if (z && slaVar.getSelectedTab() == 11 && (eVar = slaVar.y1) != null) {
            gl.u1(eVar.getParentActivity().getCurrentFocus());
        }
        slaVar.C();
        r99 adapter = getAdapter();
        bla blaVar = slaVar.Q;
        if (adapter == blaVar) {
            ArrayList arrayList = blaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof ec2) {
                    arrayList.add(((ec2) childAt).getMessageObject());
                }
            }
            ce7.s1(blaVar.d).i(arrayList, blaVar.s.m1);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        uia uiaVar = this.x3;
        this.z3.z(uiaVar, uiaVar.h, this.y3);
        if (uiaVar.F == 0) {
            PhotoViewer.q0().r();
        }
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xia.performAccessibilityAction(int, android.os.Bundle):boolean");
    }
}
