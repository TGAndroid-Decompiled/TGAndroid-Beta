package defpackage;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class yl8 extends FrameLayout {
    public final u1 E;
    public final df0 F;
    public final TextView G;
    public final TextView H;
    public final c61 I;
    public final TextView J;
    public boolean K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public boolean R;
    public do2 S;
    public do2 T;
    public sl U;
    public final do2[] V;
    public final vl8 W;
    public final e a;
    public final int b;
    public final scc c;
    public TLRPC.SearchPostsFlood d;
    public final ArrayList e;
    public int f;
    public boolean h;
    public final ArrayList n;
    public int r;
    public boolean s;
    public boolean w;
    public String x;
    public final FrameLayout y;

    public yl8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.L = -1;
        this.M = 0;
        this.P = -1;
        this.V = new do2[1];
        this.W = new vl8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        scc sccVar = new scc(activity, currentAccount, 0, false, new tl8(this, (byte) 1), new ez7(this, (byte) 16), null, null);
        this.c = sccVar;
        sccVar.j(new ck1(this, eVar, (byte) 7));
        addView(sccVar, dve.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        u1 u1Var = new u1((byte) 7, activity, false);
        this.E = u1Var;
        u1Var.setOrientation(1);
        frameLayout.addView(u1Var, dve.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        df0 df0Var = new df0(activity);
        this.F = df0Var;
        df0Var.setVisibility(8);
        u1Var.addView(df0Var, dve.t(130, 130, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.G = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        u1Var.addView(textView, dve.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.H = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        u1Var.addView(textView2, dve.t(-2, -2, 1, 0, 9, 0, 0));
        c61 c61Var = new c61(null, activity, true);
        c61Var.setRoundRadius(24);
        this.I = c61Var;
        u1Var.addView(c61Var, dve.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.J = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        u1Var.addView(textView3, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, dve.e(-1, -1, 119));
        sccVar.setHideIfEmpty(false);
        sccVar.setEmptyView(frameLayout);
        sccVar.X1 = true;
        sccVar.Y1 = false;
        c();
        d();
    }

    public final void a(boolean z) {
        long j;
        TLRPC.SearchPostsFlood searchPostsFlood;
        if (!this.w) {
            boolean isEmpty = TextUtils.isEmpty(this.x);
            if (isEmpty) {
                if (this.h) {
                    return;
                }
            } else if (this.s || this.d == null) {
                return;
            }
            this.w = true;
            int i = this.b;
            ye7 t1 = ye7.t1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
            tL_channels_searchPosts.flags |= 2;
            tL_channels_searchPosts.query = this.x;
            tL_channels_searchPosts.limit = 30;
            if (isEmpty) {
                ArrayList arrayList = this.e;
                if (!arrayList.isEmpty()) {
                    s67 s67Var = (s67) b10.g(1, arrayList);
                    tL_channels_searchPosts.offset_rate = this.f;
                    tL_channels_searchPosts.offset_id = s67Var.L1();
                    tL_channels_searchPosts.offset_peer = t1.n1(s67Var.k.peer_id);
                } else {
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            } else {
                ArrayList arrayList2 = this.n;
                if (!arrayList2.isEmpty()) {
                    s67 s67Var2 = (s67) b10.g(1, arrayList2);
                    tL_channels_searchPosts.offset_rate = this.r;
                    tL_channels_searchPosts.offset_id = s67Var2.L1();
                    tL_channels_searchPosts.offset_peer = t1.n1(s67Var2.k.peer_id);
                } else {
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            }
            if (z && (searchPostsFlood = this.d) != null) {
                tL_channels_searchPosts.flags |= 4;
                j = searchPostsFlood.stars_amount;
                tL_channels_searchPosts.allow_paid_stars = j;
            } else {
                j = 0;
            }
            this.L = connectionsManager.sendRequest(tL_channels_searchPosts, new e20(this, t1, isEmpty, tL_channels_searchPosts, z, j, connectionsManager), 1024);
            d();
            this.c.g3.O(true);
        }
    }

    public final void b(String str) {
        boolean z;
        int i = this.P;
        int i2 = this.b;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.P, true);
            this.P = -1;
        }
        if (!this.N) {
            if (this.R && (!this.n.isEmpty() || !this.s)) {
                z = true;
            } else {
                z = false;
            }
            this.O = z;
        }
        this.N = true;
        TLRPC.TL_channels_checkSearchPostsFlood tL_channels_checkSearchPostsFlood = new TLRPC.TL_channels_checkSearchPostsFlood();
        if (!TextUtils.isEmpty(str)) {
            tL_channels_checkSearchPostsFlood.flags |= 1;
            tL_channels_checkSearchPostsFlood.query = str;
        }
        this.P = ConnectionsManager.getInstance(i2).sendRequest(tL_channels_checkSearchPostsFlood, new o35(this, (byte) 18));
    }

    public final void c() {
        this.y.setBackgroundColor(brb.w0(null, brb.d6, false));
        this.G.setTextColor(brb.w0(null, brb.G6, false));
        int i = brb.y6;
        this.J.setTextColor(brb.w0(null, i, false));
        this.H.setTextColor(brb.w0(null, i, false));
        scc sccVar = this.c;
        sccVar.setAdapter(null);
        sccVar.setAdapter(sccVar.g3);
        if (this.U != null) {
            this.U = null;
            d();
        }
    }

    public final void d() {
        TLRPC.SearchPostsFlood searchPostsFlood;
        String str;
        Object valueOf;
        Object valueOf2;
        vl8 vl8Var = this.W;
        hm.r(vl8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = aec.h(i).p();
        TextView textView = this.H;
        TextView textView2 = this.G;
        df0 df0Var = this.F;
        TextView textView3 = this.J;
        c61 c61Var = this.I;
        if (!p) {
            df0Var.setVisibility(8);
            textView2.setText(nd6.M0(2131745409, null));
            textView.setText(nd6.M0(2131745410, null));
            c61Var.setVisibility(0);
            c61Var.i(nd6.M0(2131745424, null), true, true);
            c61Var.g(null, true);
            c61Var.setOnClickListener(new View.OnClickListener(this) {
                public final yl8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yl8 yl8Var = this.b;
                    switch (b) {
                        case 0:
                            yl8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            yl8Var.I.setLoading(true);
                            yl8Var.a(true);
                            return;
                        default:
                            yl8Var.I.setLoading(true);
                            yl8Var.a(false);
                            return;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(nd6.M0(2131745411, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (df0Var.getImageReceiver().T == null) {
                df0Var.setImageDrawable(new q49(2131624315, hm.L(130.0f), hm.L(130.0f)));
            }
            df0Var.setVisibility(0);
            textView2.setText(nd6.M0(2131745413, null));
            textView.setText(nd6.a0(null, null, 2131745412, TextUtils.ellipsize(this.x, textView.getPaint(), hm.L(100.0f), TextUtils.TruncateAt.END)));
            c61Var.setVisibility(8);
            textView3.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.x) && (searchPostsFlood = this.d) != null && (searchPostsFlood.flags & 2) != 0 && currentTime < searchPostsFlood.wait_till) {
            df0Var.setVisibility(8);
            textView2.setText(nd6.M0(2131745417, null));
            textView.setText(nd6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            c61Var.setVisibility(0);
            c61Var.i(h2b.U0(nd6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.V), true, true);
            if (i3 > 0) {
                str = bq1.n(i3, ":");
            } else {
                str = "";
            }
            StringBuilder sb = new StringBuilder(str);
            if (i5 < 10) {
                valueOf = mk9.k(i5, "0");
            } else {
                valueOf = Integer.valueOf(i5);
            }
            sb.append(valueOf);
            sb.append(":");
            if (i6 < 10) {
                valueOf2 = mk9.k(i6, "0");
            } else {
                valueOf2 = Integer.valueOf(i6);
            }
            sb.append(valueOf2);
            c61Var.g(nd6.a0(null, null, 2131745423, sb.toString()), true);
            c61Var.e.r(false, true);
            c61Var.setOnClickListener(new View.OnClickListener(this) {
                public final yl8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yl8 yl8Var = this.b;
                    switch (b) {
                        case 0:
                            yl8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            yl8Var.I.setLoading(true);
                            yl8Var.a(true);
                            return;
                        default:
                            yl8Var.I.setLoading(true);
                            yl8Var.a(false);
                            return;
                    }
                }
            });
            hm.d3(vl8Var, 1000L);
            textView3.setVisibility(8);
        } else if (arrayList.isEmpty() && !this.w && !TextUtils.isEmpty(this.x)) {
            df0Var.setVisibility(8);
            textView2.setText(nd6.M0(2131745409, null));
            textView.setText(nd6.M0(2131745410, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
            if (this.S == null) {
                do2 do2Var = new do2(2131232758, 0);
                this.S = do2Var;
                do2Var.I = 0.79f;
                do2Var.J = 0.79f;
            }
            if (this.U == null) {
                this.U = new sl((byte) 3, brb.v(brb.w0(null, brb.Fi, false), brb.p1(0.75f, brb.w0(null, brb.Ji, false))), false);
            }
            spannableStringBuilder.setSpan(this.S, 0, 1, 0);
            spannableStringBuilder.append((CharSequence) nd6.M0(2131745428, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(TextUtils.ellipsize(this.x, c61Var.getTextPaint(), hm.L(100.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.setSpan(this.U, length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " >");
            do2 do2Var2 = this.T;
            if (do2Var2 == null) {
                do2Var2 = new do2(2131232247, 0);
                this.T = do2Var2;
                do2Var2.I = 1.05f;
                do2Var2.J = 1.05f;
            }
            spannableStringBuilder.setSpan(do2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            c61Var.setVisibility(0);
            c61Var.i(spannableStringBuilder, true, true);
            c61Var.d.r(false, false);
            c61Var.g(null, true);
            c61Var.setOnClickListener(new View.OnClickListener(this) {
                public final yl8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yl8 yl8Var = this.b;
                    switch (b) {
                        case 0:
                            yl8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            yl8Var.I.setLoading(true);
                            yl8Var.a(true);
                            return;
                        default:
                            yl8Var.I.setLoading(true);
                            yl8Var.a(false);
                            return;
                    }
                }
            });
            if (this.d != null) {
                textView3.setVisibility(0);
                TLRPC.SearchPostsFlood searchPostsFlood2 = this.d;
                int i7 = searchPostsFlood2.remains;
                if (i7 < 1) {
                    i7 = searchPostsFlood2.total_daily;
                }
                textView3.setText(nd6.H(',', "SearchPostsFreeSearches", i7));
                return;
            }
            textView3.setVisibility(8);
        } else {
            df0Var.setVisibility(8);
            textView2.setText(nd6.M0(2131745409, null));
            textView.setText(nd6.M0(2131745410, null));
            c61Var.setVisibility(8);
            if (this.d != null) {
                textView3.setVisibility(0);
                TLRPC.SearchPostsFlood searchPostsFlood3 = this.d;
                int i8 = searchPostsFlood3.remains;
                if (i8 < 1) {
                    i8 = searchPostsFlood3.total_daily;
                }
                textView3.setText(nd6.H(',', "SearchPostsFreeSearches", i8));
                return;
            }
            textView3.setVisibility(8);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.d == null) {
            b(null);
        }
        if (!this.Q) {
            this.Q = true;
            ye7.f1().edit().putInt("searchpostsnew", ye7.f1().getInt("searchpostsnew", 0) + 1).apply();
            e0b.v(this.b, false).m();
        }
    }

    @Override
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    public void setKeyboardHeight(int i) {
        this.E.animate().translationY((-i) / 2.0f).setDuration(250L).setInterpolator(hb.w).start();
    }
}
