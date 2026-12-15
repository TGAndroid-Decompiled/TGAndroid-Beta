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
public final class xb7 extends FrameLayout {
    public static final int e0 = 0;
    public final c8 E;
    public final cc7 F;
    public final FrameLayout G;
    public final cc7 H;
    public final cc7 I;
    public final int J;
    public final w37 K;
    public boolean L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public final Rect R;
    public int S;
    public float T;
    public int U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final ka1 b;
    public int b0;
    public final jb7 c;
    public boolean c0;
    public final swb d;
    public final dc7 d0;
    public final rb7 e;
    public final cv f;
    public final tb7 h;
    public final js n;
    public db7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final qb7 w;
    public final qb7 x;
    public final c8 y;

    public xb7(defpackage.dc7 r40, android.content.Context r41, int r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb7.<init>(dc7, android.content.Context, int):void");
    }

    public final bb7 a(bb7 bb7Var) {
        wa7 wa7Var;
        fb7 fb7Var = this.d0.d;
        db7 db7Var = fb7Var.a;
        if (db7Var != null) {
            LongSparseArray longSparseArray = db7Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (wa7Var = (wa7) fb7Var.a.d.valueAt(0)) != null) {
                if (wa7Var.i) {
                    if (bb7Var != null) {
                        return bb7Var;
                    }
                    vv1 vv1Var = fb7Var.d;
                    if (vv1Var != null) {
                        return vv1Var.a;
                    }
                }
                return wa7Var.h;
            }
            return (bb7) fb7Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        bb7 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                cv cvVar = this.f;
                if (i >= cvVar.getChildCount()) {
                    break;
                }
                childAt = cvVar.getChildAt(i);
                zq5 zq5Var = (zq5) childAt;
                if (zq5Var.getMessageObject() == null || (zq5Var.getMessageObject() != a && zq5Var.getMessageObject().f1() != a.f1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final wa7 c(bb7 bb7Var) {
        if (bb7Var.d1() != 0) {
            wa7 wa7Var = (wa7) this.r.d.get(bb7Var.d1());
            if (wa7Var == null || (wa7Var.d.size() > 1 && wa7Var.d(bb7Var) != null)) {
                return wa7Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(yd2 yd2Var) {
        bb7 a;
        if (yd2Var != null && yd2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (yd2Var.getMessageObject() == a || yd2Var.getMessageObject().f1() == a.f1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ka1 ka1Var = this.b;
        jb7 jb7Var = this.c;
        if (z) {
            jb7Var.setTranslationY(0.0f);
            ka1Var.invalidateOutline();
            ka1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            jb7Var.setTranslationY(i);
            ka1Var.invalidateOutline();
            ka1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ka1Var.getMeasuredHeight()) - bm.M(2.0f));
        }
        float x = ka1Var.getX();
        swb swbVar = this.d;
        swbVar.setTranslationX(x);
        swbVar.setTranslationY(ka1Var.getY());
    }

    public final void f() {
        dc7 dc7Var = this.d0;
        new m41(dc7Var, dc7Var.G).I(2131624012, ii6.M0(2131746079, null), ii6.M0(2131746078, null)).j();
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
        if (this.d0.b) {
            z = false;
        }
        if (!z2 || this.P != z) {
            this.P = z;
            AnimatorSet animatorSet = this.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.Q = null;
            }
            c8 c8Var = this.E;
            c8 c8Var2 = this.y;
            qb7 qb7Var = this.x;
            qb7 qb7Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.Q = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (qb7Var2 != null) {
                    qb7Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(qb7Var2, property, f6));
                }
                if (qb7Var != null) {
                    qb7Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(qb7Var, property, f5));
                }
                if (c8Var2 != null) {
                    c8Var2.setVisibility(0);
                    if (!z) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(c8Var2, property, f4));
                }
                if (c8Var != null) {
                    c8Var.setVisibility(0);
                    if (z) {
                        f7 = 1.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(c8Var, property, f7));
                }
                this.Q.playTogether(arrayList);
                this.Q.setDuration(360L);
                this.Q.setInterpolator(f73.h);
                this.Q.addListener(new gj4((byte) 14, this, z));
                this.Q.start();
                return;
            }
            if (qb7Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                qb7Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                qb7Var2.setVisibility(i3);
            }
            if (qb7Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                qb7Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                qb7Var.setVisibility(i2);
            }
            if (c8Var2 != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                c8Var2.setAlpha(f);
                if (!z) {
                    i = 0;
                } else {
                    i = 4;
                }
                c8Var2.setVisibility(i);
            }
            if (c8Var != null) {
                if (z) {
                    f7 = 1.0f;
                }
                c8Var.setAlpha(f7);
                if (!z) {
                    i4 = 4;
                }
                c8Var.setVisibility(i4);
            }
        }
    }

    public final void h(yd2 yd2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            fb7 fb7Var = this.d0.d;
            if (!fb7Var.n && (uRLSpan = fb7Var.w) != null && (webPage = fb7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                yd2Var.v3(uRLSpan);
                return;
            }
        }
        yd2Var.v3(null);
    }

    public final void i() {
        int i;
        int i2;
        dc7 dc7Var = this.d0;
        fb7 fb7Var = dc7Var.d;
        tb7 tb7Var = this.h;
        if (tb7Var.k()) {
            this.W = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            bb7 bb7Var = (bb7) this.r.f.get(i3);
            bb7Var.M1 = true;
            bb7Var.h2 = dc7Var.a;
            boolean z = fb7Var.k;
            TLRPC.Message message = bb7Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                bb7Var.g2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                bb7Var.g2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = fb7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = bb7Var.k.media;
                        messageMedia2.webpage = fb7Var.v;
                        boolean z2 = fb7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        bb7Var.y = null;
                        bb7Var.o0();
                        bb7Var.p0 = null;
                        bb7Var.q0 = null;
                        bb7Var.n0 = null;
                        bb7Var.o0 = null;
                        bb7Var.r0(true);
                        bb7Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (fb7Var.l) {
                bb7Var.z = null;
            } else {
                bb7Var.k0();
            }
            if (bb7Var.U3()) {
                eb7 eb7Var = (eb7) bb7Var.k.media;
                TLRPC.PollResults pollResults = eb7Var.results;
                if (fb7Var.l) {
                    i2 = 0;
                } else {
                    i2 = eb7Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !fb7Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            tb7Var.U((wa7) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        dc7 dc7Var = this.d0;
        boolean z = dc7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        cv cvVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = cvVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < cvVar.getChildCount(); i4++) {
                View childAt = cvVar.getChildAt(i4);
                if (RecyclerView.T(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            db7 db7Var = this.r;
            if (db7Var != null && i3 != 0 && i3 <= db7Var.f.size()) {
                int d = o40.d(4.0f, measuredHeight, 0);
                this.S = d;
                int measuredHeight2 = (cvVar.getMeasuredHeight() - this.S) + d;
                int i5 = bm.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = bm.n;
                }
                this.S = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.a0) - bm.M(8.0f))), this.S);
            } else {
                this.S = 0;
            }
            float y = ds1.y(getMeasuredHeight() - bm.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - bm.M(8.0f)), 2.0f, bm.M(8.0f)) - this.S;
            this.T = y;
            if (y > bm.M(8.0f)) {
                this.T = bm.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(bm.M(8.0f) + cvVar.getMeasuredWidth());
        }
        if (!this.L) {
            if (this.S == i && this.T == f) {
                return;
            }
            ValueAnimator valueAnimator = dc7Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            dc7Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    xb7 xb7Var = xb7.this;
                    int i6 = (int) ((xb7Var.S * floatValue) + (i * f2));
                    xb7Var.U = i6;
                    xb7Var.e((xb7Var.T * floatValue) + (f * f2), i6);
                }
            });
            dc7Var.h.setDuration(250L);
            dc7Var.h.setInterpolator(cd2.V);
            dc7Var.h.addListener(new qx4(this, (byte) 25));
            bm.g3(dc7Var.E, 50L);
            this.U = i;
            e(f, i);
            return;
        }
        float f2 = this.T;
        int i6 = this.S;
        this.U = i6;
        e(f2, i6);
    }

    public final void k() {
        bb7 bb7Var;
        bb7 bb7Var2;
        dc7 dc7Var = this.d0;
        fb7 fb7Var = dc7Var.d;
        if (this.a == 0) {
            rb7 rb7Var = this.e;
            if (rb7Var.v - rb7Var.u <= mj7.s1(dc7Var.x).n4.W1.f()) {
                owb owbVar = rb7Var.W;
                if (owbVar != null) {
                    bb7Var = ((yd2) owbVar).getMessageObject();
                } else {
                    bb7Var = null;
                }
                bb7 a = a(bb7Var);
                if (fb7Var.d != null && rb7Var.w()) {
                    fb7Var.e = rb7Var.u;
                    fb7Var.f = rb7Var.v;
                    if (a != null) {
                        vv1 vv1Var = fb7Var.d;
                        if (vv1Var.m || (bb7Var2 = vv1Var.a) == null || bb7Var2.f1() != a.f1()) {
                            fb7Var.d = vv1.b(fb7Var.e, fb7Var.f, a);
                            dc7Var.b();
                        }
                    }
                }
                rb7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        dc7 dc7Var = this.d0;
        TLRPC.User user = dc7Var.n;
        fb7 fb7Var = dc7Var.d;
        TLRPC.Chat chat = dc7Var.r;
        jb7 jb7Var = this.c;
        int i = this.a;
        if (i == 1) {
            db7 db7Var = fb7Var.b;
            if (db7Var == null) {
                size = 0;
            } else {
                size = db7Var.g.size();
            }
            jb7Var.b(ii6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!fb7Var.h) {
                if (fb7Var.m) {
                    if (user != null) {
                        M0 = ii6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name));
                    } else if (bf2.T(chat) && !chat.megagroup) {
                        M0 = ii6.M0(2131750532, null);
                    } else {
                        M0 = ii6.M0(2131750531, null);
                    }
                } else if (user != null) {
                    M0 = ii6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name));
                } else if (bf2.T(chat) && !chat.megagroup) {
                    M0 = ii6.M0(2131750535, null);
                } else {
                    M0 = ii6.M0(2131750534, null);
                }
            } else if (!fb7Var.k) {
                if (user != null) {
                    M0 = ii6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name));
                } else if (bf2.T(chat) && !chat.megagroup) {
                    M0 = ii6.M0(2131750532, null);
                } else {
                    M0 = ii6.M0(2131750531, null);
                }
            } else if (user != null) {
                M0 = ii6.a0("ForwardPreviewSendersNameHidden", null, 2131750536, by2.m(0, user.first_name, user.last_name));
            } else if (bf2.T(chat) && !chat.megagroup) {
                M0 = ii6.M0(2131750535, null);
            } else {
                M0 = ii6.M0(2131750534, null);
            }
            jb7Var.a(M0, z);
        } else if (i == 0) {
            if (fb7Var.d != null && fb7Var.a.j) {
                jb7Var.b(ii6.M0(2131746524, null), z);
                jb7Var.a(ii6.M0(2131746523, null), z);
                return;
            }
            jb7Var.b(ii6.M0(2131748263, null), z);
            if (fb7Var.a.j) {
                str = ii6.M0(2131748264, null);
            } else {
                str = "";
            }
            jb7Var.a(str, z);
        } else if (i == 2) {
            jb7Var.b(ii6.M0(2131748266, null), z);
            jb7Var.a(ii6.M0(2131748267, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            bm.e0(this.f, new mb7(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.c0 = true;
        this.L = true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j();
        this.L = false;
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
        dc7 dc7Var = this.d0;
        dc7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = dc7Var.w;
        ka1 ka1Var = this.b;
        if (z2) {
            ka1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).topMargin = bm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).bottomMargin = bm.M(8.0f);
            ka1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(bm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).bottomMargin = 0;
            ka1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - bm.M(6.0f)) - this.a0;
            if (ka1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ka1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ka1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ka1Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                bb7 bb7Var = (bb7) this.r.f.get(i4);
                if (dc7Var.w) {
                    size = ka1Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - bm.M(16.0f);
                }
                bb7Var.d2 = size;
                bb7Var.S1 = false;
                bb7Var.M1 = true;
                js jsVar = this.n;
                if (jsVar != null) {
                    jsVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size2;
        super.onMeasure(i, i2);
    }
}
