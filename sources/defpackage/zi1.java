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
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class zi1 extends FrameLayout {
    public int H;
    public final xi1 I;
    public final bn9 J;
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
    public final njb c;
    public TL_stories.TL_premium_boostsStatus d;
    public final f6c e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public zi1(njb njbVar, long j, f6c f6cVar) {
        super(njbVar.getParentActivity());
        int i = ztc.w0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.H = 0;
        xi1 xi1Var = new xi1(this);
        this.I = xi1Var;
        this.N = "";
        this.O = "";
        this.P = (byte) 5;
        this.Q = (byte) 5;
        this.c = njbVar;
        Activity parentActivity = njbVar.getParentActivity();
        this.e = f6cVar;
        this.a = j;
        this.M = ep7.s1(i).M0(Long.valueOf(-j));
        bn9 bn9Var = new bn9(parentActivity, null);
        this.J = bn9Var;
        bn9Var.setSections(true);
        bn9Var.setCaptureSectionsDecoratorAllowed(true);
        bn9Var.setLayoutManager(new ug6());
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        bn9Var.setItemAnimator(pg3Var);
        bn9Var.setClipToPadding(false);
        bn9Var.setOnItemClickListener(new vi1(this, parentActivity, j, f6cVar, njbVar));
        addView(bn9Var);
        ep7.s1(i).G0().a(j, new di2(this, (byte) 13));
        bn9Var.setAdapter(xi1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        imageView.setAutoRepeat(true);
        imageView.f(2131624239, 120, 120, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        int i2 = j6c.xj;
        m7c.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(on6.M0(2131748459, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = j6c.yj;
        m7c.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(on6.M0(2131748458, null));
        textView2.setGravity(1);
        this.L.addView((View) imageView, zdf.t(120, 120, 1, 0, 0, 0, 20));
        this.L.addView(textView, zdf.t(-2, -2, 1, 0, 0, 0, 10));
        this.L.addView(textView2, zdf.r(-2, -2, 1));
        addView(this.L, zdf.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.L.setAlpha(0.0f);
        this.L.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        afb.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, wi1 wi1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.Q;
        tL_premium_getBoostsList.offset = this.N;
        int i = this.b;
        tL_premium_getBoostsList.peer = ep7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new ep0(this, countDownLatch, wi1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, wi1 wi1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.P;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.O;
        int i = this.b;
        tL_premium_getBoostsList.peer = ep7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new ep0(this, countDownLatch, wi1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.K) {
            return;
        }
        this.K = true;
        if (bool == null) {
            Utilities.e.b(new wi1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new wi1(this, (byte) 1));
        } else {
            a(null, new wi1(this, (byte) 2));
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
            this.y.add(new yi1(1, on6.M0(2131744419, null)));
            this.y.add(new na(0, false));
            this.y.add(new na(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new yi1(12, on6.M0(2131753311, null)));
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
                this.y.add(new yi1(6, on6.M0(2131753273, null)));
            }
            this.y.add(new yi1(13, on6.M0(2131753593, null)));
            int i4 = 2131753591;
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
                        arrayList3.add(new yi1(boost, z3, this.H));
                    }
                    boolean z5 = this.r;
                    ArrayList arrayList4 = this.y;
                    if (z5) {
                        arrayList4.add(new na(9, true));
                    } else {
                        arrayList4.add(new na(7, false));
                    }
                    ArrayList arrayList5 = this.y;
                    if (dg2.V(this.M)) {
                        i4 = 2131753592;
                    }
                    arrayList5.add(new yi1(6, on6.M0(i4, null)));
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
                    arrayList6.add(new yi1(boost2, z2, this.H));
                }
                boolean z6 = this.w;
                ArrayList arrayList7 = this.y;
                if (z6) {
                    arrayList7.add(new na(9, true));
                } else {
                    arrayList7.add(new na(7, false));
                }
                ArrayList arrayList8 = this.y;
                if (dg2.V(this.M)) {
                    i4 = 2131753592;
                }
                arrayList8.add(new yi1(6, on6.M0(i4, null)));
            }
            this.y.add(new yi1(1, on6.M0(2131748596, null)));
            this.y.add(new yi1(3, this.d.boost_url));
            if (ep7.s1(this.b).q4.Y1.f && dg2.N(this.M)) {
                ArrayList arrayList9 = this.y;
                if (dg2.V(this.M)) {
                    i = 2131753256;
                } else {
                    i = 2131753255;
                }
                arrayList9.add(new yi1(6, on6.M0(i, null)));
                this.y.add(new na(10, true));
                ArrayList arrayList10 = this.y;
                if (dg2.V(this.M)) {
                    i2 = 2131753490;
                } else {
                    i2 = 2131753489;
                }
                arrayList10.add(new yi1(6, on6.M0(i2, null)));
            }
        }
        xi1 xi1Var = this.I;
        if (z) {
            xi1Var.E(arrayList, this.y);
        } else {
            xi1Var.f();
        }
    }
}
