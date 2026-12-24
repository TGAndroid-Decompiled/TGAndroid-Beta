package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_premium_getBoostsList;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class xj1 extends FrameLayout {
    public int H;
    public final vj1 I;
    public final uo9 J;
    public boolean K;
    public final LinearLayout L;
    public final TLRPC.Chat M;
    public String N;
    public String O;
    public byte P;
    public byte Q;
    public int R;
    public int S;
    public final long a;
    public final int b;
    public final llb c;
    public TL_stories.TL_premium_boostsStatus d;
    public final h8c e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public xj1(llb llbVar, long j, h8c h8cVar) {
        super(llbVar.getParentActivity());
        int i = hwc.w0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.H = 0;
        vj1 vj1Var = new vj1(this);
        this.I = vj1Var;
        this.N = "";
        this.O = "";
        this.P = (byte) 5;
        this.Q = (byte) 5;
        this.c = llbVar;
        Activity parentActivity = llbVar.getParentActivity();
        this.e = h8cVar;
        this.a = j;
        this.M = pq7.v1(i).N0(Long.valueOf(-j));
        uo9 uo9Var = new uo9(parentActivity, null);
        this.J = uo9Var;
        uo9Var.setSections(true);
        uo9Var.setCaptureSectionsDecoratorAllowed(true);
        uo9Var.setLayoutManager(new di6());
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        uo9Var.setItemAnimator(th3Var);
        uo9Var.setClipToPadding(false);
        uo9Var.setOnItemClickListener(new tj1(this, parentActivity, j, h8cVar, llbVar));
        addView(uo9Var);
        pq7.v1(i).H0().a(j, new hj2(this, (byte) 13));
        uo9Var.setAdapter(vj1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        imageView.setAutoRepeat(true);
        imageView.f(2131624240, 120, 120, null);
        imageView.d();
        TextView k = dg9.k(context, 1, 20.0f);
        k.setTypeface(cn.o());
        int i2 = l8c.xj;
        n9c.X(k, i2, null);
        k.setTag(Integer.valueOf(i2));
        k.setText(xo6.M0(2131748413, null));
        k.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        int i3 = l8c.yj;
        n9c.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(xo6.M0(2131748412, null));
        textView.setGravity(1);
        this.L.addView((View) imageView, mgf.t(120, 120, 1, 0, 0, 0, 20));
        this.L.addView(k, mgf.t(-2, -2, 1, 0, 0, 0, 10));
        this.L.addView(textView, mgf.r(-2, -2, 1));
        addView(this.L, mgf.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.L.setAlpha(0.0f);
        this.L.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        ygb.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, uj1 uj1Var) {
        TLMethod_premium_getBoostsList tLMethod_premium_getBoostsList = new TLMethod_premium_getBoostsList();
        tLMethod_premium_getBoostsList.limit = this.Q;
        tLMethod_premium_getBoostsList.offset = this.N;
        int i = this.b;
        tLMethod_premium_getBoostsList.peer = pq7.v1(i).m1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_premium_getBoostsList, new eq0(this, countDownLatch, uj1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, uj1 uj1Var) {
        TLMethod_premium_getBoostsList tLMethod_premium_getBoostsList = new TLMethod_premium_getBoostsList();
        tLMethod_premium_getBoostsList.limit = this.P;
        tLMethod_premium_getBoostsList.gifts = true;
        tLMethod_premium_getBoostsList.offset = this.O;
        int i = this.b;
        tLMethod_premium_getBoostsList.peer = pq7.v1(i).m1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_premium_getBoostsList, new eq0(this, countDownLatch, uj1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.K) {
            return;
        }
        this.K = true;
        if (bool == null) {
            Utilities.e.b(new uj1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new uj1(this, (byte) 1));
        } else {
            a(null, new uj1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        boolean z2;
        int i;
        int i2;
        boolean z3;
        boolean z4;
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new na(4, false));
            this.y.add(new wj1(1, xo6.M0(2131744345, null)));
            this.y.add(new na(0, false));
            this.y.add(new na(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new wj1(12, xo6.M0(2131753279, null)));
                for (int i3 = 0; i3 < this.d.prepaid_giveaways.size(); i3++) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i3);
                    ArrayList arrayList2 = this.y;
                    if (i3 == this.d.prepaid_giveaways.size() - 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ?? naVar = new na(11, true);
                    naVar.e = prepaidGiveaway;
                    naVar.f = z4;
                    arrayList2.add(naVar);
                }
                this.y.add(new wj1(6, xo6.M0(2131753241, null)));
            }
            this.y.add(new wj1(13, xo6.M0(2131753561, null)));
            int i4 = 2131753559;
            if (this.H == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new na(8, false));
                    this.y.add(new na(2, false));
                } else {
                    for (int i5 = 0; i5 < this.h.size(); i5++) {
                        ArrayList arrayList3 = this.y;
                        TL_stories.Boost boost = (TL_stories.Boost) this.h.get(i5);
                        if (i5 == this.h.size() - 1 && !this.r) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        arrayList3.add(new wj1(boost, z3, this.H));
                    }
                    boolean z5 = this.r;
                    ArrayList arrayList4 = this.y;
                    if (z5) {
                        arrayList4.add(new na(9, true));
                    } else {
                        arrayList4.add(new na(7, false));
                    }
                    ArrayList arrayList5 = this.y;
                    if (hh2.V(this.M)) {
                        i4 = 2131753560;
                    }
                    arrayList5.add(new wj1(6, xo6.M0(i4, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new na(8, false));
                this.y.add(new na(2, false));
            } else {
                for (int i6 = 0; i6 < this.n.size(); i6++) {
                    ArrayList arrayList6 = this.y;
                    TL_stories.Boost boost2 = (TL_stories.Boost) this.n.get(i6);
                    if (i6 == this.n.size() - 1 && !this.w) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList6.add(new wj1(boost2, z2, this.H));
                }
                boolean z6 = this.w;
                ArrayList arrayList7 = this.y;
                if (z6) {
                    arrayList7.add(new na(9, true));
                } else {
                    arrayList7.add(new na(7, false));
                }
                ArrayList arrayList8 = this.y;
                if (hh2.V(this.M)) {
                    i4 = 2131753560;
                }
                arrayList8.add(new wj1(6, xo6.M0(i4, null)));
            }
            this.y.add(new wj1(1, xo6.M0(2131748550, null)));
            this.y.add(new wj1(3, this.d.boost_url));
            if (pq7.v1(this.b).r4.d2.f && hh2.N(this.M)) {
                ArrayList arrayList9 = this.y;
                if (hh2.V(this.M)) {
                    i = 2131753224;
                } else {
                    i = 2131753223;
                }
                arrayList9.add(new wj1(6, xo6.M0(i, null)));
                this.y.add(new na(10, true));
                ArrayList arrayList10 = this.y;
                if (hh2.V(this.M)) {
                    i2 = 2131753458;
                } else {
                    i2 = 2131753457;
                }
                arrayList10.add(new wj1(6, xo6.M0(i2, null)));
            }
        }
        vj1 vj1Var = this.I;
        if (z) {
            vj1Var.E(arrayList, this.y);
        } else {
            vj1Var.f();
        }
    }
}
