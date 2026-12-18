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
public class ExternalActionActivity extends Activity implements wv5 {
    public boolean a;
    public me8 b;
    public ActionBarLayout c;
    public ActionBarLayout d;
    public l4b e;
    public tw3 f;
    public Intent h;
    public boolean n;
    public int r;
    public boolean s;
    public boolean w;
    public rz3 x;
    public static final ArrayList y = new ArrayList();
    public static final ArrayList H = new ArrayList();

    @Override
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (cm.R1() && actionBarLayout == this.d) {
            this.c.V(z, z);
        }
    }

    public final boolean c(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (z3 || (!cm.q2(true) && !hwa.B)) {
            return true;
        }
        i();
        this.h = intent;
        this.n = z;
        this.w = z2;
        this.r = i;
        this.s = i2;
        ztc.h(i).u(false);
        return false;
    }

    public void d(final Intent intent, final boolean z, final boolean z2, final boolean z3, final int i, int i2) {
        if (!c(intent, z, z2, z3, i, i2)) {
            return;
        }
        if ("org.telegram.passport.AUTHORIZE".equals(intent.getAction())) {
            if (i2 == 0) {
                int c = ztc.c();
                if (c == 0) {
                    this.h = intent;
                    this.n = z;
                    this.w = z2;
                    this.r = i;
                    this.s = i2;
                    ut6 ut6Var = new ut6();
                    if (cm.R1()) {
                        this.d.b(-1, ut6Var);
                    } else {
                        this.c.b(-1, ut6Var);
                    }
                    if (!cm.R1()) {
                        this.e.setVisibility(8);
                    }
                    this.c.d0();
                    if (cm.R1()) {
                        this.d.d0();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    String M0 = on6.M0(2131689472, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131746812, null);
                    y40.v(null, 2131747437, alertDialog$Builder, null);
                    return;
                } else if (c >= 2) {
                    ee i3 = ek.i(this, new ak() {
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
                            if (i4 != i6 && i4 != (i5 = ztc.w0)) {
                                ConnectionsManager.getInstance(i5).setAppPaused(true, false);
                                ztc.w0 = i4;
                                ztc.h(0).u(false);
                                if (!a.x) {
                                    ConnectionsManager.getInstance(ztc.w0).setAppPaused(false, false);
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
            TL_account.getAuthorizationForm getauthorizationform = new TL_account.getAuthorizationForm();
            getauthorizationform.bot_id = longExtra;
            getauthorizationform.scope = intent.getStringExtra("scope");
            getauthorizationform.public_key = intent.getStringExtra("public_key");
            if (longExtra != 0 && ((!TextUtils.isEmpty(stringExtra2) || !TextUtils.isEmpty(stringExtra)) && !TextUtils.isEmpty(getauthorizationform.scope) && !TextUtils.isEmpty(getauthorizationform.public_key))) {
                int[] iArr = {0};
                ee eeVar2 = new ee(3, null, this);
                eeVar2.setOnCancelListener(new ie4((byte) 0, i, iArr));
                eeVar2.show();
                iArr[0] = ConnectionsManager.getInstance(i).sendRequest(getauthorizationform, new za1(this, iArr, i, eeVar2, getauthorizationform, stringExtra2, stringExtra, (byte) 1), 10);
                return;
            }
            finish();
            return;
        }
        if (cm.R1()) {
            if (this.d.getFragmentStack().isEmpty()) {
                this.d.b(-1, new c91());
            }
        } else if (this.c.getFragmentStack().isEmpty()) {
            this.c.b(-1, new c91());
        }
        if (!cm.R1()) {
            this.e.setVisibility(8);
        }
        this.c.d0();
        if (cm.R1()) {
            this.d.d0();
        }
        intent.setAction(null);
    }

    public final void f() {
        ActionBarLayout actionBarLayout;
        if (cm.R1() && (actionBarLayout = this.d) != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) actionBarLayout.getView().getLayoutParams();
            Point point = cm.q;
            layoutParams.leftMargin = (point.x - layoutParams.width) / 2;
            int i = cm.m;
            layoutParams.topMargin = (((point.y - layoutParams.height) - i) / 2) + i;
            this.d.getView().setLayoutParams(layoutParams);
            if (cm.Q1() && getResources().getConfiguration().orientation != 2) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = -1;
                this.c.getView().setLayoutParams(layoutParams2);
                return;
            }
            int i2 = (point.x / 100) * 35;
            if (i2 < cm.M(320.0f)) {
                i2 = cm.M(320.0f);
            }
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
            layoutParams3.width = i2;
            layoutParams3.height = -1;
            this.c.getView().setLayoutParams(layoutParams3);
            if (cm.Q1() && this.c.getFragmentStack().size() == 2) {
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
        rz3 rz3Var = this.x;
        if (rz3Var != null) {
            cm.r(rz3Var);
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
        hwa.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
            PhotoViewer.q0().A(false, true);
        } else if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        this.b.m(false, -1, -1, null);
        hwa.B = true;
        this.b.setDelegate(new b04(this, (byte) 15));
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (cm.R1()) {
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
    public final boolean l(ActionBarLayout actionBarLayout, xv5 xv5Var) {
        org.telegram.ui.ActionBar.e eVar = xv5Var.a;
        return true;
    }

    @Override
    public final void onBackPressed() {
        ActionBarLayout actionBarLayout;
        if (this.b.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.q0().V0()) {
            PhotoViewer.q0().A(true, false);
        } else if (cm.R1() && (actionBarLayout = this.d) != null) {
            if (actionBarLayout.getView().getVisibility() == 0) {
                this.d.E();
            } else {
                this.c.E();
            }
        } else {
            this.c.E();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        ActionBarLayout actionBarLayout;
        cm.v(this, configuration);
        cm.u3(getWindow());
        super.onConfigurationChanged(configuration);
        if (!cm.R1() || (actionBarLayout = this.c) == null) {
            return;
        }
        actionBarLayout.getView().getViewTreeObserver().addOnGlobalLayoutListener(new vq(this, (byte) 3));
    }

    @Override
    public final void onCreate(Bundle bundle) {
        boolean z;
        int i;
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(2131755318);
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        if (!hwa.r.isEmpty() && !hwa.z) {
            try {
                getWindow().setFlags(8192, 8192);
                cm.i2();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!hwa.r.isEmpty() && hwa.w) {
            hwa.A = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = cm.a;
        j6c.P(this);
        j6c.G(this, false);
        this.c = new ActionBarLayout(this, false);
        tw3 tw3Var = new tw3(this);
        this.f = tw3Var;
        setContentView(tw3Var, new ViewGroup.LayoutParams(-1, -1));
        if (cm.R1()) {
            getWindow().setSoftInputMode(16);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f.addView(relativeLayout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            relativeLayout.setLayoutParams(layoutParams);
            je4 je4Var = new je4(this, null, (byte) 0);
            this.e = je4Var;
            je4Var.setOccupyStatusBar(false);
            this.e.O(j6c.p0());
            relativeLayout.addView(this.e, zdf.w(-1, -1));
            relativeLayout.addView(this.c.getView(), zdf.w(-1, -1));
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(2130706432);
            relativeLayout.addView(frameLayout, zdf.w(-1, -1));
            frameLayout.setOnTouchListener(new c7(this, (byte) 5));
            frameLayout.setOnClickListener(new p20((byte) 4));
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.d = actionBarLayout;
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            this.d.setBackgroundView(frameLayout);
            this.d.setUseAlphaAnimations(true);
            this.d.getView().setBackgroundResource(2131230903);
            ViewGroup view = this.d.getView();
            if (cm.Q1()) {
                i = 528;
            } else {
                i = 700;
            }
            relativeLayout.addView(view, zdf.w(530, i));
            this.d.setFragmentStack(H);
            this.d.setDelegate(this);
            this.d.setDrawerLayoutContainer(this.f);
        } else {
            RelativeLayout relativeLayout2 = new RelativeLayout(this);
            this.f.addView(relativeLayout2, zdf.c(-1.0f, -1));
            je4 je4Var2 = new je4(this, null, (byte) 1);
            this.e = je4Var2;
            je4Var2.setOccupyStatusBar(false);
            this.e.O(j6c.p0());
            relativeLayout2.addView(this.e, zdf.w(-1, -1));
            relativeLayout2.addView(this.c.getView(), zdf.w(-1, -1));
        }
        this.f.setParentActionBarLayout(this.c);
        this.c.setDrawerLayoutContainer(this.f);
        this.c.setFragmentStack(y);
        this.c.setDelegate(this);
        me8 me8Var = new me8(this);
        this.b = me8Var;
        this.f.addView(me8Var, zdf.c(-1.0f, -1));
        v18.e().k(v18.p4, this);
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
        d(intent, false, z, false, ztc.w0, 0);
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
        if (cm.R1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.J();
        }
    }

    @Override
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        d(intent, true, false, false, ztc.w0, 0);
    }

    @Override
    public final void onPause() {
        ActionBarLayout actionBarLayout;
        super.onPause();
        this.c.L();
        if (cm.R1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.L();
        }
        org.telegram.messenger.a.H = true;
        rz3 rz3Var = this.x;
        if (rz3Var != null) {
            cm.r(rz3Var);
            this.x = null;
        }
        if (!hwa.r.isEmpty()) {
            hwa.A = (int) (SystemClock.elapsedRealtime() / 1000);
            rz3 rz3Var2 = new rz3(this, (byte) 3);
            this.x = rz3Var2;
            if (hwa.w) {
                cm.g3(rz3Var2, 1000L);
            } else {
                int i = hwa.x;
                if (i != 0) {
                    cm.g3(rz3Var2, (i * 1000) + 1000);
                }
            }
        } else {
            hwa.A = 0;
        }
        hwa.x();
        me8 me8Var = this.b;
        if (me8Var != null) {
            me8Var.k();
        }
    }

    @Override
    public final void onResume() {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        super.onResume();
        this.c.M();
        if (cm.R1() && (actionBarLayout3 = this.d) != null) {
            actionBarLayout3.M();
        }
        org.telegram.messenger.a.H = false;
        rz3 rz3Var = this.x;
        if (rz3Var != null) {
            cm.r(rz3Var);
            this.x = null;
        }
        if (cm.q2(true)) {
            i();
        }
        if (hwa.A != 0) {
            hwa.A = 0;
            hwa.x();
        }
        int visibility = this.b.getVisibility();
        ActionBarLayout actionBarLayout4 = this.c;
        if (visibility != 0) {
            actionBarLayout4.M();
            if (cm.R1() && (actionBarLayout2 = this.d) != null) {
                actionBarLayout2.M();
                return;
            }
            return;
        }
        actionBarLayout4.l();
        if (cm.R1() && (actionBarLayout = this.d) != null) {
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
