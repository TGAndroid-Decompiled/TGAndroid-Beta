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
public final class w87 extends FrameLayout {
    public static final int e0 = 0;
    public final a8 E;
    public final b97 F;
    public final FrameLayout G;
    public final b97 H;
    public final b97 I;
    public final int J;
    public final v07 K;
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
    public final k91 b;
    public int b0;
    public final j87 c;
    public boolean c0;
    public final prb d;
    public final c97 d0;
    public final q87 e;
    public final eu f;
    public final s87 h;
    public final ir n;
    public c87 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final p87 w;
    public final p87 x;
    public final a8 y;

    public w87(defpackage.c97 r40, android.content.Context r41, int r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w87.<init>(c97, android.content.Context, int):void");
    }

    public final a87 a(a87 a87Var) {
        v77 v77Var;
        e87 e87Var = this.d0.d;
        c87 c87Var = e87Var.a;
        if (c87Var != null) {
            LongSparseArray longSparseArray = c87Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (v77Var = (v77) e87Var.a.d.valueAt(0)) != null) {
                if (v77Var.i) {
                    if (a87Var != null) {
                        return a87Var;
                    }
                    dv1 dv1Var = e87Var.d;
                    if (dv1Var != null) {
                        return dv1Var.a;
                    }
                }
                return v77Var.h;
            }
            return (a87) e87Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        a87 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                eu euVar = this.f;
                if (i >= euVar.getChildCount()) {
                    break;
                }
                childAt = euVar.getChildAt(i);
                qn5 qn5Var = (qn5) childAt;
                if (qn5Var.getMessageObject() == null || (qn5Var.getMessageObject() != a && qn5Var.getMessageObject().e1() != a.e1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final v77 c(a87 a87Var) {
        if (a87Var.c1() != 0) {
            v77 v77Var = (v77) this.r.d.get(a87Var.c1());
            if (v77Var == null || (v77Var.d.size() > 1 && v77Var.d(a87Var) != null)) {
                return v77Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(yc2 yc2Var) {
        a87 a;
        if (yc2Var != null && yc2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (yc2Var.getMessageObject() == a || yc2Var.getMessageObject().e1() == a.e1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        k91 k91Var = this.b;
        j87 j87Var = this.c;
        if (z) {
            j87Var.setTranslationY(0.0f);
            k91Var.invalidateOutline();
            k91Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            j87Var.setTranslationY(i);
            k91Var.invalidateOutline();
            k91Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + k91Var.getMeasuredHeight()) - gl.M(2.0f));
        }
        float x = k91Var.getX();
        prb prbVar = this.d;
        prbVar.setTranslationX(x);
        prbVar.setTranslationY(k91Var.getY());
    }

    public final void f() {
        c97 c97Var = this.d0;
        new p31(c97Var, c97Var.G).I(2131624012, ve6.M0(2131746156, null), ve6.M0(2131746155, null)).j();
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
            a8 a8Var = this.E;
            a8 a8Var2 = this.y;
            p87 p87Var = this.x;
            p87 p87Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.Q = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (p87Var2 != null) {
                    p87Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(p87Var2, property, f6));
                }
                if (p87Var != null) {
                    p87Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(p87Var, property, f5));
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
                this.Q.playTogether(arrayList);
                this.Q.setDuration(360L);
                this.Q.setInterpolator(q53.h);
                this.Q.addListener(new fh4((byte) 14, this, z));
                this.Q.start();
                return;
            }
            if (p87Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                p87Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                p87Var2.setVisibility(i3);
            }
            if (p87Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                p87Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                p87Var.setVisibility(i2);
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

    public final void h(yc2 yc2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            e87 e87Var = this.d0.d;
            if (!e87Var.n && (uRLSpan = e87Var.w) != null && (webPage = e87Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                yc2Var.t3(uRLSpan);
                return;
            }
        }
        yc2Var.t3(null);
    }

    public final void i() {
        int i;
        int i2;
        c97 c97Var = this.d0;
        e87 e87Var = c97Var.d;
        s87 s87Var = this.h;
        if (s87Var.k()) {
            this.W = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            a87 a87Var = (a87) this.r.f.get(i3);
            a87Var.M1 = true;
            a87Var.h2 = c97Var.a;
            boolean z = e87Var.k;
            TLRPC.Message message = a87Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                a87Var.g2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                a87Var.g2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = e87Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = a87Var.k.media;
                        messageMedia2.webpage = e87Var.v;
                        boolean z2 = e87Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        a87Var.y = null;
                        a87Var.o0();
                        a87Var.p0 = null;
                        a87Var.q0 = null;
                        a87Var.n0 = null;
                        a87Var.o0 = null;
                        a87Var.r0(true);
                        a87Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (e87Var.l) {
                a87Var.z = null;
            } else {
                a87Var.k0();
            }
            if (a87Var.S3()) {
                d87 d87Var = (d87) a87Var.k.media;
                TLRPC.PollResults pollResults = d87Var.results;
                if (e87Var.l) {
                    i2 = 0;
                } else {
                    i2 = d87Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !e87Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            s87Var.U((v77) this.r.d.valueAt(i5));
        }
        this.n.l(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        c97 c97Var = this.d0;
        boolean z = c97Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        eu euVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = euVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < euVar.getChildCount(); i4++) {
                View childAt = euVar.getChildAt(i4);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            c87 c87Var = this.r;
            if (c87Var != null && i3 != 0 && i3 <= c87Var.f.size()) {
                int d = m00.d(4.0f, measuredHeight, 0);
                this.S = d;
                int measuredHeight2 = (euVar.getMeasuredHeight() - this.S) + d;
                int i5 = gl.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = gl.n;
                }
                this.S = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.a0) - gl.M(8.0f))), this.S);
            } else {
                this.S = 0;
            }
            float z2 = pp1.z(getMeasuredHeight() - gl.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - gl.M(8.0f)), 2.0f, gl.M(8.0f)) - this.S;
            this.T = z2;
            if (z2 > gl.M(8.0f)) {
                this.T = gl.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(gl.M(8.0f) + euVar.getMeasuredWidth());
        }
        if (!this.L) {
            if (this.S == i && this.T == f) {
                return;
            }
            ValueAnimator valueAnimator = c97Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            c97Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    w87 w87Var = w87.this;
                    int i6 = (int) ((w87Var.S * floatValue) + (i * f2));
                    w87Var.U = i6;
                    w87Var.e((w87Var.T * floatValue) + (f * f2), i6);
                }
            });
            c97Var.h.setDuration(250L);
            c97Var.h.setInterpolator(cc2.V);
            c97Var.h.addListener(new gd5(this, (byte) 18));
            gl.e3(c97Var.E, 50L);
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
        a87 a87Var;
        a87 a87Var2;
        c97 c97Var = this.d0;
        e87 e87Var = c97Var.d;
        if (this.a == 0) {
            q87 q87Var = this.e;
            if (q87Var.v - q87Var.u <= fg7.s1(c97Var.x).l4.W1.f()) {
                lrb lrbVar = q87Var.W;
                if (lrbVar != null) {
                    a87Var = ((yc2) lrbVar).getMessageObject();
                } else {
                    a87Var = null;
                }
                a87 a = a(a87Var);
                if (e87Var.d != null && q87Var.w()) {
                    e87Var.e = q87Var.u;
                    e87Var.f = q87Var.v;
                    if (a != null) {
                        dv1 dv1Var = e87Var.d;
                        if (dv1Var.m || (a87Var2 = dv1Var.a) == null || a87Var2.e1() != a.e1()) {
                            e87Var.d = dv1.b(e87Var.e, e87Var.f, a);
                            c97Var.b();
                        }
                    }
                }
                q87Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        c97 c97Var = this.d0;
        TLRPC.User user = c97Var.n;
        e87 e87Var = c97Var.d;
        TLRPC.Chat chat = c97Var.r;
        j87 j87Var = this.c;
        int i = this.a;
        if (i == 1) {
            c87 c87Var = e87Var.b;
            if (c87Var == null) {
                size = 0;
            } else {
                size = c87Var.g.size();
            }
            j87Var.b(ve6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!e87Var.h) {
                if (e87Var.m) {
                    if (user != null) {
                        M0 = ve6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, pw2.m(0, user.first_name, user.last_name));
                    } else if (ae2.T(chat) && !chat.megagroup) {
                        M0 = ve6.M0(2131750530, null);
                    } else {
                        M0 = ve6.M0(2131750529, null);
                    }
                } else if (user != null) {
                    M0 = ve6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, pw2.m(0, user.first_name, user.last_name));
                } else if (ae2.T(chat) && !chat.megagroup) {
                    M0 = ve6.M0(2131750533, null);
                } else {
                    M0 = ve6.M0(2131750532, null);
                }
            } else if (!e87Var.k) {
                if (user != null) {
                    M0 = ve6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, pw2.m(0, user.first_name, user.last_name));
                } else if (ae2.T(chat) && !chat.megagroup) {
                    M0 = ve6.M0(2131750530, null);
                } else {
                    M0 = ve6.M0(2131750529, null);
                }
            } else if (user != null) {
                M0 = ve6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, pw2.m(0, user.first_name, user.last_name));
            } else if (ae2.T(chat) && !chat.megagroup) {
                M0 = ve6.M0(2131750533, null);
            } else {
                M0 = ve6.M0(2131750532, null);
            }
            j87Var.a(M0, z);
        } else if (i == 0) {
            if (e87Var.d != null && e87Var.a.j) {
                j87Var.b(ve6.M0(2131746601, null), z);
                j87Var.a(ve6.M0(2131746600, null), z);
                return;
            }
            j87Var.b(ve6.M0(2131748291, null), z);
            if (e87Var.a.j) {
                str = ve6.M0(2131748292, null);
            } else {
                str = "";
            }
            j87Var.a(str, z);
        } else if (i == 2) {
            j87Var.b(ve6.M0(2131748294, null), z);
            j87Var.a(ve6.M0(2131748295, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            gl.e0(this.f, new dl3(this, (byte) 28));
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
        c97 c97Var = this.d0;
        c97Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = c97Var.w;
        k91 k91Var = this.b;
        if (z2) {
            k91Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) k91Var.getLayoutParams()).topMargin = gl.M(8.0f);
            ((ViewGroup.MarginLayoutParams) k91Var.getLayoutParams()).bottomMargin = gl.M(8.0f);
            k91Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(gl.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) k91Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) k91Var.getLayoutParams()).bottomMargin = 0;
            k91Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - gl.M(6.0f)) - this.a0;
            if (k91Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                k91Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            k91Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - k91Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                a87 a87Var = (a87) this.r.f.get(i4);
                if (c97Var.w) {
                    size = k91Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - gl.M(16.0f);
                }
                a87Var.d2 = size;
                a87Var.S1 = false;
                a87Var.M1 = true;
                ir irVar = this.n;
                if (irVar != null) {
                    irVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size2;
        super.onMeasure(i, i2);
    }
}
