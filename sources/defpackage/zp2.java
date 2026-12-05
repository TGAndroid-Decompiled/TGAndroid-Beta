package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zp2 extends e implements sa4 {
    public final dn0 a;
    public long b;
    public FrameLayout c;
    public fhc d;
    public k02 e;
    public LinearLayout f;
    public b61 h;
    public b61 n;
    public gab r;
    public TLRPC.ChatFull s;
    public wq2 w;
    public int x;

    public zp2(Bundle bundle) {
        super(bundle);
        this.a = new dn0(0, this, j63.h, 320L, false);
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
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
        gab gabVar = this.r;
        if (f > 0.0f) {
            i3 = 0;
        }
        gabVar.setVisibility(i3);
    }

    public final void Z(int i) {
        this.d.setPadding(0, 0, 0, pl.M(60.0f) + i);
        this.f.setPadding(pl.M(7.0f), 0, pl.M(7.0f), pl.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(pl.M(72.0f) + i);
    }

    public final void a0(rfc rfcVar) {
        Object obj = rfcVar.H;
        if (obj instanceof up2) {
            up2 up2Var = (up2) obj;
            long j = up2Var.a;
            TLRPC.Chat M0 = kh7.s1(this.currentAccount).M0(Long.valueOf(-j));
            TLRPC.User X1 = kh7.s1(this.currentAccount).X1(Long.valueOf(j));
            if (X1 != null) {
                presentFragment(bw1.ga(X1.id));
            } else if (!ne2.t0(M0) && !ne2.j0(M0)) {
                new pp2(getParentActivity(), M0, new xb2(this, up2Var, (byte) 20)).show();
            } else {
                presentFragment(bw1.ga(-M0.id));
            }
        }
    }

    @Override
    public final View createView(Context context) {
        boolean z = true;
        setHasOwnBackground(true);
        wq2 wq2Var = new wq2(getParentActivity(), this.resourceProvider, c41.b0(this), this.currentAccount, this.b);
        this.w = wq2Var;
        wq2Var.h = new ng9(this, (byte) 21);
        wq2Var.d();
        this.w.e();
        this.actionBar.setBackButtonDrawable(new ee0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 2));
        this.actionBar.setTitle(ag6.M0(2131751852, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = lvb.a7;
        jwb.h(i, null, frameLayout);
        fhc fhcVar = new fhc(this, new ba2(this, (byte) 9), new xp2(this), new k32(this, (byte) 28));
        this.d = fhcVar;
        fhcVar.setClipToPadding(false);
        fhc fhcVar2 = this.d;
        fhcVar2.g3.r = false;
        fhcVar2.x1();
        this.d.j(new y(this, (byte) 29));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, j0f.c(-1.0f, -1));
        k02 k02Var = new k02(context);
        this.e = k02Var;
        k02Var.setupColorKey(i);
        this.e.setFadeZoneBottom(pl.M(72.0f));
        this.e.setFadeHeightBottom(pl.M(24.0f));
        this.c.addView(this.e, j0f.g());
        this.c.addView(this.actionBar, j0f.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(pl.M(7.0f), 0, pl.M(7.0f), pl.M(12.0f));
        b61 b61Var = new b61(this.resourceProvider, context, true);
        this.n = b61Var;
        b61Var.e();
        b61 b61Var2 = this.n;
        int f = mo2.f(0.125f, getThemedColor(lvb.d6), getThemedColor(lvb.G6));
        this.x = f;
        b61Var2.setColor(f);
        this.n.setText(ag6.M0(2131751857, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final zp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zp2 zp2Var = this.b;
                switch (b) {
                    case 0:
                        zp2Var.w.f(false, true);
                        return;
                    default:
                        zp2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.n, j0f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        b61 b61Var3 = new b61(this.resourceProvider, context, true);
        this.h = b61Var3;
        b61Var3.setText(ag6.M0(2131751859, null));
        this.h.f();
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final zp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zp2 zp2Var = this.b;
                switch (b) {
                    case 0:
                        zp2Var.w.f(false, true);
                        return;
                    default:
                        zp2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.h, j0f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, j0f.e(-1, -2, 80));
        gab gabVar = new gab(getParentActivity(), null, 16, this.resourceProvider);
        this.r = gabVar;
        gabVar.d.setText(ag6.M0(2131747903, null));
        this.r.e.setText(ag6.M0(2131747902, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, j0f.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        Z(0);
        FrameLayout frameLayout2 = this.c;
        xp2 xp2Var = new xp2(this);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(frameLayout2, xp2Var);
        setBulletinDelegate(new oz((byte) 6));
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
        wq2 wq2Var = this.w;
        uq2 uq2Var = wq2Var.i;
        if (uq2Var != null) {
            uq2Var.run();
        }
        wq2Var.i = null;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = mo2.f(0.125f, getThemedColor(lvb.d6), getThemedColor(lvb.G6));
            b61 b61Var = this.n;
            if (b61Var != null && f != this.x) {
                this.x = f;
                b61Var.setColor(f);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void J(float f, int i) {
    }
}
