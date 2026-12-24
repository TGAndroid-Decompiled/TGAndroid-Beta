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
import org.telegram.tlgen.TLMethod_account_getAuthorizationForm;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ExternalActionActivity;
public class ExternalActionActivity extends Activity implements pr5 {
    public boolean a;
    public n98 b;
    public ActionBarLayout c;
    public ActionBarLayout d;
    public oya e;
    public gu3 f;
    public Intent h;
    public boolean n;
    public int r;
    public boolean s;
    public boolean w;
    public gx3 x;
    public static final ArrayList y = new ArrayList();
    public static final ArrayList E = new ArrayList();

    @Override
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (bm.S1() && actionBarLayout == this.d) {
            this.c.V(z, z);
        }
    }

    public final boolean c(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (z3 || (!bm.r2(true) && !hqa.A)) {
            return true;
        }
        i();
        this.h = intent;
        this.n = z;
        this.w = z2;
        this.r = i;
        this.s = i2;
        znc.h(i).u(false);
        return false;
    }

    public void d(final Intent intent, final boolean z, final boolean z2, final boolean z3, final int i, int i2) {
        if (!c(intent, z, z2, z3, i, i2)) {
            return;
        }
        if ("org.telegram.passport.AUTHORIZE".equals(intent.getAction())) {
            if (i2 == 0) {
                int c = znc.c();
                if (c == 0) {
                    this.h = intent;
                    this.n = z;
                    this.w = z2;
                    this.r = i;
                    this.s = i2;
                    cp6 cp6Var = new cp6();
                    if (bm.S1()) {
                        this.d.b(-1, cp6Var);
                    } else {
                        this.c.b(-1, cp6Var);
                    }
                    if (!bm.S1()) {
                        this.e.setVisibility(8);
                    }
                    this.c.d0();
                    if (bm.S1()) {
                        this.d.d0();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    String M0 = wi6.M0(2131689472, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131746798, null);
                    o40.v(null, 2131747424, alertDialog$Builder, null);
                    return;
                } else if (c >= 2) {
                    de i3 = dk.i(this, new zj() {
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
                            if (i4 != i6 && i4 != (i5 = znc.t0)) {
                                ConnectionsManager.getInstance(i5).setAppPaused(true, false);
                                znc.t0 = i4;
                                znc.h(0).u(false);
                                if (!a.x) {
                                    ConnectionsManager.getInstance(znc.t0).setAppPaused(false, false);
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
            TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm = new TLMethod_account_getAuthorizationForm();
            tLMethod_account_getAuthorizationForm.bot_id = longExtra;
            tLMethod_account_getAuthorizationForm.scope = intent.getStringExtra("scope");
            tLMethod_account_getAuthorizationForm.public_key = intent.getStringExtra("public_key");
            if (longExtra != 0 && ((!TextUtils.isEmpty(stringExtra2) || !TextUtils.isEmpty(stringExtra)) && !TextUtils.isEmpty(tLMethod_account_getAuthorizationForm.scope) && !TextUtils.isEmpty(tLMethod_account_getAuthorizationForm.public_key))) {
                int[] iArr = {0};
                de deVar2 = new de(3, null, this);
                deVar2.setOnCancelListener(new va4((byte) 0, i, iArr));
                deVar2.show();
                iArr[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getAuthorizationForm, new fa1(this, iArr, i, deVar2, tLMethod_account_getAuthorizationForm, stringExtra2, stringExtra, (byte) 1), 10);
                return;
            }
            finish();
            return;
        }
        if (bm.S1()) {
            if (this.d.getFragmentStack().isEmpty()) {
                this.d.b(-1, new i81());
            }
        } else if (this.c.getFragmentStack().isEmpty()) {
            this.c.b(-1, new i81());
        }
        if (!bm.S1()) {
            this.e.setVisibility(8);
        }
        this.c.d0();
        if (bm.S1()) {
            this.d.d0();
        }
        intent.setAction(null);
    }

    public final void f() {
        ActionBarLayout actionBarLayout;
        if (bm.S1() && (actionBarLayout = this.d) != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) actionBarLayout.getView().getLayoutParams();
            Point point = bm.q;
            layoutParams.leftMargin = (point.x - layoutParams.width) / 2;
            int i = bm.m;
            layoutParams.topMargin = (((point.y - layoutParams.height) - i) / 2) + i;
            this.d.getView().setLayoutParams(layoutParams);
            if (bm.R1() && getResources().getConfiguration().orientation != 2) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = -1;
                this.c.getView().setLayoutParams(layoutParams2);
                return;
            }
            int i2 = (point.x / 100) * 35;
            if (i2 < bm.M(320.0f)) {
                i2 = bm.M(320.0f);
            }
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
            layoutParams3.width = i2;
            layoutParams3.height = -1;
            this.c.getView().setLayoutParams(layoutParams3);
            if (bm.R1() && this.c.getFragmentStack().size() == 2) {
                ((org.telegram.ui.ActionBar.e) this.c.getFragmentStack().get(1)).onPause();
                this.c.getFragmentStack().remove(1);
                this.c.d0();
            }
        }
    }

    public final void g() {
        if (this.a) {
            return;
        }
        gx3 gx3Var = this.x;
        if (gx3Var != null) {
            bm.r(gx3Var);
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
        hqa.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().C(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.b.m(false, -1, -1, null);
        hqa.A = true;
        this.b.setDelegate(new dx3(this, (byte) 17));
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (bm.S1()) {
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
    public final boolean l(ActionBarLayout actionBarLayout, qr5 qr5Var) {
        org.telegram.ui.ActionBar.e eVar = qr5Var.a;
        return true;
    }

    @Override
    public final void onBackPressed() {
        ActionBarLayout actionBarLayout;
        if (this.b.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.s0().W0()) {
            PhotoViewer.s0().C(true, false);
        } else if (bm.S1() && (actionBarLayout = this.d) != null) {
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
        bm.v(this, configuration);
        bm.v3(getWindow());
        super.onConfigurationChanged(configuration);
        if (!bm.S1() || (actionBarLayout = this.c) == null) {
            return;
        }
        actionBarLayout.getView().getViewTreeObserver().addOnGlobalLayoutListener(new uq(this, (byte) 3));
    }

    @Override
    public final void onCreate(Bundle bundle) {
        boolean z;
        int i;
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(2131755318);
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        if (!hqa.q.isEmpty() && !hqa.y) {
            try {
                getWindow().setFlags(8192, 8192);
                bm.j2();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!hqa.q.isEmpty() && hqa.v) {
            hqa.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = bm.a;
        p0c.Q(this);
        p0c.H(this, false);
        this.c = new ActionBarLayout(this, false);
        gu3 gu3Var = new gu3(this);
        this.f = gu3Var;
        setContentView(gu3Var, new ViewGroup.LayoutParams(-1, -1));
        if (bm.S1()) {
            getWindow().setSoftInputMode(16);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f.addView(relativeLayout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            relativeLayout.setLayoutParams(layoutParams);
            wa4 wa4Var = new wa4(this, null, (byte) 0);
            this.e = wa4Var;
            wa4Var.setOccupyStatusBar(false);
            this.e.P(p0c.q0());
            relativeLayout.addView(this.e, o6f.w(-1, -1));
            relativeLayout.addView(this.c.getView(), o6f.w(-1, -1));
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(2130706432);
            relativeLayout.addView(frameLayout, o6f.w(-1, -1));
            frameLayout.setOnTouchListener(new c7(this, (byte) 5));
            frameLayout.setOnClickListener(new f20((byte) 4));
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.d = actionBarLayout;
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            this.d.setBackgroundView(frameLayout);
            this.d.setUseAlphaAnimations(true);
            this.d.getView().setBackgroundResource(2131230903);
            ViewGroup view = this.d.getView();
            if (bm.R1()) {
                i = 528;
            } else {
                i = 700;
            }
            relativeLayout.addView(view, o6f.w(530, i));
            this.d.setFragmentStack(E);
            this.d.setDelegate(this);
            this.d.setDrawerLayoutContainer(this.f);
        } else {
            RelativeLayout relativeLayout2 = new RelativeLayout(this);
            this.f.addView(relativeLayout2, o6f.c(-1.0f, -1));
            wa4 wa4Var2 = new wa4(this, null, (byte) 1);
            this.e = wa4Var2;
            wa4Var2.setOccupyStatusBar(false);
            this.e.P(p0c.q0());
            relativeLayout2.addView(this.e, o6f.w(-1, -1));
            relativeLayout2.addView(this.c.getView(), o6f.w(-1, -1));
        }
        this.f.setParentActionBarLayout(this.c);
        this.c.setDrawerLayoutContainer(this.f);
        this.c.setFragmentStack(y);
        this.c.setDelegate(this);
        n98 n98Var = new n98(this);
        this.b = n98Var;
        this.f.addView(n98Var, o6f.c(-1.0f, -1));
        xw7.e().k(xw7.s4, this);
        this.c.Y();
        ActionBarLayout actionBarLayout2 = this.d;
        if (actionBarLayout2 != null) {
            actionBarLayout2.Y();
        }
        Intent intent = getIntent();
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        d(intent, false, z, false, znc.t0, 0);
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
        this.c.J();
        if (bm.S1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.J();
        }
    }

    @Override
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        d(intent, true, false, false, znc.t0, 0);
    }

    @Override
    public final void onPause() {
        ActionBarLayout actionBarLayout;
        super.onPause();
        this.c.L();
        if (bm.S1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.L();
        }
        org.telegram.messenger.a.E = true;
        gx3 gx3Var = this.x;
        if (gx3Var != null) {
            bm.r(gx3Var);
            this.x = null;
        }
        if (!hqa.q.isEmpty()) {
            hqa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            gx3 gx3Var2 = new gx3(this, (byte) 3);
            this.x = gx3Var2;
            if (hqa.v) {
                bm.h3(gx3Var2, 1000L);
            } else {
                int i = hqa.w;
                if (i != 0) {
                    bm.h3(gx3Var2, (i * 1000) + 1000);
                }
            }
        } else {
            hqa.z = 0;
        }
        hqa.z();
        n98 n98Var = this.b;
        if (n98Var != null) {
            n98Var.k();
        }
    }

    @Override
    public final void onResume() {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        super.onResume();
        this.c.M();
        if (bm.S1() && (actionBarLayout3 = this.d) != null) {
            actionBarLayout3.M();
        }
        org.telegram.messenger.a.E = false;
        gx3 gx3Var = this.x;
        if (gx3Var != null) {
            bm.r(gx3Var);
            this.x = null;
        }
        if (bm.r2(true)) {
            i();
        }
        if (hqa.z != 0) {
            hqa.z = 0;
            hqa.z();
        }
        int visibility = this.b.getVisibility();
        ActionBarLayout actionBarLayout4 = this.c;
        if (visibility != 0) {
            actionBarLayout4.M();
            if (bm.S1() && (actionBarLayout2 = this.d) != null) {
                actionBarLayout2.M();
                return;
            }
            return;
        }
        actionBarLayout4.l();
        if (bm.S1() && (actionBarLayout = this.d) != null) {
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
