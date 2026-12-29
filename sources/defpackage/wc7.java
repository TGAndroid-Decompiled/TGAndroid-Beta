package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.text.style.URLSpan;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
public final class wc7 extends FrameLayout {
    public static final int h0 = 0;
    public final a8 H;
    public final bd7 I;
    public final FrameLayout J;
    public final bd7 K;
    public final bd7 L;
    public final int M;
    public final d57 N;
    public boolean O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public AnimatorSet T;
    public final Rect U;
    public int V;
    public float W;
    public final int a;
    public int a0;
    public final qa1 b;
    public boolean b0;
    public final jc7 c;
    public boolean c0;
    public final jke d;
    public int d0;
    public final rc7 e;
    public int e0;
    public final ov f;
    public boolean f0;
    public final cd7 g0;
    public final tc7 h;
    public final vs n;
    public fc7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final qc7 w;
    public final qc7 x;
    public final a8 y;

    public wc7(defpackage.cd7 r34, android.content.Context r35, int r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc7.<init>(cd7, android.content.Context, int):void");
    }

    public final dc7 a(dc7 dc7Var) {
        xb7 xb7Var;
        hc7 hc7Var = this.g0.d;
        fc7 fc7Var = hc7Var.a;
        if (fc7Var != null) {
            LongSparseArray longSparseArray = fc7Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (xb7Var = (xb7) hc7Var.a.d.valueAt(0)) != null) {
                if (xb7Var.i) {
                    if (dc7Var != null) {
                        return dc7Var;
                    }
                    pv1 pv1Var = hc7Var.d;
                    if (pv1Var != null) {
                        return pv1Var.a;
                    }
                }
                return xb7Var.h;
            }
            return (dc7) hc7Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        dc7 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                ov ovVar = this.f;
                if (i >= ovVar.getChildCount()) {
                    break;
                }
                childAt = ovVar.getChildAt(i);
                er5 er5Var = (er5) childAt;
                if (er5Var.getMessageObject() == null || (er5Var.getMessageObject() != a && er5Var.getMessageObject().j1() != a.j1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final xb7 c(dc7 dc7Var) {
        if (dc7Var.h1() != 0) {
            xb7 xb7Var = (xb7) this.r.d.get(dc7Var.h1());
            if (xb7Var == null || (xb7Var.d.size() > 1 && xb7Var.e(dc7Var) != null)) {
                return xb7Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(pd2 pd2Var) {
        dc7 a;
        if (pd2Var != null && pd2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (pd2Var.getMessageObject() == a || pd2Var.getMessageObject().j1() == a.j1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        qa1 qa1Var = this.b;
        jc7 jc7Var = this.c;
        if (z) {
            jc7Var.setTranslationY(0.0f);
            qa1Var.invalidateOutline();
            qa1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            jc7Var.setTranslationY(i);
            qa1Var.invalidateOutline();
            qa1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + qa1Var.getMeasuredHeight()) - nm.M(2.0f));
        }
        float x = qa1Var.getX();
        jke jkeVar = this.d;
        jkeVar.setTranslationX(x);
        jkeVar.setTranslationY(qa1Var.getY());
    }

    public final void f() {
        cd7 cd7Var = this.g0;
        new v41(cd7Var, cd7Var.J).I(2131624012, fj6.M0(2131745968, null), fj6.M0(2131745967, null)).j();
    }

    public final void g(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        int i2;
        float f3;
        int i3;
        float f4;
        float f5;
        float f6;
        int i4 = 0;
        if (this.g0.b) {
            z = false;
        }
        if (!z2 || this.S != z) {
            this.S = z;
            AnimatorSet animatorSet = this.T;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.T = null;
            }
            a8 a8Var = this.H;
            a8 a8Var2 = this.y;
            qc7 qc7Var = this.x;
            qc7 qc7Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.T = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (qc7Var2 != null) {
                    qc7Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(qc7Var2, property, f6));
                }
                if (qc7Var != null) {
                    qc7Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(qc7Var, property, f5));
                }
                if (a8Var2 != null) {
                    a8Var2.setVisibility(0);
                    if (!z) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(a8Var2, property, f4));
                }
                if (a8Var != null) {
                    a8Var.setVisibility(0);
                    if (z) {
                        f7 = 1.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(a8Var, property, f7));
                }
                this.T.playTogether(arrayList);
                this.T.setDuration(360L);
                this.T.setInterpolator(i63.h);
                this.T.addListener(new wl4(this, z, (byte) 13));
                this.T.start();
                return;
            }
            if (qc7Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                qc7Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                qc7Var2.setVisibility(i3);
            }
            if (qc7Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                qc7Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                qc7Var.setVisibility(i2);
            }
            if (a8Var2 != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                a8Var2.setAlpha(f);
                if (!z) {
                    i = 0;
                } else {
                    i = 4;
                }
                a8Var2.setVisibility(i);
            }
            if (a8Var != null) {
                if (z) {
                    f7 = 1.0f;
                }
                a8Var.setAlpha(f7);
                if (!z) {
                    i4 = 4;
                }
                a8Var.setVisibility(i4);
            }
        }
    }

    public final void h(pd2 pd2Var) {
        URLSpan uRLSpan;
        d5d d5dVar;
        if (this.a == 2) {
            hc7 hc7Var = this.g0.d;
            if (!hc7Var.n && (uRLSpan = hc7Var.w) != null && (d5dVar = hc7Var.v) != null && !(d5dVar instanceof j5d)) {
                pd2Var.I3(uRLSpan);
                return;
            }
        }
        pd2Var.I3(null);
    }

    public final void i() {
        int i;
        int i2;
        cd7 cd7Var = this.g0;
        hc7 hc7Var = cd7Var.d;
        tc7 tc7Var = this.h;
        if (tc7Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            dc7 dc7Var = (dc7) this.r.f.get(i3);
            dc7Var.M1 = true;
            dc7Var.i2 = cd7Var.a;
            boolean z = hc7Var.k;
            TLRPC.Message message = dc7Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                dc7Var.h2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                dc7Var.h2 = true;
            }
            if (this.a == 2) {
                d5d d5dVar = hc7Var.v;
                if (d5dVar != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != d5dVar) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = dc7Var.k.media;
                        messageMedia2.webpage = hc7Var.v;
                        boolean z2 = hc7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        dc7Var.y = null;
                        dc7Var.p0();
                        dc7Var.p0 = null;
                        dc7Var.q0 = null;
                        dc7Var.n0 = null;
                        dc7Var.o0 = null;
                        dc7Var.s0(true);
                        dc7Var.L(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (hc7Var.l) {
                dc7Var.z = null;
            } else {
                dc7Var.l0();
            }
            if (dc7Var.g4()) {
                gc7 gc7Var = (gc7) dc7Var.k.media;
                jmc jmcVar = gc7Var.results;
                if (hc7Var.l) {
                    i2 = 0;
                } else {
                    i2 = gc7Var.a;
                }
                jmcVar.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((hmc) this.r.h.get(i4)).chosen = !hc7Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            tc7Var.U((xb7) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        cd7 cd7Var = this.g0;
        boolean z = cd7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ov ovVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = ovVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < ovVar.getChildCount(); i4++) {
                View childAt = ovVar.getChildAt(i4);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            fc7 fc7Var = this.r;
            if (fc7Var != null && i3 != 0 && i3 <= fc7Var.f.size()) {
                int d = h50.d(4.0f, measuredHeight, 0);
                this.V = d;
                int measuredHeight2 = (ovVar.getMeasuredHeight() - this.V) + d;
                int i5 = nm.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = nm.n;
                }
                this.V = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.d0) - nm.M(8.0f))), this.V);
            } else {
                this.V = 0;
            }
            float x = oq1.x(getMeasuredHeight() - nm.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - nm.M(8.0f)), 2.0f, nm.M(8.0f)) - this.V;
            this.W = x;
            if (x > nm.M(8.0f)) {
                this.W = nm.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.W = 0.0f;
            this.V = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(nm.M(8.0f) + ovVar.getMeasuredWidth());
        }
        if (!this.O) {
            if (this.V == i && this.W == f) {
                return;
            }
            ValueAnimator valueAnimator = cd7Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            cd7Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    wc7 wc7Var = wc7.this;
                    int i6 = (int) ((wc7Var.V * floatValue) + (i * f2));
                    wc7Var.a0 = i6;
                    wc7Var.e((wc7Var.W * floatValue) + (f * f2), i6);
                }
            });
            cd7Var.h.setDuration(250L);
            cd7Var.h.setInterpolator(rc2.V);
            cd7Var.h.addListener(new ui4(this, (byte) 28));
            nm.i3(cd7Var.H, 50L);
            this.a0 = i;
            e(f, i);
            return;
        }
        float f2 = this.W;
        int i6 = this.V;
        this.a0 = i6;
        e(f2, i6);
    }

    public final void k() {
        dc7 dc7Var;
        dc7 dc7Var2;
        cd7 cd7Var = this.g0;
        hc7 hc7Var = cd7Var.d;
        if (this.a == 0) {
            rc7 rc7Var = this.e;
            if (rc7Var.v - rc7Var.u <= mk7.w1(cd7Var.x).r4.f2.f()) {
                fke fkeVar = rc7Var.W;
                if (fkeVar != null) {
                    dc7Var = ((pd2) fkeVar).getMessageObject();
                } else {
                    dc7Var = null;
                }
                dc7 a = a(dc7Var);
                if (hc7Var.d != null && rc7Var.w()) {
                    hc7Var.e = rc7Var.u;
                    hc7Var.f = rc7Var.v;
                    if (a != null) {
                        pv1 pv1Var = hc7Var.d;
                        if (pv1Var.m || (dc7Var2 = pv1Var.a) == null || dc7Var2.j1() != a.j1()) {
                            hc7Var.d = pv1.b(hc7Var.e, hc7Var.f, a);
                            cd7Var.b();
                        }
                    }
                }
                rc7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        cd7 cd7Var = this.g0;
        k2d k2dVar = cd7Var.n;
        hc7 hc7Var = cd7Var.d;
        bxb bxbVar = cd7Var.r;
        jc7 jc7Var = this.c;
        int i = this.a;
        if (i == 1) {
            fc7 fc7Var = hc7Var.b;
            if (fc7Var == null) {
                size = 0;
            } else {
                size = fc7Var.g.size();
            }
            jc7Var.b(fj6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!hc7Var.h) {
                if (hc7Var.m) {
                    if (k2dVar != null) {
                        M0 = fj6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, jx2.m(0, k2dVar.first_name, k2dVar.last_name));
                    } else if (qe2.T(bxbVar) && !bxbVar.megagroup) {
                        M0 = fj6.M0(2131750496, null);
                    } else {
                        M0 = fj6.M0(2131750495, null);
                    }
                } else if (k2dVar != null) {
                    M0 = fj6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, jx2.m(0, k2dVar.first_name, k2dVar.last_name));
                } else if (qe2.T(bxbVar) && !bxbVar.megagroup) {
                    M0 = fj6.M0(2131750499, null);
                } else {
                    M0 = fj6.M0(2131750498, null);
                }
            } else if (!hc7Var.k) {
                if (k2dVar != null) {
                    M0 = fj6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, jx2.m(0, k2dVar.first_name, k2dVar.last_name));
                } else if (qe2.T(bxbVar) && !bxbVar.megagroup) {
                    M0 = fj6.M0(2131750496, null);
                } else {
                    M0 = fj6.M0(2131750495, null);
                }
            } else if (k2dVar != null) {
                M0 = fj6.a0("ForwardPreviewSendersNameHidden", null, 2131750500, jx2.m(0, k2dVar.first_name, k2dVar.last_name));
            } else if (qe2.T(bxbVar) && !bxbVar.megagroup) {
                M0 = fj6.M0(2131750499, null);
            } else {
                M0 = fj6.M0(2131750498, null);
            }
            jc7Var.a(M0, z);
        } else if (i == 0) {
            if (hc7Var.d != null && hc7Var.a.j) {
                jc7Var.b(fj6.M0(2131746413, null), z);
                jc7Var.a(fj6.M0(2131746412, null), z);
                return;
            }
            jc7Var.b(fj6.M0(2131748151, null), z);
            if (hc7Var.a.j) {
                str = fj6.M0(2131748152, null);
            } else {
                str = "";
            }
            jc7Var.a(str, z);
        } else if (i == 2) {
            jc7Var.b(fj6.M0(2131748154, null), z);
            jc7Var.a(fj6.M0(2131748155, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            nm.e0(this.f, new mc7(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.f0 = true;
        this.O = true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j();
        this.O = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int size;
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2)) {
            z = true;
        } else {
            z = false;
        }
        cd7 cd7Var = this.g0;
        cd7Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = cd7Var.w;
        qa1 qa1Var = this.b;
        if (z2) {
            qa1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) qa1Var.getLayoutParams()).topMargin = nm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) qa1Var.getLayoutParams()).bottomMargin = nm.M(8.0f);
            qa1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(nm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) qa1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) qa1Var.getLayoutParams()).bottomMargin = 0;
            qa1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - nm.M(6.0f)) - this.d0;
            if (qa1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                qa1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            qa1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - qa1Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                dc7 dc7Var = (dc7) this.r.f.get(i4);
                if (cd7Var.w) {
                    size = qa1Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - nm.M(16.0f);
                }
                dc7Var.e2 = size;
                dc7Var.S1 = false;
                dc7Var.M1 = true;
                vs vsVar = this.n;
                if (vsVar != null) {
                    vsVar.f();
                }
            }
            this.O = true;
        }
        this.e0 = size2;
        super.onMeasure(i, i2);
    }
}
