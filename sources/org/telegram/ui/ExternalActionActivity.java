package org.telegram.ui;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ExternalActionActivity;
public class ExternalActionActivity extends Activity implements uw5 {
    public boolean a;
    public vf8 b;
    public ActionBarLayout c;
    public ActionBarLayout d;
    public b6b e;
    public vx3 f;
    public Intent h;
    public boolean n;
    public int r;
    public boolean s;
    public boolean w;
    public u04 x;
    public static final ArrayList y = new ArrayList();
    public static final ArrayList H = new ArrayList();

    @Override
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (an.S1() && actionBarLayout == this.d) {
            this.c.W(z, z);
        }
    }

    public final boolean c(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (z3 || (!an.r2(true) && !pxa.A)) {
            return true;
        }
        i();
        this.h = intent;
        this.n = z;
        this.w = z2;
        this.r = i;
        this.s = i2;
        mfe.h(i).u(false);
        return false;
    }

    public void d(final Intent intent, final boolean z, final boolean z2, final boolean z3, final int i, int i2) {
        if (!c(intent, z, z2, z3, i, i2)) {
            return;
        }
        if ("org.telegram.passport.AUTHORIZE".equals(intent.getAction())) {
            if (i2 == 0) {
                int c = mfe.c();
                if (c == 0) {
                    this.h = intent;
                    this.n = z;
                    this.w = z2;
                    this.r = i;
                    this.s = i2;
                    xu6 xu6Var = new xu6();
                    if (an.S1()) {
                        this.d.b(-1, xu6Var);
                    } else {
                        this.c.b(-1, xu6Var);
                    }
                    if (!an.S1()) {
                        this.e.setVisibility(8);
                    }
                    this.c.e0();
                    if (an.S1()) {
                        this.d.e0();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    String M0 = qo6.M0(2131689472, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = qo6.M0(2131746770, null);
                    w50.v(null, 2131747396, alertDialog$Builder, null);
                    return;
                } else if (c >= 2) {
                    df i3 = dl.i(this, new zk() {
                        @Override
                        public final void a(int i4) {
                            int i5;
                            ExternalActionActivity externalActionActivity = ExternalActionActivity.this;
                            int i6 = i;
                            Intent intent2 = intent;
                            boolean z4 = z;
                            boolean z5 = z2;
                            boolean z6 = z3;
                            ArrayList arrayList = ExternalActionActivity.y;
                            if (i4 != i6 && i4 != (i5 = mfe.w0)) {
                                ConnectionsManager.getInstance(i5).setAppPaused(true, false);
                                mfe.w0 = i4;
                                mfe.h(0).u(false);
                                if (!a.x) {
                                    ConnectionsManager.getInstance(mfe.w0).setAppPaused(false, false);
                                }
                            }
                            externalActionActivity.d(intent2, z4, z5, z6, i4, 1);
                        }
                    });
                    i3.show();
                    i3.setCanceledOnTouchOutside(false);
                    i3.setOnDismissListener(new n1(this, (byte) 20));
                    return;
                }
            }
            long longExtra = intent.getLongExtra("bot_id", intent.getIntExtra("bot_id", 0));
            String stringExtra = intent.getStringExtra("nonce");
            String stringExtra2 = intent.getStringExtra("payload");
            ?? tLMethod = new TLMethod();
            tLMethod.bot_id = longExtra;
            tLMethod.scope = intent.getStringExtra("scope");
            tLMethod.public_key = intent.getStringExtra("public_key");
            if (longExtra != 0 && ((!TextUtils.isEmpty(stringExtra2) || !TextUtils.isEmpty(stringExtra)) && !TextUtils.isEmpty(tLMethod.scope) && !TextUtils.isEmpty(tLMethod.public_key))) {
                int[] iArr = {0};
                df dfVar2 = new df(3, null, this);
                dfVar2.setOnCancelListener(new ff4((byte) 0, i, iArr));
                dfVar2.show();
                iArr[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sb1(this, iArr, i, dfVar2, tLMethod, stringExtra2, stringExtra, (byte) 1), 10);
                return;
            }
            finish();
            return;
        }
        if (an.S1()) {
            if (this.d.getFragmentStack().isEmpty()) {
                this.d.b(-1, new x91());
            }
        } else if (this.c.getFragmentStack().isEmpty()) {
            this.c.b(-1, new x91());
        }
        if (!an.S1()) {
            this.e.setVisibility(8);
        }
        this.c.e0();
        if (an.S1()) {
            this.d.e0();
        }
        intent.setAction(null);
    }

    public final void f() {
        ActionBarLayout actionBarLayout;
        if (an.S1() && (actionBarLayout = this.d) != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) actionBarLayout.getView().getLayoutParams();
            Point point = an.q;
            layoutParams.leftMargin = (point.x - layoutParams.width) / 2;
            int i = an.m;
            layoutParams.topMargin = (((point.y - layoutParams.height) - i) / 2) + i;
            this.d.getView().setLayoutParams(layoutParams);
            if (an.R1() && getResources().getConfiguration().orientation != 2) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = -1;
                this.c.getView().setLayoutParams(layoutParams2);
                return;
            }
            int i2 = (point.x / 100) * 35;
            if (i2 < an.M(320.0f)) {
                i2 = an.M(320.0f);
            }
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
            layoutParams3.width = i2;
            layoutParams3.height = -1;
            this.c.getView().setLayoutParams(layoutParams3);
            if (an.R1() && this.c.getFragmentStack().size() == 2) {
                ((org.telegram.ui.ActionBar.e) this.c.getFragmentStack().get(1)).onPause();
                this.c.getFragmentStack().remove(1);
                this.c.e0();
            }
        }
    }

    public final void g() {
        if (this.a) {
            return;
        }
        u04 u04Var = this.x;
        if (u04Var != null) {
            an.r(u04Var);
            this.x = null;
        }
        this.a = true;
    }

    @Override
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    public final void i() {
        if (this.b == null) {
            return;
        }
        pxa.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().B(false, true);
        } else if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        this.b.m(false, -1, -1, null);
        pxa.A = true;
        this.b.setDelegate(new ux3(this, (byte) 18));
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (an.S1()) {
            if (actionBarLayout == this.c && actionBarLayout.getFragmentStack().size() <= 1) {
                g();
                finish();
                return false;
            } else if (actionBarLayout == this.d && this.c.getFragmentStack().isEmpty() && this.d.getFragmentStack().size() == 1) {
                g();
                finish();
                return false;
            }
        } else if (actionBarLayout.getFragmentStack().size() <= 1) {
            g();
            finish();
            return false;
        }
        return true;
    }

    @Override
    public final boolean l(ActionBarLayout actionBarLayout, vw5 vw5Var) {
        org.telegram.ui.ActionBar.e eVar = vw5Var.a;
        return true;
    }

    @Override
    public final void onBackPressed() {
        ActionBarLayout actionBarLayout;
        if (this.b.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.s0().W0()) {
            PhotoViewer.s0().B(true, false);
        } else if (an.S1() && (actionBarLayout = this.d) != null) {
            if (actionBarLayout.getView().getVisibility() == 0) {
                this.d.F();
            } else {
                this.c.F();
            }
        } else {
            this.c.F();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        ActionBarLayout actionBarLayout;
        an.v(this, configuration);
        an.w3(getWindow());
        super.onConfigurationChanged(configuration);
        if (!an.S1() || (actionBarLayout = this.c) == null) {
            return;
        }
        actionBarLayout.getView().getViewTreeObserver().addOnGlobalLayoutListener(new tr(this, (byte) 3));
    }

    @Override
    public final void onCreate(Bundle bundle) {
        boolean z;
        int i;
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(2131755318);
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        if (!pxa.q.isEmpty() && !pxa.y) {
            try {
                getWindow().setFlags(8192, 8192);
                an.j2();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!pxa.q.isEmpty() && pxa.v) {
            pxa.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = an.a;
        ord.Q(this);
        ord.H(this, false);
        this.c = new ActionBarLayout(this, false);
        vx3 vx3Var = new vx3(this);
        this.f = vx3Var;
        setContentView(vx3Var, new ViewGroup.LayoutParams(-1, -1));
        if (an.S1()) {
            getWindow().setSoftInputMode(16);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f.addView(relativeLayout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            relativeLayout.setLayoutParams(layoutParams);
            gf4 gf4Var = new gf4(this, null, (byte) 0);
            this.e = gf4Var;
            gf4Var.setOccupyStatusBar(false);
            this.e.O(ord.q0());
            relativeLayout.addView(this.e, tzg.w(-1, -1));
            relativeLayout.addView(this.c.getView(), tzg.w(-1, -1));
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(2130706432);
            relativeLayout.addView(frameLayout, tzg.w(-1, -1));
            frameLayout.setOnTouchListener(new c7(this, (byte) 5));
            frameLayout.setOnClickListener(new o30((byte) 4));
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.d = actionBarLayout;
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            this.d.setBackgroundView(frameLayout);
            this.d.setUseAlphaAnimations(true);
            this.d.getView().setBackgroundResource(2131230904);
            ViewGroup view = this.d.getView();
            if (an.R1()) {
                i = 528;
            } else {
                i = 700;
            }
            relativeLayout.addView(view, tzg.w(530, i));
            this.d.setFragmentStack(H);
            this.d.setDelegate(this);
            this.d.setDrawerLayoutContainer(this.f);
        } else {
            RelativeLayout relativeLayout2 = new RelativeLayout(this);
            this.f.addView(relativeLayout2, tzg.c(-1.0f, -1));
            gf4 gf4Var2 = new gf4(this, null, (byte) 1);
            this.e = gf4Var2;
            gf4Var2.setOccupyStatusBar(false);
            this.e.O(ord.q0());
            relativeLayout2.addView(this.e, tzg.w(-1, -1));
            relativeLayout2.addView(this.c.getView(), tzg.w(-1, -1));
        }
        this.f.setParentActionBarLayout(this.c);
        this.c.setDrawerLayoutContainer(this.f);
        this.c.setFragmentStack(y);
        this.c.setDelegate(this);
        vf8 vf8Var = new vf8(this);
        this.b = vf8Var;
        this.f.addView(vf8Var, tzg.c(-1.0f, -1));
        e38.e().k(e38.t4, this);
        this.c.Z();
        ActionBarLayout actionBarLayout2 = this.d;
        if (actionBarLayout2 != null) {
            actionBarLayout2.Z();
        }
        Intent intent = getIntent();
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        d(intent, false, z, false, mfe.w0, 0);
        f();
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        g();
    }

    @Override
    public final void onLowMemory() {
        ActionBarLayout actionBarLayout;
        super.onLowMemory();
        this.c.K();
        if (an.S1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.K();
        }
    }

    @Override
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        d(intent, true, false, false, mfe.w0, 0);
    }

    @Override
    public final void onPause() {
        ActionBarLayout actionBarLayout;
        super.onPause();
        this.c.M();
        if (an.S1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.M();
        }
        org.telegram.messenger.a.H = true;
        u04 u04Var = this.x;
        if (u04Var != null) {
            an.r(u04Var);
            this.x = null;
        }
        if (!pxa.q.isEmpty()) {
            pxa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            u04 u04Var2 = new u04(this, (byte) 3);
            this.x = u04Var2;
            if (pxa.v) {
                an.i3(u04Var2, 1000L);
            } else {
                int i = pxa.w;
                if (i != 0) {
                    an.i3(u04Var2, (i * 1000) + 1000);
                }
            }
        } else {
            pxa.z = 0;
        }
        pxa.z();
        vf8 vf8Var = this.b;
        if (vf8Var != null) {
            vf8Var.k();
        }
    }

    @Override
    public final void onResume() {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        super.onResume();
        this.c.N();
        if (an.S1() && (actionBarLayout3 = this.d) != null) {
            actionBarLayout3.N();
        }
        org.telegram.messenger.a.H = false;
        u04 u04Var = this.x;
        if (u04Var != null) {
            an.r(u04Var);
            this.x = null;
        }
        if (an.r2(true)) {
            i();
        }
        if (pxa.z != 0) {
            pxa.z = 0;
            pxa.z();
        }
        int visibility = this.b.getVisibility();
        ActionBarLayout actionBarLayout4 = this.c;
        if (visibility != 0) {
            actionBarLayout4.N();
            if (an.S1() && (actionBarLayout2 = this.d) != null) {
                actionBarLayout2.N();
                return;
            }
            return;
        }
        actionBarLayout4.m();
        if (an.S1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.m();
        }
        this.b.l();
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void e(int[] iArr) {
    }
}
