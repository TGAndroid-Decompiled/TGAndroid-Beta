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
public final class ya7 extends FrameLayout {
    public static final int e0 = 0;
    public final c8 E;
    public final db7 F;
    public final FrameLayout G;
    public final db7 H;
    public final db7 I;
    public final int J;
    public final x27 K;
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
    public final ha1 b;
    public int b0;
    public final ka7 c;
    public boolean c0;
    public final wub d;
    public final eb7 d0;
    public final sa7 e;
    public final bv f;
    public final ua7 h;
    public final is n;
    public ea7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final ra7 w;
    public final ra7 x;
    public final c8 y;

    public ya7(defpackage.eb7 r40, android.content.Context r41, int r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya7.<init>(eb7, android.content.Context, int):void");
    }

    public final ca7 a(ca7 ca7Var) {
        x97 x97Var;
        ga7 ga7Var = this.d0.d;
        ea7 ea7Var = ga7Var.a;
        if (ea7Var != null) {
            LongSparseArray longSparseArray = ea7Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (x97Var = (x97) ga7Var.a.d.valueAt(0)) != null) {
                if (x97Var.i) {
                    if (ca7Var != null) {
                        return ca7Var;
                    }
                    wv1 wv1Var = ga7Var.d;
                    if (wv1Var != null) {
                        return wv1Var.a;
                    }
                }
                return x97Var.h;
            }
            return (ca7) ga7Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        ca7 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                bv bvVar = this.f;
                if (i >= bvVar.getChildCount()) {
                    break;
                }
                childAt = bvVar.getChildAt(i);
                bq5 bq5Var = (bq5) childAt;
                if (bq5Var.getMessageObject() == null || (bq5Var.getMessageObject() != a && bq5Var.getMessageObject().f1() != a.f1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final x97 c(ca7 ca7Var) {
        if (ca7Var.d1() != 0) {
            x97 x97Var = (x97) this.r.d.get(ca7Var.d1());
            if (x97Var == null || (x97Var.d.size() > 1 && x97Var.d(ca7Var) != null)) {
                return x97Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(td2 td2Var) {
        ca7 a;
        if (td2Var != null && td2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (td2Var.getMessageObject() == a || td2Var.getMessageObject().f1() == a.f1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ha1 ha1Var = this.b;
        ka7 ka7Var = this.c;
        if (z) {
            ka7Var.setTranslationY(0.0f);
            ha1Var.invalidateOutline();
            ha1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            ka7Var.setTranslationY(i);
            ha1Var.invalidateOutline();
            ha1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ha1Var.getMeasuredHeight()) - am.M(2.0f));
        }
        float x = ha1Var.getX();
        wub wubVar = this.d;
        wubVar.setTranslationX(x);
        wubVar.setTranslationY(ha1Var.getY());
    }

    public final void f() {
        eb7 eb7Var = this.d0;
        new m41(eb7Var, eb7Var.G).I(2131624012, jh6.M0(2131746095, null), jh6.M0(2131746094, null)).j();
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
            ra7 ra7Var = this.x;
            ra7 ra7Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.Q = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (ra7Var2 != null) {
                    ra7Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(ra7Var2, property, f6));
                }
                if (ra7Var != null) {
                    ra7Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(ra7Var, property, f5));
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
                this.Q.setInterpolator(r63.h);
                this.Q.addListener(new ri4((byte) 14, this, z));
                this.Q.start();
                return;
            }
            if (ra7Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ra7Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                ra7Var2.setVisibility(i3);
            }
            if (ra7Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ra7Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                ra7Var.setVisibility(i2);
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

    public final void h(td2 td2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            ga7 ga7Var = this.d0.d;
            if (!ga7Var.n && (uRLSpan = ga7Var.w) != null && (webPage = ga7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                td2Var.u3(uRLSpan);
                return;
            }
        }
        td2Var.u3(null);
    }

    public final void i() {
        int i;
        int i2;
        eb7 eb7Var = this.d0;
        ga7 ga7Var = eb7Var.d;
        ua7 ua7Var = this.h;
        if (ua7Var.k()) {
            this.W = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            ca7 ca7Var = (ca7) this.r.f.get(i3);
            ca7Var.M1 = true;
            ca7Var.h2 = eb7Var.a;
            boolean z = ga7Var.k;
            TLRPC.Message message = ca7Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                ca7Var.g2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                ca7Var.g2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = ga7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = ca7Var.k.media;
                        messageMedia2.webpage = ga7Var.v;
                        boolean z2 = ga7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        ca7Var.y = null;
                        ca7Var.o0();
                        ca7Var.p0 = null;
                        ca7Var.q0 = null;
                        ca7Var.n0 = null;
                        ca7Var.o0 = null;
                        ca7Var.r0(true);
                        ca7Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (ga7Var.l) {
                ca7Var.z = null;
            } else {
                ca7Var.k0();
            }
            if (ca7Var.T3()) {
                fa7 fa7Var = (fa7) ca7Var.k.media;
                TLRPC.PollResults pollResults = fa7Var.results;
                if (ga7Var.l) {
                    i2 = 0;
                } else {
                    i2 = fa7Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !ga7Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            ua7Var.U((x97) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        eb7 eb7Var = this.d0;
        boolean z = eb7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        bv bvVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = bvVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < bvVar.getChildCount(); i4++) {
                View childAt = bvVar.getChildAt(i4);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            ea7 ea7Var = this.r;
            if (ea7Var != null && i3 != 0 && i3 <= ea7Var.f.size()) {
                int d = j10.d(4.0f, measuredHeight, 0);
                this.S = d;
                int measuredHeight2 = (bvVar.getMeasuredHeight() - this.S) + d;
                int i5 = am.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = am.n;
                }
                this.S = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.a0) - am.M(8.0f))), this.S);
            } else {
                this.S = 0;
            }
            float y = kq1.y(getMeasuredHeight() - am.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - am.M(8.0f)), 2.0f, am.M(8.0f)) - this.S;
            this.T = y;
            if (y > am.M(8.0f)) {
                this.T = am.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(am.M(8.0f) + bvVar.getMeasuredWidth());
        }
        if (!this.L) {
            if (this.S == i && this.T == f) {
                return;
            }
            ValueAnimator valueAnimator = eb7Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            eb7Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    ya7 ya7Var = ya7.this;
                    int i6 = (int) ((ya7Var.S * floatValue) + (i * f2));
                    ya7Var.U = i6;
                    ya7Var.e((ya7Var.T * floatValue) + (f * f2), i6);
                }
            });
            eb7Var.h.setDuration(250L);
            eb7Var.h.setInterpolator(xc2.V);
            eb7Var.h.addListener(new ax4(this, (byte) 24));
            am.g3(eb7Var.E, 50L);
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
        ca7 ca7Var;
        ca7 ca7Var2;
        eb7 eb7Var = this.d0;
        ga7 ga7Var = eb7Var.d;
        if (this.a == 0) {
            sa7 sa7Var = this.e;
            if (sa7Var.v - sa7Var.u <= li7.s1(eb7Var.x).n4.X1.f()) {
                sub subVar = sa7Var.W;
                if (subVar != null) {
                    ca7Var = ((td2) subVar).getMessageObject();
                } else {
                    ca7Var = null;
                }
                ca7 a = a(ca7Var);
                if (ga7Var.d != null && sa7Var.w()) {
                    ga7Var.e = sa7Var.u;
                    ga7Var.f = sa7Var.v;
                    if (a != null) {
                        wv1 wv1Var = ga7Var.d;
                        if (wv1Var.m || (ca7Var2 = wv1Var.a) == null || ca7Var2.f1() != a.f1()) {
                            ga7Var.d = wv1.b(ga7Var.e, ga7Var.f, a);
                            eb7Var.b();
                        }
                    }
                }
                sa7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        eb7 eb7Var = this.d0;
        TLRPC.User user = eb7Var.n;
        ga7 ga7Var = eb7Var.d;
        TLRPC.Chat chat = eb7Var.r;
        ka7 ka7Var = this.c;
        int i = this.a;
        if (i == 1) {
            ea7 ea7Var = ga7Var.b;
            if (ea7Var == null) {
                size = 0;
            } else {
                size = ea7Var.g.size();
            }
            ka7Var.b(jh6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!ga7Var.h) {
                if (ga7Var.m) {
                    if (user != null) {
                        M0 = jh6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, px2.m(0, user.first_name, user.last_name));
                    } else if (ve2.T(chat) && !chat.megagroup) {
                        M0 = jh6.M0(2131750532, null);
                    } else {
                        M0 = jh6.M0(2131750531, null);
                    }
                } else if (user != null) {
                    M0 = jh6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, px2.m(0, user.first_name, user.last_name));
                } else if (ve2.T(chat) && !chat.megagroup) {
                    M0 = jh6.M0(2131750535, null);
                } else {
                    M0 = jh6.M0(2131750534, null);
                }
            } else if (!ga7Var.k) {
                if (user != null) {
                    M0 = jh6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, px2.m(0, user.first_name, user.last_name));
                } else if (ve2.T(chat) && !chat.megagroup) {
                    M0 = jh6.M0(2131750532, null);
                } else {
                    M0 = jh6.M0(2131750531, null);
                }
            } else if (user != null) {
                M0 = jh6.a0("ForwardPreviewSendersNameHidden", null, 2131750536, px2.m(0, user.first_name, user.last_name));
            } else if (ve2.T(chat) && !chat.megagroup) {
                M0 = jh6.M0(2131750535, null);
            } else {
                M0 = jh6.M0(2131750534, null);
            }
            ka7Var.a(M0, z);
        } else if (i == 0) {
            if (ga7Var.d != null && ga7Var.a.j) {
                ka7Var.b(jh6.M0(2131746540, null), z);
                ka7Var.a(jh6.M0(2131746539, null), z);
                return;
            }
            ka7Var.b(jh6.M0(2131748272, null), z);
            if (ga7Var.a.j) {
                str = jh6.M0(2131748273, null);
            } else {
                str = "";
            }
            ka7Var.a(str, z);
        } else if (i == 2) {
            ka7Var.b(jh6.M0(2131748275, null), z);
            ka7Var.a(jh6.M0(2131748276, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            am.e0(this.f, new fm3(this, (byte) 28));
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
        eb7 eb7Var = this.d0;
        eb7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = eb7Var.w;
        ha1 ha1Var = this.b;
        if (z2) {
            ha1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).topMargin = am.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).bottomMargin = am.M(8.0f);
            ha1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(am.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).bottomMargin = 0;
            ha1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - am.M(6.0f)) - this.a0;
            if (ha1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ha1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ha1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ha1Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                ca7 ca7Var = (ca7) this.r.f.get(i4);
                if (eb7Var.w) {
                    size = ha1Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - am.M(16.0f);
                }
                ca7Var.d2 = size;
                ca7Var.S1 = false;
                ca7Var.M1 = true;
                is isVar = this.n;
                if (isVar != null) {
                    isVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size2;
        super.onMeasure(i, i2);
    }
}
