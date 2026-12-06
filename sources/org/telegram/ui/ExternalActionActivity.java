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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ExternalActionActivity;
public class ExternalActionActivity extends Activity implements bp5 {
    public boolean a;
    public v58 b;
    public ActionBarLayout c;
    public ActionBarLayout d;
    public kua e;
    public kt3 f;
    public Intent h;
    public boolean n;
    public int r;
    public boolean s;
    public boolean w;
    public lw3 x;
    public static final ArrayList y = new ArrayList();
    public static final ArrayList E = new ArrayList();

    @Override
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (ul.Q1() && actionBarLayout == this.d) {
            this.c.W(z, z);
        }
    }

    public final boolean c(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (z3 || (!ul.p2(true) && !fma.B)) {
            return true;
        }
        i();
        this.h = intent;
        this.n = z;
        this.w = z2;
        this.r = i;
        this.s = i2;
        uic.h(i).u(false);
        return false;
    }

    public void d(final Intent intent, final boolean z, final boolean z2, final boolean z3, final int i, int i2) {
        if (!c(intent, z, z2, z3, i, i2)) {
            return;
        }
        if ("org.telegram.passport.AUTHORIZE".equals(intent.getAction())) {
            if (i2 == 0) {
                int c = uic.c();
                if (c == 0) {
                    this.h = intent;
                    this.n = z;
                    this.w = z2;
                    this.r = i;
                    this.s = i2;
                    im6 im6Var = new im6();
                    if (ul.Q1()) {
                        this.d.b(-1, im6Var);
                    } else {
                        this.c.b(-1, im6Var);
                    }
                    if (!ul.Q1()) {
                        this.e.setVisibility(8);
                    }
                    this.c.e0();
                    if (ul.Q1()) {
                        this.d.e0();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    String M0 = fg6.M0(2131689472, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = fg6.M0(2131746881, null);
                    f10.u(null, 2131747506, alertDialog$Builder, null);
                    return;
                } else if (c >= 2) {
                    wd i3 = xj.i(this, new tj() {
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
                            if (i4 != i6 && i4 != (i5 = uic.t0)) {
                                ConnectionsManager.getInstance(i5).setAppPaused(true, false);
                                uic.t0 = i4;
                                uic.h(0).u(false);
                                if (!a.x) {
                                    ConnectionsManager.getInstance(uic.t0).setAppPaused(false, false);
                                }
                            }
                            externalActionActivity.d(intent2, z4, z5, z6, i4, 1);
                        }
                    });
                    i3.show();
                    i3.setCanceledOnTouchOutside(false);
                    i3.setOnDismissListener(new o1(this, (byte) 20));
                    return;
                }
            }
            long longExtra = intent.getLongExtra("bot_id", intent.getIntExtra("bot_id", 0));
            String stringExtra = intent.getStringExtra("nonce");
            String stringExtra2 = intent.getStringExtra("payload");
            TL_account.getAuthorizationForm getauthorizationform = new TL_account.getAuthorizationForm();
            getauthorizationform.bot_id = longExtra;
            getauthorizationform.scope = intent.getStringExtra("scope");
            getauthorizationform.public_key = intent.getStringExtra("public_key");
            if (longExtra != 0 && ((!TextUtils.isEmpty(stringExtra2) || !TextUtils.isEmpty(stringExtra)) && !TextUtils.isEmpty(getauthorizationform.scope) && !TextUtils.isEmpty(getauthorizationform.public_key))) {
                int[] iArr = {0};
                wd wdVar2 = new wd(3, null, this);
                wdVar2.setOnCancelListener(new ea4((byte) 0, i, iArr));
                wdVar2.show();
                iArr[0] = ConnectionsManager.getInstance(i).sendRequest(getauthorizationform, new aa1(this, iArr, i, wdVar2, getauthorizationform, stringExtra2, stringExtra, (byte) 1), 10);
                return;
            }
            finish();
            return;
        }
        if (ul.Q1()) {
            if (this.d.getFragmentStack().isEmpty()) {
                this.d.b(-1, new d81());
            }
        } else if (this.c.getFragmentStack().isEmpty()) {
            this.c.b(-1, new d81());
        }
        if (!ul.Q1()) {
            this.e.setVisibility(8);
        }
        this.c.e0();
        if (ul.Q1()) {
            this.d.e0();
        }
        intent.setAction(null);
    }

    public final void f() {
        ActionBarLayout actionBarLayout;
        if (ul.Q1() && (actionBarLayout = this.d) != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) actionBarLayout.getView().getLayoutParams();
            Point point = ul.q;
            layoutParams.leftMargin = (point.x - layoutParams.width) / 2;
            int i = ul.m;
            layoutParams.topMargin = (((point.y - layoutParams.height) - i) / 2) + i;
            this.d.getView().setLayoutParams(layoutParams);
            if (ul.P1() && getResources().getConfiguration().orientation != 2) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = -1;
                this.c.getView().setLayoutParams(layoutParams2);
                return;
            }
            int i2 = (point.x / 100) * 35;
            if (i2 < ul.M(320.0f)) {
                i2 = ul.M(320.0f);
            }
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
            layoutParams3.width = i2;
            layoutParams3.height = -1;
            this.c.getView().setLayoutParams(layoutParams3);
            if (ul.P1() && this.c.getFragmentStack().size() == 2) {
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
        lw3 lw3Var = this.x;
        if (lw3Var != null) {
            ul.r(lw3Var);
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
        fma.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().B(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.b.m(false, -1, -1, null);
        fma.B = true;
        this.b.setDelegate(new ow3(this, (byte) 16));
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (ul.Q1()) {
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
    public final boolean l(ActionBarLayout actionBarLayout, cp5 cp5Var) {
        org.telegram.ui.ActionBar.e eVar = cp5Var.a;
        return true;
    }

    @Override
    public final void onBackPressed() {
        ActionBarLayout actionBarLayout;
        if (this.b.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.r0().V0()) {
            PhotoViewer.r0().B(true, false);
        } else if (ul.Q1() && (actionBarLayout = this.d) != null) {
            if (actionBarLayout.getView().getVisibility() == 0) {
                this.d.G();
            } else {
                this.c.G();
            }
        } else {
            this.c.G();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        ActionBarLayout actionBarLayout;
        ul.v(this, configuration);
        ul.t3(getWindow());
        super.onConfigurationChanged(configuration);
        if (!ul.Q1() || (actionBarLayout = this.c) == null) {
            return;
        }
        actionBarLayout.getView().getViewTreeObserver().addOnGlobalLayoutListener(new mq(this, (byte) 3));
    }

    @Override
    public final void onCreate(Bundle bundle) {
        boolean z;
        int i;
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(2131755318);
        getWindow().setBackgroundDrawable(new aa((byte) 0));
        if (!fma.r.isEmpty() && !fma.z) {
            try {
                getWindow().setFlags(8192, 8192);
                ul.h2();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!fma.r.isEmpty() && fma.w) {
            fma.A = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = ul.a;
        svb.S(this);
        svb.J(this, false);
        this.c = new ActionBarLayout(this, false);
        kt3 kt3Var = new kt3(this);
        this.f = kt3Var;
        setContentView(kt3Var, new ViewGroup.LayoutParams(-1, -1));
        if (ul.Q1()) {
            getWindow().setSoftInputMode(16);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f.addView(relativeLayout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            relativeLayout.setLayoutParams(layoutParams);
            fa4 fa4Var = new fa4(this, null, (byte) 0);
            this.e = fa4Var;
            fa4Var.setOccupyStatusBar(false);
            this.e.P(svb.r0());
            relativeLayout.addView(this.e, n0f.w(-1, -1));
            relativeLayout.addView(this.c.getView(), n0f.w(-1, -1));
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(2130706432);
            relativeLayout.addView(frameLayout, n0f.w(-1, -1));
            frameLayout.setOnTouchListener(new c7(this, (byte) 5));
            frameLayout.setOnClickListener(new b20((byte) 4));
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.d = actionBarLayout;
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            this.d.setBackgroundView(frameLayout);
            this.d.setUseAlphaAnimations(true);
            this.d.getView().setBackgroundResource(2131230903);
            ViewGroup view = this.d.getView();
            if (ul.P1()) {
                i = 528;
            } else {
                i = 700;
            }
            relativeLayout.addView(view, n0f.w(530, i));
            this.d.setFragmentStack(E);
            this.d.setDelegate(this);
            this.d.setDrawerLayoutContainer(this.f);
        } else {
            RelativeLayout relativeLayout2 = new RelativeLayout(this);
            this.f.addView(relativeLayout2, n0f.c(-1.0f, -1));
            fa4 fa4Var2 = new fa4(this, null, (byte) 1);
            this.e = fa4Var2;
            fa4Var2.setOccupyStatusBar(false);
            this.e.P(svb.r0());
            relativeLayout2.addView(this.e, n0f.w(-1, -1));
            relativeLayout2.addView(this.c.getView(), n0f.w(-1, -1));
        }
        this.f.setParentActionBarLayout(this.c);
        this.c.setDrawerLayoutContainer(this.f);
        this.c.setFragmentStack(y);
        this.c.setDelegate(this);
        v58 v58Var = new v58(this);
        this.b = v58Var;
        this.f.addView(v58Var, n0f.c(-1.0f, -1));
        yt7.e().k(yt7.p4, this);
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
        d(intent, false, z, false, uic.t0, 0);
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
        if (ul.Q1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.K();
        }
    }

    @Override
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        d(intent, true, false, false, uic.t0, 0);
    }

    @Override
    public final void onPause() {
        ActionBarLayout actionBarLayout;
        super.onPause();
        this.c.M();
        if (ul.Q1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.M();
        }
        org.telegram.messenger.a.E = true;
        lw3 lw3Var = this.x;
        if (lw3Var != null) {
            ul.r(lw3Var);
            this.x = null;
        }
        if (!fma.r.isEmpty()) {
            fma.A = (int) (SystemClock.elapsedRealtime() / 1000);
            lw3 lw3Var2 = new lw3(this, (byte) 3);
            this.x = lw3Var2;
            if (fma.w) {
                ul.f3(lw3Var2, 1000L);
            } else {
                int i = fma.x;
                if (i != 0) {
                    ul.f3(lw3Var2, (i * 1000) + 1000);
                }
            }
        } else {
            fma.A = 0;
        }
        fma.x();
        v58 v58Var = this.b;
        if (v58Var != null) {
            v58Var.k();
        }
    }

    @Override
    public final void onResume() {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        super.onResume();
        this.c.N();
        if (ul.Q1() && (actionBarLayout3 = this.d) != null) {
            actionBarLayout3.N();
        }
        org.telegram.messenger.a.E = false;
        lw3 lw3Var = this.x;
        if (lw3Var != null) {
            ul.r(lw3Var);
            this.x = null;
        }
        if (ul.p2(true)) {
            i();
        }
        if (fma.A != 0) {
            fma.A = 0;
            fma.x();
        }
        int visibility = this.b.getVisibility();
        ActionBarLayout actionBarLayout4 = this.c;
        if (visibility != 0) {
            actionBarLayout4.N();
            if (ul.Q1() && (actionBarLayout2 = this.d) != null) {
                actionBarLayout2.N();
                return;
            }
            return;
        }
        actionBarLayout4.l();
        if (ul.Q1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.l();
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
