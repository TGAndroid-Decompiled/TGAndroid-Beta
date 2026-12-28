package defpackage;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class zr8 extends FrameLayout {
    public final t1 H;
    public final cg0 I;
    public final TextView J;
    public final TextView K;
    public final v61 L;
    public final TextView M;
    public boolean N;
    public int O;
    public int P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public so2 V;
    public so2 W;
    public final e a;
    public yl a0;
    public final int b;
    public final so2[] b0;
    public final t4f c;
    public final wr8 c0;
    public lmc d;
    public final ArrayList e;
    public int f;
    public boolean h;
    public final ArrayList n;
    public int r;
    public boolean s;
    public boolean w;
    public String x;
    public final FrameLayout y;

    public zr8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.O = -1;
        this.P = 0;
        this.S = -1;
        this.b0 = new so2[1];
        this.c0 = new wr8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        t4f t4fVar = new t4f(activity, currentAccount, 0, false, new xq8(this, (byte) 3), new e58(this, (byte) 17), null, null);
        this.c = t4fVar;
        t4fVar.l(new rk1(this, eVar, (byte) 8));
        addView(t4fVar, nqh.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        t1 t1Var = new t1((byte) 10, activity, false);
        this.H = t1Var;
        t1Var.setOrientation(1);
        frameLayout.addView(t1Var, nqh.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        cg0 cg0Var = new cg0(activity);
        this.I = cg0Var;
        cg0Var.setVisibility(8);
        t1Var.addView(cg0Var, nqh.t(130, 130, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.J = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        t1Var.addView(textView, nqh.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.K = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        t1Var.addView(textView2, nqh.t(-2, -2, 1, 0, 9, 0, 0));
        v61 v61Var = new v61(null, activity, true);
        v61Var.setRoundRadius(24);
        this.L = v61Var;
        t1Var.addView(v61Var, nqh.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.M = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        t1Var.addView(textView3, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, nqh.e(-1, -1, 119));
        t4fVar.setHideIfEmpty(false);
        t4fVar.setEmptyView(frameLayout);
        t4fVar.a2 = true;
        t4fVar.b2 = false;
        c();
        d();
    }

    public final void a(boolean z) {
        long j;
        lmc lmcVar;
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
            gj7 w1 = gj7.w1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            ?? tLMethod = new TLMethod();
            String str = this.x;
            if (str == null) {
                str = "";
            }
            tLMethod.query = str;
            tLMethod.limit = 30;
            if (isEmpty) {
                ArrayList arrayList = this.e;
                if (!arrayList.isEmpty()) {
                    xa7 xa7Var = (xa7) h50.g(1, arrayList);
                    tLMethod.offset_rate = this.f;
                    tLMethod.offset_id = xa7Var.Q1();
                    tLMethod.offset_peer = w1.p1(xa7Var.k.peer_id);
                } else {
                    tLMethod.offset_peer = new TLObject();
                }
            } else {
                ArrayList arrayList2 = this.n;
                if (!arrayList2.isEmpty()) {
                    xa7 xa7Var2 = (xa7) h50.g(1, arrayList2);
                    tLMethod.offset_rate = this.r;
                    tLMethod.offset_id = xa7Var2.Q1();
                    tLMethod.offset_peer = w1.p1(xa7Var2.k.peer_id);
                } else {
                    tLMethod.offset_peer = new TLObject();
                }
            }
            if (z && (lmcVar = this.d) != null) {
                tLMethod.flags |= 4;
                j = lmcVar.stars_amount;
                tLMethod.allow_paid_stars = j;
            } else {
                j = 0;
            }
            this.O = connectionsManager.sendRequest(tLMethod, new g30(this, w1, isEmpty, (krd) tLMethod, z, j, connectionsManager), 1024);
            d();
            this.c.j3.O(true);
        }
    }

    public final void b(String str) {
        boolean z;
        int i = this.S;
        int i2 = this.b;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.S, true);
            this.S = -1;
        }
        if (!this.Q) {
            if (this.U && (!this.n.isEmpty() || !this.s)) {
                z = true;
            } else {
                z = false;
            }
            this.R = z;
        }
        this.Q = true;
        ?? tLMethod = new TLMethod();
        if (!TextUtils.isEmpty(str)) {
            tLMethod.query = str;
        }
        this.S = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new wj5(this, (byte) 16));
    }

    public final void c() {
        this.y.setBackgroundColor(aje.v0(null, aje.X5, false));
        this.J.setTextColor(aje.v0(null, aje.A6, false));
        int i = aje.s6;
        this.M.setTextColor(aje.v0(null, i, false));
        this.K.setTextColor(aje.v0(null, i, false));
        t4f t4fVar = this.c;
        t4fVar.setAdapter(null);
        t4fVar.setAdapter(t4fVar.j3);
        if (this.a0 != null) {
            this.a0 = null;
            d();
        }
    }

    public final void d() {
        lmc lmcVar;
        String str;
        Object valueOf;
        Object valueOf2;
        wr8 wr8Var = this.c0;
        nm.r(wr8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = b6f.h(i).p();
        TextView textView = this.K;
        TextView textView2 = this.J;
        cg0 cg0Var = this.I;
        TextView textView3 = this.M;
        v61 v61Var = this.L;
        if (!p) {
            cg0Var.setVisibility(8);
            textView2.setText(ki6.M0(2131745275, null));
            textView.setText(ki6.M0(2131745276, null));
            v61Var.setVisibility(0);
            v61Var.i(ki6.M0(2131745290, null), true, true);
            v61Var.g(null, true);
            v61Var.setOnClickListener(new View.OnClickListener(this) {
                public final zr8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    zr8 zr8Var = this.b;
                    switch (b) {
                        case 0:
                            zr8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            zr8Var.L.setLoading(true);
                            zr8Var.a(true);
                            return;
                        default:
                            zr8Var.L.setLoading(true);
                            zr8Var.a(false);
                            return;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(ki6.M0(2131745277, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (cg0Var.getImageReceiver().W == null) {
                cg0Var.setImageDrawable(new pa9(2131624332, nm.M(130.0f), nm.M(130.0f)));
            }
            cg0Var.setVisibility(0);
            textView2.setText(ki6.M0(2131745279, null));
            textView.setText(ki6.a0(null, null, 2131745278, TextUtils.ellipsize(this.x, textView.getPaint(), nm.M(100.0f), TextUtils.TruncateAt.END)));
            v61Var.setVisibility(8);
            textView3.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.x) && (lmcVar = this.d) != null && (lmcVar.flags & 2) != 0 && currentTime < lmcVar.wait_till) {
            cg0Var.setVisibility(8);
            textView2.setText(ki6.M0(2131745283, null));
            textView.setText(ki6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            v61Var.setVisibility(0);
            v61Var.i(s7b.c1(ki6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.b0), true, true);
            if (i3 > 0) {
                str = mq1.o(i3, ":");
            } else {
                str = "";
            }
            StringBuilder sb = new StringBuilder(str);
            if (i5 < 10) {
                valueOf = emb.j(i5, "0");
            } else {
                valueOf = Integer.valueOf(i5);
            }
            sb.append(valueOf);
            sb.append(":");
            if (i6 < 10) {
                valueOf2 = emb.j(i6, "0");
            } else {
                valueOf2 = Integer.valueOf(i6);
            }
            sb.append(valueOf2);
            v61Var.g(ki6.a0(null, null, 2131745289, sb.toString()), true);
            v61Var.e.r(false, true);
            v61Var.setOnClickListener(new View.OnClickListener(this) {
                public final zr8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    zr8 zr8Var = this.b;
                    switch (b) {
                        case 0:
                            zr8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            zr8Var.L.setLoading(true);
                            zr8Var.a(true);
                            return;
                        default:
                            zr8Var.L.setLoading(true);
                            zr8Var.a(false);
                            return;
                    }
                }
            });
            nm.i3(wr8Var, 1000L);
            textView3.setVisibility(8);
        } else if (arrayList.isEmpty() && !this.w && !TextUtils.isEmpty(this.x)) {
            cg0Var.setVisibility(8);
            textView2.setText(ki6.M0(2131745275, null));
            textView.setText(ki6.M0(2131745276, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
            if (this.V == null) {
                so2 so2Var = new so2(2131232773, 0);
                this.V = so2Var;
                so2Var.L = 0.79f;
                so2Var.M = 0.79f;
            }
            if (this.a0 == null) {
                this.a0 = new yl((byte) 3, aje.s(aje.v0(null, aje.xi, false), aje.q1(0.75f, aje.v0(null, aje.Bi, false))), false);
            }
            spannableStringBuilder.setSpan(this.V, 0, 1, 0);
            spannableStringBuilder.append((CharSequence) ki6.M0(2131745294, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(TextUtils.ellipsize(this.x, v61Var.getTextPaint(), nm.M(100.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.setSpan(this.a0, length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " >");
            so2 so2Var2 = this.W;
            if (so2Var2 == null) {
                so2Var2 = new so2(2131232256, 0);
                this.W = so2Var2;
                so2Var2.L = 1.05f;
                so2Var2.M = 1.05f;
            }
            spannableStringBuilder.setSpan(so2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            v61Var.setVisibility(0);
            v61Var.i(spannableStringBuilder, true, true);
            v61Var.d.r(false, false);
            v61Var.g(null, true);
            v61Var.setOnClickListener(new View.OnClickListener(this) {
                public final zr8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    zr8 zr8Var = this.b;
                    switch (b) {
                        case 0:
                            zr8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            zr8Var.L.setLoading(true);
                            zr8Var.a(true);
                            return;
                        default:
                            zr8Var.L.setLoading(true);
                            zr8Var.a(false);
                            return;
                    }
                }
            });
            if (this.d != null) {
                textView3.setVisibility(0);
                lmc lmcVar2 = this.d;
                int i7 = lmcVar2.remains;
                if (i7 < 1) {
                    i7 = lmcVar2.total_daily;
                }
                textView3.setText(ki6.H(',', "SearchPostsFreeSearches", i7));
                return;
            }
            textView3.setVisibility(8);
        } else {
            cg0Var.setVisibility(8);
            textView2.setText(ki6.M0(2131745275, null));
            textView.setText(ki6.M0(2131745276, null));
            v61Var.setVisibility(8);
            if (this.d != null) {
                textView3.setVisibility(0);
                lmc lmcVar3 = this.d;
                int i8 = lmcVar3.remains;
                if (i8 < 1) {
                    i8 = lmcVar3.total_daily;
                }
                textView3.setText(ki6.H(',', "SearchPostsFreeSearches", i8));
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
        if (!this.T) {
            this.T = true;
            gj7.g1().edit().putInt("searchpostsnew", gj7.g1().getInt("searchpostsnew", 0) + 1).apply();
            o5b.v(this.b, false).m();
        }
    }

    @Override
    public final void requestLayout() {
        if (this.N) {
            return;
        }
        super.requestLayout();
    }

    public void setKeyboardHeight(int i) {
        this.H.animate().translationY((-i) / 2.0f).setDuration(250L).setInterpolator(ib.w).start();
    }
}
