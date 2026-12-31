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
public final class yja extends lla {
    public float u3;
    public float v3;
    public final vja w3;
    public final wja x3;
    public final tla y3;

    public yja(tla tlaVar, Context context, wue wueVar, vja vjaVar, wja wjaVar) {
        super(context, wueVar);
        this.y3 = tlaVar;
        this.w3 = vjaVar;
        this.x3 = wjaVar;
    }

    @Override
    public final void I1(wla wlaVar) {
        float f;
        int messageId = wlaVar.getMessageId();
        vja vjaVar = this.w3;
        if (messageId == vjaVar.K && wlaVar.c.A()) {
            if (!vjaVar.L) {
                vjaVar.M = 0.0f;
                vjaVar.L = true;
            }
            float f2 = vjaVar.M;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            wlaVar.setHighlightProgress(f);
            return;
        }
        wlaVar.setHighlightProgress(0.0f);
    }

    public final View L1() {
        try {
            for (ViewParent parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer d1(int i) {
        vb9 adapter = getAdapter();
        mka mkaVar = this.y3.J;
        if (adapter == mkaVar && mkaVar.e > 0 && i == mkaVar.d.size() - 1) {
            return 0;
        }
        return super.d1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        vb9 adapter = getAdapter();
        tla tlaVar = this.y3;
        e eVar = tlaVar.k1;
        lka lkaVar = tlaVar.T;
        vja vjaVar = this.w3;
        if (adapter == lkaVar && getChildCount() > 0) {
            int i2 = wka.T;
            float d = vjaVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > pm.M(60.0f)) {
                boolean z = true;
                if (this.n3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.n3 = textPaint;
                    textPaint.setTextSize(pm.M(14.0f));
                }
                this.n3.setColor(ave.u0(ave.t6, this.r2));
                int measuredWidth = getMeasuredWidth() - pm.M(60.0f);
                StaticLayout staticLayout = this.o3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !gd2.V(eVar.getMessagesController().O0(Long.valueOf(-tlaVar.c1)))) ? false : false;
                    if (tlaVar.o0()) {
                        if (z) {
                            i = 2131746164;
                        } else {
                            i = 2131746160;
                        }
                    } else {
                        i = 2131746159;
                    }
                    this.o3 = new StaticLayout(rf6.M0(i, null), this.n3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.p3 = 0.0f;
                    this.q3 = measuredWidth;
                    for (int i3 = 0; i3 < this.o3.getLineCount(); i3++) {
                        this.p3 = Math.max(this.p3, this.o3.getLineWidth(i3));
                        this.q3 = Math.min(this.q3, this.o3.getLineLeft(i3));
                    }
                }
                canvas.save();
                loa.r(this.o3.getHeight() + pm.M(64.0f), 2.0f, d, ((getWidth() - this.p3) / 2.0f) - this.q3, canvas);
                this.o3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (vjaVar.L) {
            float f = vjaVar.M + 0.010666667f;
            vjaVar.M = f;
            if (f >= 1.0f) {
                vjaVar.M = 0.0f;
                vjaVar.L = false;
                vjaVar.K = 0;
            }
            invalidate();
        }
        mo6 mo6Var = this.r3;
        if (mo6Var == null) {
            int currentAccount = eVar.getCurrentAccount();
            mo6[] mo6VarArr = mo6.n;
            if (mo6VarArr[currentAccount] == null) {
                mo6VarArr[currentAccount] = new mo6(currentAccount, (byte) 2);
            }
            mo6Var = mo6VarArr[currentAccount];
            this.r3 = mo6Var;
        }
        mo6Var.f(this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.y3.k1;
        if (eVar != null && eVar.isInPreviewMode()) {
            this.u3 = motionEvent.getY();
            if (motionEvent.getAction() == 1) {
                eVar.finishPreviewFragment();
                return true;
            }
            if (motionEvent.getAction() == 2) {
                float f = this.v3 - this.u3;
                eVar.movePreviewFragment(f);
                if (f < 0.0f) {
                    this.v3 = this.u3;
                }
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final SparseArray getMessageAlphaEnter() {
        return this.y3.F1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        vja vjaVar = this.w3;
        this.y3.A(vjaVar, vjaVar.h, this.x3);
        if (vjaVar.y == 0) {
            PhotoViewer.q0().s();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        bb5 bb5Var;
        int measuredWidth = getMeasuredWidth();
        vja vjaVar = this.w3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (bb5Var = vjaVar.O) != null) {
            bb5Var.c();
        }
        tla.L1(vjaVar, View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yja.performAccessibilityAction(int, android.os.Bundle):boolean");
    }

    @Override
    public final void q0(int i) {
        e eVar;
        boolean z = this.M1;
        tla tlaVar = this.y3;
        if (z && tlaVar.getSelectedTab() == 11 && (eVar = tlaVar.k1) != null) {
            pm.x1(eVar.getParentActivity().getCurrentFocus());
        }
        tlaVar.C();
        vb9 adapter = getAdapter();
        ela elaVar = tlaVar.y;
        if (adapter == elaVar) {
            ArrayList arrayList = elaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof hc2) {
                    arrayList.add(((hc2) childAt).getMessageObject());
                }
            }
            gg7.w1(elaVar.d).i(arrayList, elaVar.s.c1);
        }
    }
}
