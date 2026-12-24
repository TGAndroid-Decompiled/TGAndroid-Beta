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
public class ExternalActionActivity extends Activity implements dx5 {
    public boolean a;
    public ag8 b;
    public ActionBarLayout c;
    public ActionBarLayout d;
    public i6b e;
    public by3 f;
    public Intent h;
    public boolean n;
    public int r;
    public boolean s;
    public boolean w;
    public z04 x;
    public static final ArrayList y = new ArrayList();
    public static final ArrayList H = new ArrayList();

    @Override
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (cn.S1() && actionBarLayout == this.d) {
            this.c.W(z, z);
        }
    }

    public final boolean c(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (z3 || (!cn.r2(true) && !yxa.A)) {
            return true;
        }
        i();
        this.h = intent;
        this.n = z;
        this.w = z2;
        this.r = i;
        this.s = i2;
        hwc.h(i).u(false);
        return false;
    }

    public void d(final Intent intent, final boolean z, final boolean z2, final boolean z3, final int i, int i2) {
        if (!c(intent, z, z2, z3, i, i2)) {
            return;
        }
        if ("org.telegram.passport.AUTHORIZE".equals(intent.getAction())) {
            if (i2 == 0) {
                int c = hwc.c();
                if (c == 0) {
                    this.h = intent;
                    this.n = z;
                    this.w = z2;
                    this.r = i;
                    this.s = i2;
                    ev6 ev6Var = new ev6();
                    if (cn.S1()) {
                        this.d.b(-1, ev6Var);
                    } else {
                        this.c.b(-1, ev6Var);
                    }
                    if (!cn.S1()) {
                        this.e.setVisibility(8);
                    }
                    this.c.e0();
                    if (cn.S1()) {
                        this.d.e0();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    String M0 = xo6.M0(2131689472, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131746767, null);
                    y50.v(null, 2131747393, alertDialog$Builder, null);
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
                            if (i4 != i6 && i4 != (i5 = hwc.w0)) {
                                ConnectionsManager.getInstance(i5).setAppPaused(true, false);
                                hwc.w0 = i4;
                                hwc.h(0).u(false);
                                if (!a.x) {
                                    ConnectionsManager.getInstance(hwc.w0).setAppPaused(false, false);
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
                efVar2.setOnCancelListener(new mf4((byte) 0, i, iArr));
                efVar2.show();
                iArr[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getAuthorizationForm, new yb1(this, iArr, i, efVar2, tLMethod_account_getAuthorizationForm, stringExtra2, stringExtra, (byte) 1), 10);
                return;
            }
            finish();
            return;
        }
        if (cn.S1()) {
            if (this.d.getFragmentStack().isEmpty()) {
                this.d.b(-1, new da1());
            }
        } else if (this.c.getFragmentStack().isEmpty()) {
            this.c.b(-1, new da1());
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
        z04 z04Var = this.x;
        if (z04Var != null) {
            cn.r(z04Var);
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
        yxa.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer.r0().C(false, true);
        } else if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        this.b.m(false, -1, -1, null);
        yxa.A = true;
        this.b.setDelegate(new ay3(this, (byte) 18));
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
    public final boolean l(ActionBarLayout actionBarLayout, ex5 ex5Var) {
        org.telegram.ui.ActionBar.e eVar = ex5Var.a;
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
        if (!yxa.q.isEmpty() && !yxa.y) {
            try {
                getWindow().setFlags(8192, 8192);
                cn.j2();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!yxa.q.isEmpty() && yxa.v) {
            yxa.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = cn.a;
        l8c.Q(this);
        l8c.H(this, false);
        this.c = new ActionBarLayout(this, false);
        by3 by3Var = new by3(this);
        this.f = by3Var;
        setContentView(by3Var, new ViewGroup.LayoutParams(-1, -1));
        if (cn.S1()) {
            getWindow().setSoftInputMode(16);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f.addView(relativeLayout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            relativeLayout.setLayoutParams(layoutParams);
            nf4 nf4Var = new nf4(this, null, (byte) 0);
            this.e = nf4Var;
            nf4Var.setOccupyStatusBar(false);
            this.e.O(l8c.q0());
            relativeLayout.addView(this.e, mgf.w(-1, -1));
            relativeLayout.addView(this.c.getView(), mgf.w(-1, -1));
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(2130706432);
            relativeLayout.addView(frameLayout, mgf.w(-1, -1));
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
            relativeLayout.addView(view, mgf.w(530, i));
            this.d.setFragmentStack(H);
            this.d.setDelegate(this);
            this.d.setDrawerLayoutContainer(this.f);
        } else {
            RelativeLayout relativeLayout2 = new RelativeLayout(this);
            this.f.addView(relativeLayout2, mgf.c(-1.0f, -1));
            nf4 nf4Var2 = new nf4(this, null, (byte) 1);
            this.e = nf4Var2;
            nf4Var2.setOccupyStatusBar(false);
            this.e.O(l8c.q0());
            relativeLayout2.addView(this.e, mgf.w(-1, -1));
            relativeLayout2.addView(this.c.getView(), mgf.w(-1, -1));
        }
        this.f.setParentActionBarLayout(this.c);
        this.c.setDrawerLayoutContainer(this.f);
        this.c.setFragmentStack(y);
        this.c.setDelegate(this);
        ag8 ag8Var = new ag8(this);
        this.b = ag8Var;
        this.f.addView(ag8Var, mgf.c(-1.0f, -1));
        j38.e().k(j38.t4, this);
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
        d(intent, false, z, false, hwc.w0, 0);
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
        d(intent, true, false, false, hwc.w0, 0);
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
        z04 z04Var = this.x;
        if (z04Var != null) {
            cn.r(z04Var);
            this.x = null;
        }
        if (!yxa.q.isEmpty()) {
            yxa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            z04 z04Var2 = new z04(this, (byte) 3);
            this.x = z04Var2;
            if (yxa.v) {
                cn.h3(z04Var2, 1000L);
            } else {
                int i = yxa.w;
                if (i != 0) {
                    cn.h3(z04Var2, (i * 1000) + 1000);
                }
            }
        } else {
            yxa.z = 0;
        }
        yxa.z();
        ag8 ag8Var = this.b;
        if (ag8Var != null) {
            ag8Var.k();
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
        z04 z04Var = this.x;
        if (z04Var != null) {
            cn.r(z04Var);
            this.x = null;
        }
        if (cn.r2(true)) {
            i();
        }
        if (yxa.z != 0) {
            yxa.z = 0;
            yxa.z();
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
