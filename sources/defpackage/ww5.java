package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class ww5 extends ky0 {
    public static final int d2 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public final rw5 J1;
    public final e K1;
    public final iw5 L1;
    public final TextView M1;
    public AnimatorSet N1;
    public final View O1;
    public int P1;
    public boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final long W1;
    public final boolean X1;
    public final long Y1;
    public mg1 Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public final TLRPC.TL_chatInviteExported h1;
    public final HashMap i1;
    public final TLRPC.ChatFull j1;
    public int k1;
    public int l1;
    public int m1;
    public int n1;
    public int o1;
    public int p1;
    public int q1;
    public int r1;
    public int s1;
    public int t1;
    public int u1;
    public int v1;
    public int w1;
    public int x1;
    public int y1;
    public int z1;

    public ww5(final Context context, final TLRPC.TL_chatInviteExported tL_chatInviteExported, final TLRPC.ChatFull chatFull, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
        super(context, false);
        float f;
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        boolean z3 = true;
        this.a2 = true;
        this.b2 = false;
        this.h1 = tL_chatInviteExported;
        this.i1 = hashMap;
        this.K1 = eVar;
        this.j1 = chatFull;
        this.W1 = j;
        this.R1 = z;
        this.X1 = z2;
        int i = wtb.a7;
        o0(wtb.v0(i, this.H0));
        I(i);
        this.c2 = this.F0;
        this.a0 = -1;
        if (hashMap == null) {
            this.i1 = new HashMap();
        }
        this.Y1 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        hw5 hw5Var = new hw5(this, context);
        this.b = hw5Var;
        hw5Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ol.f1(), 51);
        layoutParams.topMargin = ol.M(48.0f);
        View view = new View(context);
        this.O1 = view;
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        iw5 iw5Var = new iw5(this, context);
        this.L1 = iw5Var;
        iw5Var.y1();
        iw5Var.setTag(14);
        getContext();
        u86 u86Var = new u86(1, false);
        iw5Var.setLayoutManager(u86Var);
        rw5 rw5Var = new rw5(this);
        this.J1 = rw5Var;
        iw5Var.setAdapter(rw5Var);
        iw5Var.setVerticalScrollBarEnabled(false);
        iw5Var.setClipToPadding(false);
        iw5Var.setNestedScrollingEnabled(true);
        iw5Var.setOnScrollListener(new jw5(this, u86Var));
        iw5Var.setOnItemClickListener(new zb9() {
            @Override
            public final void c(int r24, android.view.View r25) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.dw5.c(int, android.view.View):void");
            }
        });
        TextView textView = new TextView(context);
        this.M1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setTextSize(1, 20.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(ol.M(23.0f), 0, ol.M(23.0f), 0);
        textView.setGravity(16);
        textView.setTypeface(ol.o());
        if (!z) {
            if (tL_chatInviteExported.expired) {
                textView.setText(of6.M0(2131750832, null));
            } else if (tL_chatInviteExported.revoked) {
                textView.setText(of6.M0(2131745728, null));
            } else {
                textView.setText(of6.M0(2131748895, null));
            }
            this.S1 = true;
        } else {
            textView.setText(of6.M0(2131748895, null));
            this.S1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        }
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            sx3.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        ViewGroup viewGroup = this.b;
        if (!z3) {
            f = 0.0f;
        } else {
            f = 44.0f;
        }
        viewGroup.addView(iw5Var, sye.d(-1, -1.0f, 51, 0.0f, f, 0.0f, 0.0f));
        this.b.addView(textView, sye.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        E0();
        z0();
        if (hashMap == null || hashMap.get(Long.valueOf(tL_chatInviteExported.admin_id)) == null) {
            TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
            tL_users_getUsers.id.add(yg7.s1(xgc.t0).o1(tL_chatInviteExported.admin_id));
            ConnectionsManager.getInstance(xgc.t0).sendRequest(tL_users_getUsers, new f55(this, (byte) 4));
        }
        updateColors();
    }

    public static void B0(Context context, int i, long j, TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, TLRPC.ChannelParticipant channelParticipant, rtb rtbVar) {
        ?? r16;
        int i2;
        String str;
        ky0 h = cn9.h(1, rtbVar, context, false);
        ky0[] ky0VarArr = new ky0[1];
        ?? j2 = cn9.j(context, 1);
        j2.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        j2.addView(frameLayout, sye.t(-1, -2, 7, 0, 0, 0, 10));
        ?? af0Var = new af0(context);
        af0Var.setRoundRadius(ol.M(50.0f));
        oc0 oc0Var = new oc0((rtb) null);
        if (j >= 0) {
            r16 = 0;
            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(j));
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
        } else {
            r16 = 0;
            TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j));
            oc0Var.p(M0);
            af0Var.g(M0, oc0Var);
        }
        frameLayout.addView(af0Var, sye.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(2131232780);
        int i3 = wtb.h5;
        int v0 = wtb.v0(i3, rtbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
        Drawable drawable2 = context.getResources().getDrawable(2131232779);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        uub.x(imageView, drawable, i3, rtbVar, mode);
        frameLayout.addView(imageView, sye.e(28, 28, 17));
        imageView.setTranslationX(ol.M(34.0f));
        imageView.setTranslationY(ol.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, sye.e(28, 28, 17));
        imageView2.setTranslationX(ol.M(34.0f));
        imageView2.setTranslationY(ol.M(35.0f));
        TextView textView = new TextView(context);
        ig4.w(textView, wtb.j5, rtbVar, 1, 20.0f);
        cn9.q(textView, 17, null, 2131744614);
        TextView m = np8.m(j2, textView, sye.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        int i4 = wtb.B6;
        uub.X(m, i4, rtbVar);
        int i5 = tL_starsSubscriptionPricing.period;
        if (i5 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[r16] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            m.setText(e5b.b1(r16, of6.a0(null, null, 2131744626, objArr), 0.8f, null));
            i2 = i4;
        } else {
            boolean z = r16;
            String str2 = i5 == 300 ? "5min" : "min";
            Locale locale = Locale.US;
            i2 = i4;
            Object[] objArr2 = new Object[2];
            objArr2[z ? 1 : 0] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            objArr2[1] = str2;
            m.setText(e5b.b1(z, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView m2 = np8.m(j2, m, sye.t(-1, -2, 17, 20, 0, 20, 4), context);
        m2.setTextSize(1, 14.0f);
        m2.setGravity(17);
        uub.X(m2, i2, rtbVar);
        int i6 = tL_starsSubscriptionPricing.period;
        if (i6 == 2592000) {
            m2.setText(of6.a0(null, null, 2131744701, aj0.h().e((int) ((tL_starsSubscriptionPricing.amount / 1000.0d) * yg7.s1(i).l4.C3.i), "USD")));
        } else {
            m2.setText(String.format(Locale.US, "appx. %1$s per %2$s", aj0.h().e((int) (yg7.s1(i).l4.C3.i * (tL_starsSubscriptionPricing.amount / 1000.0d)), "USD"), i6 == 300 ? "5min" : "min"));
        }
        j2.addView(m2, sye.t(-1, -2, 17, 20, 0, 20, 4));
        ?? dpbVar = new dpb(context, rtbVar);
        ?? ma6Var = new ma6(context, rtbVar);
        ma6Var.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        ma6Var.setEllipsize(TextUtils.TruncateAt.END);
        int i7 = wtb.Xc;
        uub.X(ma6Var, i7, rtbVar);
        uub.G(ma6Var, i7, rtbVar);
        ma6Var.setTextSize(1, 14.0f);
        ma6Var.setSingleLine(true);
        ma6Var.setDisablePaddingsOffsetY(true);
        dd0 dd0Var = new dd0(24.0f, i, ma6Var);
        TLRPC.User X12 = yg7.s1(i).X1(Long.valueOf(tL_chatInviteImporter.user_id));
        boolean z2 = X12 == null;
        String r = lhc.r(X12);
        dd0Var.e(X12);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(dd0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new kw5(ky0VarArr, tL_chatInviteImporter), 3, spannableStringBuilder.length(), 33);
        ma6Var.setText(spannableStringBuilder);
        if (z2) {
            str = null;
        } else {
            str = null;
            dpbVar.m(ma6Var, of6.M0(2131744702, null));
        }
        dpbVar.g(of6.M0(2131744697, str), of6.a0(null, null, 2131742327, of6.D0().r0().format(new Date(tL_chatInviteImporter.date * 1000)), of6.D0().o0().format(new Date(tL_chatInviteImporter.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            dpbVar.g(of6.M0(channelParticipant.subscription_until_date > currentTime ? 2131744698 : 2131744700, null), of6.a0(null, null, 2131742327, of6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), of6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        j2.addView(dpbVar, sye.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        ma6 ma6Var2 = new ma6(context, rtbVar);
        uub.X(ma6Var2, wtb.z6, rtbVar);
        uub.G(ma6Var2, i7, rtbVar);
        ma6Var2.setTextSize(1, 14.0f);
        ma6Var2.setText(ol.O2(of6.M0(2131744569, null), -1, 0, new yg1(context, (byte) 4), null));
        ma6Var2.setGravity(17);
        j2.addView(ma6Var2, sye.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        a61 a61Var = new a61(rtbVar, context, true);
        a61Var.i(of6.M0(2131747545, null), false, true);
        j2.addView(a61Var, sye.o(-1, 48));
        a61Var.setOnClickListener(new g5(ky0VarArr, (byte) 2));
        h.N = j2;
        ky0VarArr[0] = h;
        h.R0 = false;
        h.F();
        ky0VarArr[0].show();
    }

    public static void C0(View view) {
        if (view instanceof fj5) {
            ((fj5) view).getTextView().setTextColor(wtb.w0(null, wtb.L6, false));
        } else if (view instanceof f96) {
            ((f96) view).f();
        } else if (view instanceof frb) {
            uub.X(((frb) view).getTextView(), wtb.B6, null);
        } else if (view instanceof ugc) {
            ((ugc) view).i(0);
        }
    }

    public final void A0(boolean z) {
        Integer num;
        float f;
        View view = this.O1;
        Object tag = view.getTag();
        if (z) {
            if (tag != null) {
                num = null;
            } else {
                return;
            }
        } else if (tag == null) {
            num = 1;
        } else {
            return;
        }
        view.setTag(num);
        TextView textView = this.M1;
        if (z) {
            view.setVisibility(0);
            textView.setVisibility(0);
        }
        AnimatorSet animatorSet = this.N1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.N1 = animatorSet2;
        Property property = View.ALPHA;
        float f2 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        if (!this.S1) {
            AnimatorSet animatorSet3 = this.N1;
            if (z) {
                f2 = 1.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(textView, property, f2));
        }
        this.N1.setDuration(150L);
        this.N1.addListener(new zh4((byte) 8, this, z));
        this.N1.start();
    }

    public final void D0() {
        iw5 iw5Var = this.L1;
        int childCount = iw5Var.getChildCount();
        View view = this.O1;
        TextView textView = this.M1;
        if (childCount <= 0) {
            int paddingTop = iw5Var.getPaddingTop();
            this.P1 = paddingTop;
            iw5Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.P1);
            view.setTranslationY(this.P1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = iw5Var.getChildAt(0);
        vb9 vb9Var = (vb9) iw5Var.H(childAt);
        int top = childAt.getTop();
        if (top >= 0 && vb9Var != null && vb9Var.b() == 0) {
            A0(false);
            i = top;
        } else {
            A0(true);
        }
        if (this.P1 != i) {
            this.P1 = i;
            iw5Var.setTopGlowOffset(i);
            if (textView != null) {
                textView.setTranslationY(this.P1);
            }
            view.setTranslationY(this.P1);
            this.b.invalidate();
        }
    }

    public final void E0() {
        int i;
        boolean z;
        boolean z2;
        boolean z3 = false;
        this.I1 = 0;
        this.o1 = -1;
        this.p1 = -1;
        this.q1 = -1;
        this.r1 = -1;
        this.s1 = -1;
        this.t1 = -1;
        this.A1 = -1;
        this.B1 = -1;
        this.x1 = -1;
        this.y1 = -1;
        this.C1 = -1;
        this.D1 = -1;
        this.E1 = -1;
        this.F1 = -1;
        this.z1 = -1;
        this.k1 = -1;
        this.l1 = -1;
        this.u1 = -1;
        this.v1 = -1;
        this.w1 = -1;
        boolean z4 = true;
        if (!this.R1) {
            this.x1 = 0;
            this.I1 = 2;
            this.y1 = 1;
            i = 2;
        } else {
            i = 0;
        }
        TLRPC.TL_chatInviteExported tL_chatInviteExported = this.h1;
        if (tL_chatInviteExported.subscription_pricing != null) {
            int i2 = i + 1;
            this.k1 = i;
            i += 2;
            this.I1 = i;
            this.l1 = i2;
        }
        this.m1 = i;
        this.I1 = i + 2;
        this.n1 = i + 1;
        int i3 = tL_chatInviteExported.usage;
        if (i3 <= 0 && tL_chatInviteExported.usage_limit <= 0 && tL_chatInviteExported.requested <= 0 && tL_chatInviteExported.subscription_expired <= 0) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = this.T1;
        int size = arrayList.size();
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = this.U1;
        if (i3 <= size && tL_chatInviteExported.subscription_expired <= arrayList3.size() && (!tL_chatInviteExported.request_needed || tL_chatInviteExported.requested <= arrayList2.size())) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!arrayList.isEmpty()) {
            int i4 = this.I1;
            int i5 = i4 + 1;
            this.I1 = i5;
            this.r1 = i4;
            this.s1 = i5;
            int size2 = arrayList.size() + i5;
            this.I1 = size2;
            this.t1 = size2;
            z3 = true;
        }
        if (!arrayList3.isEmpty()) {
            int i6 = this.I1;
            int i7 = i6 + 1;
            this.I1 = i7;
            this.u1 = i6;
            this.v1 = i7;
            int size3 = arrayList3.size() + i7;
            this.I1 = size3;
            this.w1 = size3;
            z3 = true;
        }
        if (!arrayList2.isEmpty()) {
            int i8 = this.I1;
            int i9 = i8 + 1;
            this.I1 = i9;
            this.D1 = i8;
            this.E1 = i9;
            int size4 = arrayList2.size() + i9;
            this.I1 = size4;
            this.F1 = size4;
        } else {
            z4 = z3;
        }
        if ((z || z2) && !z4) {
            int i10 = this.I1;
            this.o1 = i10;
            this.z1 = i10 + 1;
            this.I1 = i10 + 3;
            this.A1 = i10 + 2;
        }
        this.J1.f();
    }

    @Override
    public final void l0() {
        int i;
        super.l0();
        try {
            int v0 = wtb.v0(wtb.a7, this.H0);
            if (this.q0 != null) {
                o0(v0);
            }
            if (this.E0 < 0 && (i = this.F0) == this.c2 && v0 != i) {
                this.F0 = v0;
                this.c2 = v0;
                t0(v0);
            }
            y0();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        this.b2 = false;
    }

    public final void updateColors() {
        TextView textView = this.M1;
        if (textView != null) {
            textView.setTextColor(wtb.w0(null, wtb.j5, false));
            textView.setLinkTextColor(wtb.w0(null, wtb.k5, false));
            textView.setHighlightColor(wtb.w0(null, wtb.l5, false));
            if (!this.S1) {
                textView.setBackgroundColor(wtb.w0(null, wtb.d6, false));
            }
        }
        int w0 = wtb.w0(null, wtb.A5, false);
        iw5 iw5Var = this.L1;
        iw5Var.setGlowColor(w0);
        this.O1.setBackgroundColor(wtb.w0(null, wtb.V5, false));
        o0(wtb.w0(null, wtb.a7, false));
        int hiddenChildCount = iw5Var.getHiddenChildCount();
        for (int i = 0; i < iw5Var.getChildCount(); i++) {
            C0(iw5Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            C0(iw5Var.X(i2));
        }
        int cachedChildCount = iw5Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            C0(iw5Var.Q(i3));
        }
        int attachedScrapChildCount = iw5Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            C0(iw5Var.P(i4));
        }
        this.b.invalidate();
    }

    public final void y0() {
        TextView textView = this.M1;
        if (textView != null) {
            try {
                textView.setTextColor(wtb.w0(null, wtb.j5, false));
                textView.setLinkTextColor(wtb.w0(null, wtb.k5, false));
                textView.setHighlightColor(wtb.w0(null, wtb.l5, false));
                if (!this.S1) {
                    textView.setBackgroundColor(wtb.w0(null, wtb.d6, false));
                }
            } catch (Exception e) {
                ue4.g(e, true);
                return;
            }
        }
        iw5 iw5Var = this.L1;
        if (iw5Var != null) {
            iw5Var.setGlowColor(wtb.w0(null, wtb.A5, false));
        }
        View view = this.O1;
        if (view != null) {
            view.setBackgroundColor(wtb.w0(null, wtb.V5, false));
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        final boolean z5;
        final ArrayList arrayList;
        if (!this.G1) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.h1;
            int i = tL_chatInviteExported.usage;
            ArrayList arrayList2 = this.T1;
            if (i > arrayList2.size()) {
                z = true;
            } else {
                z = false;
            }
            int i2 = tL_chatInviteExported.subscription_expired;
            ArrayList arrayList3 = this.U1;
            if (i2 > arrayList3.size()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z6 = tL_chatInviteExported.request_needed;
            ArrayList arrayList4 = this.V1;
            if (z6 && tL_chatInviteExported.requested > arrayList4.size()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z) {
                z5 = false;
                z4 = false;
            } else if (z2) {
                z5 = false;
                z4 = true;
            } else if (z3) {
                z4 = false;
                z5 = true;
            } else {
                return;
            }
            if (z5) {
                arrayList = arrayList4;
            } else if (z4) {
                arrayList = arrayList3;
            } else {
                arrayList = arrayList2;
            }
            TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
            tL_messages_getChatInviteImporters.flags |= 2;
            tL_messages_getChatInviteImporters.link = tL_chatInviteExported.link;
            tL_messages_getChatInviteImporters.peer = yg7.s1(xgc.t0).j1(-this.W1);
            tL_messages_getChatInviteImporters.requested = z5;
            tL_messages_getChatInviteImporters.subscription_expired = z4;
            if (arrayList.isEmpty()) {
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
            } else {
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(arrayList.size() - 1);
                tL_messages_getChatInviteImporters.offset_user = yg7.s1(this.a).q1((TLRPC.User) this.i1.get(Long.valueOf(tL_chatInviteImporter.user_id)));
                tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
            }
            this.G1 = true;
            ConnectionsManager.getInstance(xgc.t0).sendRequest(tL_messages_getChatInviteImporters, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final ww5 ww5Var = ww5.this;
                    final ArrayList arrayList5 = arrayList;
                    final boolean z7 = z5;
                    final boolean z8 = z4;
                    final boolean z9 = z3;
                    final boolean z10 = z2;
                    ol.d3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.gw5.run():void");
                        }
                    });
                }
            });
        }
    }
}
