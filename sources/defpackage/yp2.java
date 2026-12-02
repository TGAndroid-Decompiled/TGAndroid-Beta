package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yp2 extends e implements ta4 {
    public final cn0 a;
    public long b;
    public FrameLayout c;
    public qfc d;
    public k02 e;
    public LinearLayout f;
    public a61 h;
    public a61 n;
    public t8b r;
    public TLRPC.ChatFull s;
    public vq2 w;
    public int x;

    public yp2(Bundle bundle) {
        super(bundle);
        this.a = new cn0(0, this, j63.h, 320L, false);
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        int i2;
        float f3 = 1.0f - f;
        this.f.setAlpha(f3);
        LinearLayout linearLayout = this.f;
        int i3 = 8;
        if (f3 > 0.0f) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        this.r.setAlpha(f);
        t8b t8bVar = this.r;
        if (f > 0.0f) {
            i3 = 0;
        }
        t8bVar.setVisibility(i3);
    }

    public final void Z(int i) {
        this.d.setPadding(0, 0, 0, ol.M(60.0f) + i);
        this.f.setPadding(ol.M(7.0f), 0, ol.M(7.0f), ol.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(ol.M(72.0f) + i);
    }

    public final void a0(cec cecVar) {
        Object obj = cecVar.H;
        if (obj instanceof tp2) {
            tp2 tp2Var = (tp2) obj;
            long j = tp2Var.a;
            TLRPC.Chat M0 = zg7.s1(this.currentAccount).M0(Long.valueOf(-j));
            TLRPC.User X1 = zg7.s1(this.currentAccount).X1(Long.valueOf(j));
            if (X1 != null) {
                presentFragment(bw1.ga(X1.id));
            } else if (!ne2.t0(M0) && !ne2.j0(M0)) {
                new op2(getParentActivity(), M0, new xb2(this, tp2Var, (byte) 20)).show();
            } else {
                presentFragment(bw1.ga(-M0.id));
            }
        }
    }

    @Override
    public final View createView(Context context) {
        boolean z = true;
        setHasOwnBackground(true);
        vq2 vq2Var = new vq2(getParentActivity(), this.resourceProvider, b41.b0(this), this.currentAccount, this.b);
        this.w = vq2Var;
        vq2Var.h = new if9(this, (byte) 20);
        vq2Var.d();
        this.w.e();
        this.actionBar.setBackButtonDrawable(new de0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 2));
        this.actionBar.setTitle(pf6.M0(2131751852, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = xtb.a7;
        vub.h(i, null, frameLayout);
        qfc qfcVar = new qfc(this, new ba2(this, (byte) 9), new wp2(this), new k32(this, (byte) 28));
        this.d = qfcVar;
        qfcVar.setClipToPadding(false);
        qfc qfcVar2 = this.d;
        qfcVar2.g3.r = false;
        qfcVar2.y1();
        this.d.j(new y(this, (byte) 29));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, tye.c(-1.0f, -1));
        k02 k02Var = new k02(context);
        this.e = k02Var;
        k02Var.setupColorKey(i);
        this.e.setFadeZoneBottom(ol.M(72.0f));
        this.e.setFadeHeightBottom(ol.M(24.0f));
        this.c.addView(this.e, tye.g());
        this.c.addView(this.actionBar, tye.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(ol.M(7.0f), 0, ol.M(7.0f), ol.M(12.0f));
        a61 a61Var = new a61(this.resourceProvider, context, true);
        this.n = a61Var;
        a61Var.e();
        a61 a61Var2 = this.n;
        int f = lo2.f(0.125f, getThemedColor(xtb.d6), getThemedColor(xtb.G6));
        this.x = f;
        a61Var2.setColor(f);
        this.n.setText(pf6.M0(2131751857, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final yp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yp2 yp2Var = this.b;
                switch (b) {
                    case 0:
                        yp2Var.w.f(false, true);
                        return;
                    default:
                        yp2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.n, tye.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        a61 a61Var3 = new a61(this.resourceProvider, context, true);
        this.h = a61Var3;
        a61Var3.setText(pf6.M0(2131751859, null));
        this.h.f();
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final yp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yp2 yp2Var = this.b;
                switch (b) {
                    case 0:
                        yp2Var.w.f(false, true);
                        return;
                    default:
                        yp2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.h, tye.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, tye.e(-1, -2, 80));
        t8b t8bVar = new t8b(getParentActivity(), null, 16, this.resourceProvider);
        this.r = t8bVar;
        t8bVar.d.setText(pf6.M0(2131747943, null));
        this.r.e.setText(pf6.M0(2131747942, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, tye.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        Z(0);
        FrameLayout frameLayout2 = this.c;
        wp2 wp2Var = new wp2(this);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(frameLayout2, wp2Var);
        setBulletinDelegate(new nz((byte) 6));
        FrameLayout frameLayout3 = this.c;
        this.fragmentView = frameLayout3;
        return frameLayout3;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("community_id", 0L);
        getMessagesController().M0(Long.valueOf(this.b));
        this.s = getMessagesController().N0(this.b);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        vq2 vq2Var = this.w;
        tq2 tq2Var = vq2Var.i;
        if (tq2Var != null) {
            tq2Var.run();
        }
        vq2Var.i = null;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = lo2.f(0.125f, getThemedColor(xtb.d6), getThemedColor(xtb.G6));
            a61 a61Var = this.n;
            if (a61Var != null && f != this.x) {
                this.x = f;
                a61Var.setColor(f);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void G(float f, int i) {
    }
}
