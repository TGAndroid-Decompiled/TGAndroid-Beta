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
public final class xm8 extends FrameLayout {
    public final u1 E;
    public final de0 F;
    public final TextView G;
    public final TextView H;
    public final d51 I;
    public final TextView J;
    public boolean K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public boolean R;
    public gn2 S;
    public gn2 T;
    public sk U;
    public final gn2[] V;
    public final um8 W;
    public final e a;
    public final int b;
    public final odc c;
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

    public xm8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.L = -1;
        this.M = 0;
        this.P = -1;
        this.V = new gn2[1];
        this.W = new um8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        odc odcVar = new odc(activity, currentAccount, 0, false, new wl8(this, (byte) 2), new o28(this, (byte) 13), null, null);
        this.c = odcVar;
        odcVar.j(new dj1(this, eVar, (byte) 7));
        addView(odcVar, rwe.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        u1 u1Var = new u1((byte) 7, activity, false);
        this.E = u1Var;
        u1Var.setOrientation(1);
        frameLayout.addView(u1Var, rwe.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        de0 de0Var = new de0(activity);
        this.F = de0Var;
        de0Var.setVisibility(8);
        u1Var.addView(de0Var, rwe.t(130, 130, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.G = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        u1Var.addView(textView, rwe.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.H = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        u1Var.addView(textView2, rwe.t(-2, -2, 1, 0, 9, 0, 0));
        d51 d51Var = new d51(null, activity, true);
        d51Var.setRoundRadius(24);
        this.I = d51Var;
        u1Var.addView(d51Var, rwe.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.J = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        u1Var.addView(textView3, rwe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, rwe.e(-1, -1, 119));
        odcVar.setHideIfEmpty(false);
        odcVar.setEmptyView(frameLayout);
        odcVar.X1 = true;
        odcVar.Y1 = false;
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
            ef7 s1 = ef7.s1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
            tL_channels_searchPosts.flags |= 2;
            tL_channels_searchPosts.query = this.x;
            tL_channels_searchPosts.limit = 30;
            if (isEmpty) {
                ArrayList arrayList = this.e;
                if (!arrayList.isEmpty()) {
                    a77 a77Var = (a77) b00.g(1, arrayList);
                    tL_channels_searchPosts.offset_rate = this.f;
                    tL_channels_searchPosts.offset_id = a77Var.L1();
                    tL_channels_searchPosts.offset_peer = s1.m1(a77Var.k.peer_id);
                } else {
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            } else {
                ArrayList arrayList2 = this.n;
                if (!arrayList2.isEmpty()) {
                    a77 a77Var2 = (a77) b00.g(1, arrayList2);
                    tL_channels_searchPosts.offset_rate = this.r;
                    tL_channels_searchPosts.offset_id = a77Var2.L1();
                    tL_channels_searchPosts.offset_peer = s1.m1(a77Var2.k.peer_id);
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
            this.L = connectionsManager.sendRequest(tL_channels_searchPosts, new e10(this, s1, isEmpty, tL_channels_searchPosts, z, j, connectionsManager), 1024);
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
        this.y.setBackgroundColor(xrb.w0(null, xrb.d6, false));
        this.G.setTextColor(xrb.w0(null, xrb.G6, false));
        int i = xrb.y6;
        this.J.setTextColor(xrb.w0(null, i, false));
        this.H.setTextColor(xrb.w0(null, i, false));
        odc odcVar = this.c;
        odcVar.setAdapter(null);
        odcVar.setAdapter(odcVar.g3);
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
        um8 um8Var = this.W;
        hl.r(um8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = wec.h(i).p();
        TextView textView = this.H;
        TextView textView2 = this.G;
        de0 de0Var = this.F;
        TextView textView3 = this.J;
        d51 d51Var = this.I;
        if (!p) {
            de0Var.setVisibility(8);
            textView2.setText(xd6.M0(2131745433, null));
            textView.setText(xd6.M0(2131745434, null));
            d51Var.setVisibility(0);
            d51Var.i(xd6.M0(2131745448, null), true, true);
            d51Var.g(null, true);
            d51Var.setOnClickListener(new View.OnClickListener(this) {
                public final xm8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    xm8 xm8Var = this.b;
                    switch (b) {
                        case 0:
                            xm8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            xm8Var.I.setLoading(true);
                            xm8Var.a(true);
                            return;
                        default:
                            xm8Var.I.setLoading(true);
                            xm8Var.a(false);
                            return;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(xd6.M0(2131745435, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (de0Var.getImageReceiver().T == null) {
                de0Var.setImageDrawable(new p59(2131624317, hl.M(130.0f), hl.M(130.0f)));
            }
            de0Var.setVisibility(0);
            textView2.setText(xd6.M0(2131745437, null));
            textView.setText(xd6.a0(null, null, 2131745436, TextUtils.ellipsize(this.x, textView.getPaint(), hl.M(100.0f), TextUtils.TruncateAt.END)));
            d51Var.setVisibility(8);
            textView3.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.x) && (searchPostsFlood = this.d) != null && (searchPostsFlood.flags & 2) != 0 && currentTime < searchPostsFlood.wait_till) {
            de0Var.setVisibility(8);
            textView2.setText(xd6.M0(2131745441, null));
            textView.setText(xd6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            d51Var.setVisibility(0);
            d51Var.i(h3b.T0(xd6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.V), true, true);
            if (i3 > 0) {
                str = dp1.n(i3, ":");
            } else {
                str = "";
            }
            StringBuilder sb = new StringBuilder(str);
            if (i5 < 10) {
                valueOf = jl9.j(i5, "0");
            } else {
                valueOf = Integer.valueOf(i5);
            }
            sb.append(valueOf);
            sb.append(":");
            if (i6 < 10) {
                valueOf2 = jl9.j(i6, "0");
            } else {
                valueOf2 = Integer.valueOf(i6);
            }
            sb.append(valueOf2);
            d51Var.g(xd6.a0(null, null, 2131745447, sb.toString()), true);
            d51Var.e.r(false, true);
            d51Var.setOnClickListener(new View.OnClickListener(this) {
                public final xm8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    xm8 xm8Var = this.b;
                    switch (b) {
                        case 0:
                            xm8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            xm8Var.I.setLoading(true);
                            xm8Var.a(true);
                            return;
                        default:
                            xm8Var.I.setLoading(true);
                            xm8Var.a(false);
                            return;
                    }
                }
            });
            hl.e3(um8Var, 1000L);
            textView3.setVisibility(8);
        } else if (arrayList.isEmpty() && !this.w && !TextUtils.isEmpty(this.x)) {
            de0Var.setVisibility(8);
            textView2.setText(xd6.M0(2131745433, null));
            textView.setText(xd6.M0(2131745434, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
            if (this.S == null) {
                gn2 gn2Var = new gn2(2131232760, 0);
                this.S = gn2Var;
                gn2Var.I = 0.79f;
                gn2Var.J = 0.79f;
            }
            if (this.U == null) {
                this.U = new sk((byte) 3, xrb.v(xrb.w0(null, xrb.Fi, false), xrb.p1(0.75f, xrb.w0(null, xrb.Ji, false))), false);
            }
            spannableStringBuilder.setSpan(this.S, 0, 1, 0);
            spannableStringBuilder.append((CharSequence) xd6.M0(2131745452, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(TextUtils.ellipsize(this.x, d51Var.getTextPaint(), hl.M(100.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.setSpan(this.U, length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " >");
            gn2 gn2Var2 = this.T;
            if (gn2Var2 == null) {
                gn2Var2 = new gn2(2131232249, 0);
                this.T = gn2Var2;
                gn2Var2.I = 1.05f;
                gn2Var2.J = 1.05f;
            }
            spannableStringBuilder.setSpan(gn2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            d51Var.setVisibility(0);
            d51Var.i(spannableStringBuilder, true, true);
            d51Var.d.r(false, false);
            d51Var.g(null, true);
            d51Var.setOnClickListener(new View.OnClickListener(this) {
                public final xm8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    xm8 xm8Var = this.b;
                    switch (b) {
                        case 0:
                            xm8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            xm8Var.I.setLoading(true);
                            xm8Var.a(true);
                            return;
                        default:
                            xm8Var.I.setLoading(true);
                            xm8Var.a(false);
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
                textView3.setText(xd6.H(',', "SearchPostsFreeSearches", i7));
                return;
            }
            textView3.setVisibility(8);
        } else {
            de0Var.setVisibility(8);
            textView2.setText(xd6.M0(2131745433, null));
            textView.setText(xd6.M0(2131745434, null));
            d51Var.setVisibility(8);
            if (this.d != null) {
                textView3.setVisibility(0);
                TLRPC.SearchPostsFlood searchPostsFlood3 = this.d;
                int i8 = searchPostsFlood3.remains;
                if (i8 < 1) {
                    i8 = searchPostsFlood3.total_daily;
                }
                textView3.setText(xd6.H(',', "SearchPostsFreeSearches", i8));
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
            ef7.e1().edit().putInt("searchpostsnew", ef7.e1().getInt("searchpostsnew", 0) + 1).apply();
            e1b.v(this.b, false).m();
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
