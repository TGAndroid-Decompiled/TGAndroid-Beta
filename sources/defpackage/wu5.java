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
public final class wu5 extends my0 {
    public static final int h2 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public int H1;
    public int I1;
    public int J1;
    public boolean K1;
    public boolean L1;
    public int M1;
    public final ru5 N1;
    public final e O1;
    public final ju5 P1;
    public final TextView Q1;
    public AnimatorSet R1;
    public final View S1;
    public int T1;
    public boolean U1;
    public final boolean V1;
    public final boolean W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final long a2;
    public final boolean b2;
    public final long c2;
    public lg1 d2;
    public boolean e2;
    public boolean f2;
    public int g2;
    public final TLRPC.TL_chatInviteExported l1;
    public final HashMap m1;
    public final TLRPC.ChatFull n1;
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

    public wu5(final Context context, final TLRPC.TL_chatInviteExported tL_chatInviteExported, final TLRPC.ChatFull chatFull, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
        super(context, false);
        float f;
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        boolean z3 = true;
        this.e2 = true;
        this.f2 = false;
        this.l1 = tL_chatInviteExported;
        this.m1 = hashMap;
        this.O1 = eVar;
        this.n1 = chatFull;
        this.a2 = j;
        this.V1 = z;
        this.b2 = z2;
        int i = brb.a7;
        t0(brb.v0(i, this.J0));
        L(i);
        this.g2 = this.H0;
        this.b0 = -1;
        if (hashMap == null) {
            this.m1 = new HashMap();
        }
        this.c2 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        iu5 iu5Var = new iu5(this, context);
        this.b = iu5Var;
        iu5Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, hm.e1(), 51);
        layoutParams.topMargin = hm.L(48.0f);
        View view = new View(context);
        this.S1 = view;
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        ju5 ju5Var = new ju5(this, context);
        this.P1 = ju5Var;
        ju5Var.t1();
        ju5Var.setTag(14);
        getContext();
        v66 v66Var = new v66(1, false);
        ju5Var.setLayoutManager(v66Var);
        ru5 ru5Var = new ru5(this);
        this.N1 = ru5Var;
        ju5Var.setAdapter(ru5Var);
        ju5Var.setVerticalScrollBarEnabled(false);
        ju5Var.setClipToPadding(false);
        ju5Var.setNestedScrollingEnabled(true);
        ju5Var.setOnScrollListener(new ku5(this, v66Var));
        ju5Var.setOnItemClickListener(new i99() {
            @Override
            public final void d(int r24, android.view.View r25) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.du5.d(int, android.view.View):void");
            }
        });
        TextView textView = new TextView(context);
        this.Q1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setTextSize(1, 20.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(hm.L(23.0f), 0, hm.L(23.0f), 0);
        textView.setGravity(16);
        textView.setTypeface(hm.o());
        if (!z) {
            if (tL_chatInviteExported.expired) {
                textView.setText(nd6.M0(2131750808, null));
            } else if (tL_chatInviteExported.revoked) {
                textView.setText(nd6.M0(2131745709, null));
            } else {
                textView.setText(nd6.M0(2131748871, null));
            }
            this.W1 = true;
        } else {
            textView.setText(nd6.M0(2131748871, null));
            this.W1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        }
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            uw3.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        ViewGroup viewGroup = this.b;
        if (!z3) {
            f = 0.0f;
        } else {
            f = 44.0f;
        }
        viewGroup.addView(ju5Var, dve.d(-1, -1.0f, 51, 0.0f, f, 0.0f, 0.0f));
        this.b.addView(textView, dve.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        K0();
        F0();
        if (hashMap == null || hashMap.get(Long.valueOf(tL_chatInviteExported.admin_id)) == null) {
            TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
            tL_users_getUsers.id.add(ye7.t1(aec.t0).p1(tL_chatInviteExported.admin_id));
            ConnectionsManager.getInstance(aec.t0).sendRequest(tL_users_getUsers, new o35(this, (byte) 4));
        }
        updateColors();
    }

    public static void H0(Context context, int i, long j, TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, TLRPC.ChannelParticipant channelParticipant, wqb wqbVar) {
        ?? r16;
        int i2;
        String str;
        my0 h = mk9.h(1, wqbVar, context, false);
        my0[] my0VarArr = new my0[1];
        ?? j2 = mk9.j(context, 1);
        j2.setPadding(hm.L(16.0f), hm.L(20.0f), hm.L(16.0f), hm.L(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        j2.addView(frameLayout, dve.t(-1, -2, 7, 0, 0, 0, 10));
        ?? df0Var = new df0(context);
        df0Var.setRoundRadius(hm.L(50.0f));
        rc0 rc0Var = new rc0((wqb) null);
        if (j >= 0) {
            r16 = 0;
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
            rc0Var.q(Y1);
            df0Var.g(Y1, rc0Var);
        } else {
            r16 = 0;
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
            rc0Var.p(N0);
            df0Var.g(N0, rc0Var);
        }
        frameLayout.addView(df0Var, dve.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(2131232777);
        int i3 = brb.h5;
        int v0 = brb.v0(i3, wqbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
        Drawable drawable2 = context.getResources().getDrawable(2131232776);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        asb.x(imageView, drawable, i3, wqbVar, mode);
        frameLayout.addView(imageView, dve.e(28, 28, 17));
        imageView.setTranslationX(hm.L(34.0f));
        imageView.setTranslationY(hm.L(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, dve.e(28, 28, 17));
        imageView2.setTranslationX(hm.L(34.0f));
        imageView2.setTranslationY(hm.L(35.0f));
        TextView textView = new TextView(context);
        te4.w(textView, brb.j5, wqbVar, 1, 20.0f);
        mk9.q(textView, 17, null, 2131744596);
        TextView m = um8.m(j2, textView, dve.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        int i4 = brb.B6;
        asb.X(m, i4, wqbVar);
        int i5 = tL_starsSubscriptionPricing.period;
        if (i5 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[r16] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            m.setText(h2b.b1(r16, nd6.a0(null, null, 2131744608, objArr), 0.8f, null));
            i2 = i4;
        } else {
            boolean z = r16;
            String str2 = i5 == 300 ? "5min" : "min";
            Locale locale = Locale.US;
            i2 = i4;
            Object[] objArr2 = new Object[2];
            objArr2[z ? 1 : 0] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            objArr2[1] = str2;
            m.setText(h2b.b1(z, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView m2 = um8.m(j2, m, dve.t(-1, -2, 17, 20, 0, 20, 4), context);
        m2.setTextSize(1, 14.0f);
        m2.setGravity(17);
        asb.X(m2, i2, wqbVar);
        int i6 = tL_starsSubscriptionPricing.period;
        if (i6 == 2592000) {
            m2.setText(nd6.a0(null, null, 2131744683, dj0.h().e((int) ((tL_starsSubscriptionPricing.amount / 1000.0d) * ye7.t1(i).m4.A3.i), "USD")));
        } else {
            m2.setText(String.format(Locale.US, "appx. %1$s per %2$s", dj0.h().e((int) (ye7.t1(i).m4.A3.i * (tL_starsSubscriptionPricing.amount / 1000.0d)), "USD"), i6 == 300 ? "5min" : "min"));
        }
        j2.addView(m2, dve.t(-1, -2, 17, 20, 0, 20, 4));
        ?? hmbVar = new hmb(context, wqbVar);
        ?? n86Var = new n86(context, wqbVar);
        n86Var.setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(12.66f), hm.L(9.33f));
        n86Var.setEllipsize(TextUtils.TruncateAt.END);
        int i7 = brb.Xc;
        asb.X(n86Var, i7, wqbVar);
        asb.G(n86Var, i7, wqbVar);
        n86Var.setTextSize(1, 14.0f);
        n86Var.setSingleLine(true);
        n86Var.setDisablePaddingsOffsetY(true);
        gd0 gd0Var = new gd0(24.0f, i, n86Var);
        TLRPC.User Y12 = ye7.t1(i).Y1(Long.valueOf(tL_chatInviteImporter.user_id));
        boolean z2 = Y12 == null;
        String r = nec.r(Y12);
        gd0Var.e(Y12);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(gd0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new lu5(my0VarArr, tL_chatInviteImporter), 3, spannableStringBuilder.length(), 33);
        n86Var.setText(spannableStringBuilder);
        if (z2) {
            str = null;
        } else {
            str = null;
            hmbVar.m(n86Var, nd6.M0(2131744684, null));
        }
        hmbVar.g(nd6.M0(2131744679, str), nd6.a0(null, null, 2131742382, nd6.D0().r0().format(new Date(tL_chatInviteImporter.date * 1000)), nd6.D0().o0().format(new Date(tL_chatInviteImporter.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            hmbVar.g(nd6.M0(channelParticipant.subscription_until_date > currentTime ? 2131744680 : 2131744682, null), nd6.a0(null, null, 2131742382, nd6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), nd6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        j2.addView(hmbVar, dve.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        n86 n86Var2 = new n86(context, wqbVar);
        asb.X(n86Var2, brb.z6, wqbVar);
        asb.G(n86Var2, i7, wqbVar);
        n86Var2.setTextSize(1, 14.0f);
        n86Var2.setText(hm.N2(nd6.M0(2131744551, null), -1, 0, new xg1(context, (byte) 4), null));
        n86Var2.setGravity(17);
        j2.addView(n86Var2, dve.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        c61 c61Var = new c61(wqbVar, context, true);
        c61Var.i(nd6.M0(2131747526, null), false, true);
        j2.addView(c61Var, dve.o(-1, 48));
        c61Var.setOnClickListener(new g5(my0VarArr, (byte) 2));
        h.O = j2;
        my0VarArr[0] = h;
        h.T0 = false;
        h.J();
        my0VarArr[0].show();
    }

    public static void I0(View view) {
        if (view instanceof fh5) {
            ((fh5) view).getTextView().setTextColor(brb.w0(null, brb.L6, false));
        } else if (view instanceof g76) {
            ((g76) view).f();
        } else if (view instanceof job) {
            asb.X(((job) view).getTextView(), brb.B6, null);
        } else if (view instanceof xdc) {
            ((xdc) view).i(0);
        }
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void E0() {
        TextView textView = this.Q1;
        if (textView != null) {
            try {
                textView.setTextColor(brb.w0(null, brb.j5, false));
                textView.setLinkTextColor(brb.w0(null, brb.k5, false));
                textView.setHighlightColor(brb.w0(null, brb.l5, false));
                if (!this.W1) {
                    textView.setBackgroundColor(brb.w0(null, brb.d6, false));
                }
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        ju5 ju5Var = this.P1;
        if (ju5Var != null) {
            ju5Var.setGlowColor(brb.w0(null, brb.A5, false));
        }
        View view = this.S1;
        if (view != null) {
            view.setBackgroundColor(brb.w0(null, brb.V5, false));
        }
    }

    public final void F0() {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        final boolean z5;
        final ArrayList arrayList;
        if (!this.K1) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.l1;
            int i = tL_chatInviteExported.usage;
            ArrayList arrayList2 = this.X1;
            if (i > arrayList2.size()) {
                z = true;
            } else {
                z = false;
            }
            int i2 = tL_chatInviteExported.subscription_expired;
            ArrayList arrayList3 = this.Y1;
            if (i2 > arrayList3.size()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z6 = tL_chatInviteExported.request_needed;
            ArrayList arrayList4 = this.Z1;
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
            tL_messages_getChatInviteImporters.peer = ye7.t1(aec.t0).k1(-this.a2);
            tL_messages_getChatInviteImporters.requested = z5;
            tL_messages_getChatInviteImporters.subscription_expired = z4;
            if (arrayList.isEmpty()) {
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
            } else {
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(arrayList.size() - 1);
                tL_messages_getChatInviteImporters.offset_user = ye7.t1(this.a).r1((TLRPC.User) this.m1.get(Long.valueOf(tL_chatInviteImporter.user_id)));
                tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
            }
            this.K1 = true;
            ConnectionsManager.getInstance(aec.t0).sendRequest(tL_messages_getChatInviteImporters, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final wu5 wu5Var = wu5.this;
                    final ArrayList arrayList5 = arrayList;
                    final boolean z7 = z5;
                    final boolean z8 = z4;
                    final boolean z9 = z3;
                    final boolean z10 = z2;
                    hm.c3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.hu5.run():void");
                        }
                    });
                }
            });
        }
    }

    public final void G0(boolean z) {
        Integer num;
        float f;
        View view = this.S1;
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
        TextView textView = this.Q1;
        if (z) {
            view.setVisibility(0);
            textView.setVisibility(0);
        }
        AnimatorSet animatorSet = this.R1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.R1 = animatorSet2;
        Property property = View.ALPHA;
        float f2 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        if (!this.W1) {
            AnimatorSet animatorSet3 = this.R1;
            if (z) {
                f2 = 1.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(textView, property, f2));
        }
        this.R1.setDuration(150L);
        this.R1.addListener(new kg4((byte) 8, this, z));
        this.R1.start();
    }

    public final void J0() {
        ju5 ju5Var = this.P1;
        int childCount = ju5Var.getChildCount();
        View view = this.S1;
        TextView textView = this.Q1;
        if (childCount <= 0) {
            int paddingTop = ju5Var.getPaddingTop();
            this.T1 = paddingTop;
            ju5Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.T1);
            view.setTranslationY(this.T1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = ju5Var.getChildAt(0);
        e99 e99Var = (e99) ju5Var.H(childAt);
        int top = childAt.getTop();
        if (top >= 0 && e99Var != null && e99Var.b() == 0) {
            G0(false);
            i = top;
        } else {
            G0(true);
        }
        if (this.T1 != i) {
            this.T1 = i;
            ju5Var.setTopGlowOffset(i);
            if (textView != null) {
                textView.setTranslationY(this.T1);
            }
            view.setTranslationY(this.T1);
            this.b.invalidate();
        }
    }

    public final void K0() {
        int i;
        boolean z;
        boolean z2;
        boolean z3 = false;
        this.M1 = 0;
        this.s1 = -1;
        this.t1 = -1;
        this.u1 = -1;
        this.v1 = -1;
        this.w1 = -1;
        this.x1 = -1;
        this.E1 = -1;
        this.F1 = -1;
        this.B1 = -1;
        this.C1 = -1;
        this.G1 = -1;
        this.H1 = -1;
        this.I1 = -1;
        this.J1 = -1;
        this.D1 = -1;
        this.o1 = -1;
        this.p1 = -1;
        this.y1 = -1;
        this.z1 = -1;
        this.A1 = -1;
        boolean z4 = true;
        if (!this.V1) {
            this.B1 = 0;
            this.M1 = 2;
            this.C1 = 1;
            i = 2;
        } else {
            i = 0;
        }
        TLRPC.TL_chatInviteExported tL_chatInviteExported = this.l1;
        if (tL_chatInviteExported.subscription_pricing != null) {
            int i2 = i + 1;
            this.o1 = i;
            i += 2;
            this.M1 = i;
            this.p1 = i2;
        }
        this.q1 = i;
        this.M1 = i + 2;
        this.r1 = i + 1;
        int i3 = tL_chatInviteExported.usage;
        if (i3 <= 0 && tL_chatInviteExported.usage_limit <= 0 && tL_chatInviteExported.requested <= 0 && tL_chatInviteExported.subscription_expired <= 0) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = this.X1;
        int size = arrayList.size();
        ArrayList arrayList2 = this.Z1;
        ArrayList arrayList3 = this.Y1;
        if (i3 <= size && tL_chatInviteExported.subscription_expired <= arrayList3.size() && (!tL_chatInviteExported.request_needed || tL_chatInviteExported.requested <= arrayList2.size())) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!arrayList.isEmpty()) {
            int i4 = this.M1;
            int i5 = i4 + 1;
            this.M1 = i5;
            this.v1 = i4;
            this.w1 = i5;
            int size2 = arrayList.size() + i5;
            this.M1 = size2;
            this.x1 = size2;
            z3 = true;
        }
        if (!arrayList3.isEmpty()) {
            int i6 = this.M1;
            int i7 = i6 + 1;
            this.M1 = i7;
            this.y1 = i6;
            this.z1 = i7;
            int size3 = arrayList3.size() + i7;
            this.M1 = size3;
            this.A1 = size3;
            z3 = true;
        }
        if (!arrayList2.isEmpty()) {
            int i8 = this.M1;
            int i9 = i8 + 1;
            this.M1 = i9;
            this.H1 = i8;
            this.I1 = i9;
            int size4 = arrayList2.size() + i9;
            this.M1 = size4;
            this.J1 = size4;
        } else {
            z4 = z3;
        }
        if ((z || z2) && !z4) {
            int i10 = this.M1;
            this.s1 = i10;
            this.D1 = i10 + 1;
            this.M1 = i10 + 3;
            this.E1 = i10 + 2;
        }
        this.N1.f();
    }

    @Override
    public final void q0() {
        int i;
        super.q0();
        try {
            int v0 = brb.v0(brb.a7, this.J0);
            if (this.s0 != null) {
                t0(v0);
            }
            if (this.G0 < 0 && (i = this.H0) == this.g2 && v0 != i) {
                this.H0 = v0;
                this.g2 = v0;
                y0(v0);
            }
            E0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        this.f2 = false;
    }

    public final void updateColors() {
        TextView textView = this.Q1;
        if (textView != null) {
            textView.setTextColor(brb.w0(null, brb.j5, false));
            textView.setLinkTextColor(brb.w0(null, brb.k5, false));
            textView.setHighlightColor(brb.w0(null, brb.l5, false));
            if (!this.W1) {
                textView.setBackgroundColor(brb.w0(null, brb.d6, false));
            }
        }
        int w0 = brb.w0(null, brb.A5, false);
        ju5 ju5Var = this.P1;
        ju5Var.setGlowColor(w0);
        this.S1.setBackgroundColor(brb.w0(null, brb.V5, false));
        t0(brb.w0(null, brb.a7, false));
        int hiddenChildCount = ju5Var.getHiddenChildCount();
        for (int i = 0; i < ju5Var.getChildCount(); i++) {
            I0(ju5Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            I0(ju5Var.X(i2));
        }
        int cachedChildCount = ju5Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            I0(ju5Var.Q(i3));
        }
        int attachedScrapChildCount = ju5Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            I0(ju5Var.P(i4));
        }
        this.b.invalidate();
    }
}
