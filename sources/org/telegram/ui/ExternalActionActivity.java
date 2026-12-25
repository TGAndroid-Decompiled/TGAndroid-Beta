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
public class ExternalActionActivity extends Activity implements zw5 {
    public boolean a;
    public af8 b;
    public ActionBarLayout c;
    public ActionBarLayout d;
    public j5b e;
    public zx3 f;
    public Intent h;
    public boolean n;
    public int r;
    public boolean s;
    public boolean w;
    public x04 x;
    public static final ArrayList y = new ArrayList();
    public static final ArrayList H = new ArrayList();

    @Override
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (cn.S1() && actionBarLayout == this.d) {
            this.c.W(z, z);
        }
    }

    public final boolean c(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (z3 || (!cn.r2(true) && !xwa.A)) {
            return true;
        }
        i();
        this.h = intent;
        this.n = z;
        this.w = z2;
        this.r = i;
        this.s = i2;
        yuc.h(i).u(false);
        return false;
    }

    public void d(final Intent intent, final boolean z, final boolean z2, final boolean z3, final int i, int i2) {
        if (!c(intent, z, z2, z3, i, i2)) {
            return;
        }
        if ("org.telegram.passport.AUTHORIZE".equals(intent.getAction())) {
            if (i2 == 0) {
                int c = yuc.c();
                if (c == 0) {
                    this.h = intent;
                    this.n = z;
                    this.w = z2;
                    this.r = i;
                    this.s = i2;
                    bv6 bv6Var = new bv6();
                    if (cn.S1()) {
                        this.d.b(-1, bv6Var);
                    } else {
                        this.c.b(-1, bv6Var);
                    }
                    if (!cn.S1()) {
                        this.e.setVisibility(8);
                    }
                    this.c.e0();
                    if (cn.S1()) {
                        this.d.e0();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    String M0 = uo6.M0(2131689472, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131746770, null);
                    y50.v(null, 2131747396, alertDialog$Builder, null);
                    return;
                } else if (c >= 2) {
                    ef i3 = el.i(this, new al() {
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
                            if (i4 != i6 && i4 != (i5 = yuc.w0)) {
                                ConnectionsManager.getInstance(i5).setAppPaused(true, false);
                                yuc.w0 = i4;
                                yuc.h(0).u(false);
                                if (!a.x) {
                                    ConnectionsManager.getInstance(yuc.w0).setAppPaused(false, false);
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
            TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm = new TLMethod_account_getAuthorizationForm();
            tLMethod_account_getAuthorizationForm.bot_id = longExtra;
            tLMethod_account_getAuthorizationForm.scope = intent.getStringExtra("scope");
            tLMethod_account_getAuthorizationForm.public_key = intent.getStringExtra("public_key");
            if (longExtra != 0 && ((!TextUtils.isEmpty(stringExtra2) || !TextUtils.isEmpty(stringExtra)) && !TextUtils.isEmpty(tLMethod_account_getAuthorizationForm.scope) && !TextUtils.isEmpty(tLMethod_account_getAuthorizationForm.public_key))) {
                int[] iArr = {0};
                ef efVar2 = new ef(3, null, this);
                efVar2.setOnCancelListener(new kf4((byte) 0, i, iArr));
                efVar2.show();
                iArr[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getAuthorizationForm, new wb1(this, iArr, i, efVar2, tLMethod_account_getAuthorizationForm, stringExtra2, stringExtra, (byte) 1), 10);
                return;
            }
            finish();
            return;
        }
        if (cn.S1()) {
            if (this.d.getFragmentStack().isEmpty()) {
                this.d.b(-1, new ba1());
            }
        } else if (this.c.getFragmentStack().isEmpty()) {
            this.c.b(-1, new ba1());
        }
        if (!cn.S1()) {
            this.e.setVisibility(8);
        }
        this.c.e0();
        if (cn.S1()) {
            this.d.e0();
        }
        intent.setAction(null);
    }

    public final void f() {
        ActionBarLayout actionBarLayout;
        if (cn.S1() && (actionBarLayout = this.d) != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) actionBarLayout.getView().getLayoutParams();
            Point point = cn.q;
            layoutParams.leftMargin = (point.x - layoutParams.width) / 2;
            int i = cn.m;
            layoutParams.topMargin = (((point.y - layoutParams.height) - i) / 2) + i;
            this.d.getView().setLayoutParams(layoutParams);
            if (cn.R1() && getResources().getConfiguration().orientation != 2) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = -1;
                this.c.getView().setLayoutParams(layoutParams2);
                return;
            }
            int i2 = (point.x / 100) * 35;
            if (i2 < cn.M(320.0f)) {
                i2 = cn.M(320.0f);
            }
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
            layoutParams3.width = i2;
            layoutParams3.height = -1;
            this.c.getView().setLayoutParams(layoutParams3);
            if (cn.R1() && this.c.getFragmentStack().size() == 2) {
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
        x04 x04Var = this.x;
        if (x04Var != null) {
            cn.r(x04Var);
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
        xwa.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer.r0().C(false, true);
        } else if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        this.b.m(false, -1, -1, null);
        xwa.A = true;
        this.b.setDelegate(new yx3(this, (byte) 18));
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (cn.S1()) {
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
    public final boolean l(ActionBarLayout actionBarLayout, ax5 ax5Var) {
        org.telegram.ui.ActionBar.e eVar = ax5Var.a;
        return true;
    }

    @Override
    public final void onBackPressed() {
        ActionBarLayout actionBarLayout;
        if (this.b.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.r0().W0()) {
            PhotoViewer.r0().C(true, false);
        } else if (cn.S1() && (actionBarLayout = this.d) != null) {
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
        cn.v(this, configuration);
        cn.v3(getWindow());
        super.onConfigurationChanged(configuration);
        if (!cn.S1() || (actionBarLayout = this.c) == null) {
            return;
        }
        actionBarLayout.getView().getViewTreeObserver().addOnGlobalLayoutListener(new vr(this, (byte) 3));
    }

    @Override
    public final void onCreate(Bundle bundle) {
        boolean z;
        int i;
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(2131755318);
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        if (!xwa.q.isEmpty() && !xwa.y) {
            try {
                getWindow().setFlags(8192, 8192);
                cn.j2();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!xwa.q.isEmpty() && xwa.v) {
            xwa.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = cn.a;
        d7c.Q(this);
        d7c.H(this, false);
        this.c = new ActionBarLayout(this, false);
        zx3 zx3Var = new zx3(this);
        this.f = zx3Var;
        setContentView(zx3Var, new ViewGroup.LayoutParams(-1, -1));
        if (cn.S1()) {
            getWindow().setSoftInputMode(16);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f.addView(relativeLayout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            relativeLayout.setLayoutParams(layoutParams);
            lf4 lf4Var = new lf4(this, null, (byte) 0);
            this.e = lf4Var;
            lf4Var.setOccupyStatusBar(false);
            this.e.O(d7c.q0());
            relativeLayout.addView(this.e, eff.w(-1, -1));
            relativeLayout.addView(this.c.getView(), eff.w(-1, -1));
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(2130706432);
            relativeLayout.addView(frameLayout, eff.w(-1, -1));
            frameLayout.setOnTouchListener(new c7(this, (byte) 5));
            frameLayout.setOnClickListener(new q30((byte) 4));
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.d = actionBarLayout;
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            this.d.setBackgroundView(frameLayout);
            this.d.setUseAlphaAnimations(true);
            this.d.getView().setBackgroundResource(2131230904);
            ViewGroup view = this.d.getView();
            if (cn.R1()) {
                i = 528;
            } else {
                i = 700;
            }
            relativeLayout.addView(view, eff.w(530, i));
            this.d.setFragmentStack(H);
            this.d.setDelegate(this);
            this.d.setDrawerLayoutContainer(this.f);
        } else {
            RelativeLayout relativeLayout2 = new RelativeLayout(this);
            this.f.addView(relativeLayout2, eff.c(-1.0f, -1));
            lf4 lf4Var2 = new lf4(this, null, (byte) 1);
            this.e = lf4Var2;
            lf4Var2.setOccupyStatusBar(false);
            this.e.O(d7c.q0());
            relativeLayout2.addView(this.e, eff.w(-1, -1));
            relativeLayout2.addView(this.c.getView(), eff.w(-1, -1));
        }
        this.f.setParentActionBarLayout(this.c);
        this.c.setDrawerLayoutContainer(this.f);
        this.c.setFragmentStack(y);
        this.c.setDelegate(this);
        af8 af8Var = new af8(this);
        this.b = af8Var;
        this.f.addView(af8Var, eff.c(-1.0f, -1));
        v28.e().k(v28.t4, this);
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
        d(intent, false, z, false, yuc.w0, 0);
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
        if (cn.S1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.K();
        }
    }

    @Override
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        d(intent, true, false, false, yuc.w0, 0);
    }

    @Override
    public final void onPause() {
        ActionBarLayout actionBarLayout;
        super.onPause();
        this.c.M();
        if (cn.S1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.M();
        }
        org.telegram.messenger.a.H = true;
        x04 x04Var = this.x;
        if (x04Var != null) {
            cn.r(x04Var);
            this.x = null;
        }
        if (!xwa.q.isEmpty()) {
            xwa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            x04 x04Var2 = new x04(this, (byte) 3);
            this.x = x04Var2;
            if (xwa.v) {
                cn.h3(x04Var2, 1000L);
            } else {
                int i = xwa.w;
                if (i != 0) {
                    cn.h3(x04Var2, (i * 1000) + 1000);
                }
            }
        } else {
            xwa.z = 0;
        }
        xwa.z();
        af8 af8Var = this.b;
        if (af8Var != null) {
            af8Var.k();
        }
    }

    @Override
    public final void onResume() {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        super.onResume();
        this.c.N();
        if (cn.S1() && (actionBarLayout3 = this.d) != null) {
            actionBarLayout3.N();
        }
        org.telegram.messenger.a.H = false;
        x04 x04Var = this.x;
        if (x04Var != null) {
            cn.r(x04Var);
            this.x = null;
        }
        if (cn.r2(true)) {
            i();
        }
        if (xwa.z != 0) {
            xwa.z = 0;
            xwa.z();
        }
        int visibility = this.b.getVisibility();
        ActionBarLayout actionBarLayout4 = this.c;
        if (visibility != 0) {
            actionBarLayout4.N();
            if (cn.S1() && (actionBarLayout2 = this.d) != null) {
                actionBarLayout2.N();
                return;
            }
            return;
        }
        actionBarLayout4.m();
        if (cn.S1() && (actionBarLayout = this.d) != null) {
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
