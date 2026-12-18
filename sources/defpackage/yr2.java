package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yr2 extends e implements df4 {
    public final fo0 a;
    public long b;
    public FrameLayout c;
    public qsc d;
    public s12 e;
    public LinearLayout f;
    public f71 h;
    public f71 n;
    public rkb r;
    public TLRPC.ChatFull s;
    public vs2 w;
    public int x;

    public yr2(Bundle bundle) {
        super(bundle);
        this.a = new fo0(0, this, i83.h, 320L, false);
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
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
        rkb rkbVar = this.r;
        if (f > 0.0f) {
            i3 = 0;
        }
        rkbVar.setVisibility(i3);
    }

    @Override
    public final View createView(Context context) {
        boolean z = true;
        setHasOwnBackground(true);
        vs2 vs2Var = new vs2(getParentActivity(), this.resourceProvider, d51.b0(this), this.currentAccount, this.b);
        this.w = vs2Var;
        vs2Var.h = new y2a(this, (byte) 24);
        vs2Var.d();
        this.w.e();
        this.actionBar.setBackButtonDrawable(new af0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 3));
        this.actionBar.setTitle(on6.M0(2131751854, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = j6c.U6;
        m7c.h(i, null, frameLayout);
        qsc qscVar = new qsc(this, new ob2(this, (byte) 9), new wr2(this), new dr2(this, (byte) 1));
        this.d = qscVar;
        qscVar.setClipToPadding(false);
        qsc qscVar2 = this.d;
        qscVar2.k3.r = false;
        qscVar2.y1();
        this.d.l(new x(this, (byte) 29));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, zdf.c(-1.0f, -1));
        s12 s12Var = new s12(context);
        this.e = s12Var;
        s12Var.setupColorKey(i);
        this.e.setFadeZoneBottom(cm.M(72.0f));
        this.e.setFadeHeightBottom(cm.M(24.0f));
        this.c.addView(this.e, zdf.g());
        this.c.addView(this.actionBar, zdf.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(cm.M(7.0f), 0, cm.M(7.0f), cm.M(12.0f));
        f71 f71Var = new f71(this.resourceProvider, context, true);
        this.n = f71Var;
        f71Var.e();
        f71 f71Var2 = this.n;
        int f = lq2.f(0.125f, getThemedColor(j6c.X5), getThemedColor(j6c.A6));
        this.x = f;
        f71Var2.setColor(f);
        this.n.setText(on6.M0(2131751859, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final yr2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yr2 yr2Var = this.b;
                switch (b) {
                    case 0:
                        yr2Var.w.f(false, true);
                        return;
                    default:
                        yr2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.n, zdf.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        f71 f71Var3 = new f71(this.resourceProvider, context, true);
        this.h = f71Var3;
        f71Var3.setText(on6.M0(2131751861, null));
        this.h.f();
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final yr2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yr2 yr2Var = this.b;
                switch (b) {
                    case 0:
                        yr2Var.w.f(false, true);
                        return;
                    default:
                        yr2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.h, zdf.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, zdf.e(-1, -2, 80));
        rkb rkbVar = new rkb(getParentActivity(), null, 16, this.resourceProvider);
        this.r = rkbVar;
        rkbVar.d.setText(on6.M0(2131747835, null));
        this.r.e.setText(on6.M0(2131747834, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, zdf.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        g0(0);
        FrameLayout frameLayout2 = this.c;
        wr2 wr2Var = new wr2(this);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(frameLayout2, wr2Var);
        setBulletinDelegate(new f00((byte) 6));
        FrameLayout frameLayout3 = this.c;
        this.fragmentView = frameLayout3;
        return frameLayout3;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void g0(int i) {
        this.d.setPadding(0, 0, 0, cm.M(60.0f) + i);
        this.f.setPadding(cm.M(7.0f), 0, cm.M(7.0f), cm.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(cm.M(72.0f) + i);
    }

    public final void h0(zqc zqcVar) {
        Object obj = zqcVar.H;
        if (obj instanceof tr2) {
            tr2 tr2Var = (tr2) obj;
            long j = tr2Var.a;
            TLRPC.Chat M0 = ep7.s1(this.currentAccount).M0(Long.valueOf(-j));
            TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(j));
            if (X1 != null) {
                presentFragment(zw1.ka(X1.id));
            } else if (!dg2.t0(M0) && !dg2.j0(M0)) {
                new or2(getParentActivity(), M0, new nd2(this, tr2Var, (byte) 20)).show();
            } else {
                presentFragment(zw1.ka(-M0.id));
            }
        }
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
        vs2 vs2Var = this.w;
        ts2 ts2Var = vs2Var.i;
        if (ts2Var != null) {
            ts2Var.run();
        }
        vs2Var.i = null;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = lq2.f(0.125f, getThemedColor(j6c.X5), getThemedColor(j6c.A6));
            f71 f71Var = this.n;
            if (f71Var != null && f != this.x) {
                this.x = f;
                f71Var.setColor(f);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void z0(float f, int i) {
    }
}
