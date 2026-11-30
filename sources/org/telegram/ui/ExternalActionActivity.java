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
public class ExternalActionActivity extends Activity implements rl5 {
    public boolean a;
    public e18 b;
    public ActionBarLayout c;
    public ActionBarLayout d;
    public jpa e;
    public nr3 f;
    public Intent h;
    public boolean n;
    public int r;
    public boolean s;
    public boolean w;
    public i04 x;
    public static final ArrayList y = new ArrayList();
    public static final ArrayList E = new ArrayList();

    @Override
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (gl.P1() && actionBarLayout == this.d) {
            this.c.W(z, z);
        }
    }

    public final boolean c(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (z3 || (!gl.o2(true) && !kha.B)) {
            return true;
        }
        i();
        this.h = intent;
        this.n = z;
        this.w = z2;
        this.r = i;
        this.s = i2;
        pdc.h(i).u(false);
        return false;
    }

    public void d(final Intent intent, final boolean z, final boolean z2, final boolean z3, final int i, int i2) {
        if (!c(intent, z, z2, z3, i, i2)) {
            return;
        }
        if ("org.telegram.passport.AUTHORIZE".equals(intent.getAction())) {
            if (i2 == 0) {
                int c = pdc.c();
                if (c == 0) {
                    this.h = intent;
                    this.n = z;
                    this.w = z2;
                    this.r = i;
                    this.s = i2;
                    vi6 vi6Var = new vi6();
                    if (gl.P1()) {
                        this.d.b(-1, vi6Var);
                    } else {
                        this.c.b(-1, vi6Var);
                    }
                    if (!gl.P1()) {
                        this.e.setVisibility(8);
                    }
                    this.c.e0();
                    if (gl.P1()) {
                        this.d.e0();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    String M0 = sc6.M0(2131689472, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = sc6.M0(2131746925, null);
                    b00.u(null, 2131747550, alertDialog$Builder, null);
                    return;
                } else if (c >= 2) {
                    hd i3 = ij.i(this, new ej() {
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
                            if (i4 != i6 && i4 != (i5 = pdc.t0)) {
                                ConnectionsManager.getInstance(i5).setAppPaused(true, false);
                                pdc.t0 = i4;
                                pdc.h(0).u(false);
                                if (!a.x) {
                                    ConnectionsManager.getInstance(pdc.t0).setAppPaused(false, false);
                                }
                            }
                            externalActionActivity.d(intent2, z4, z5, z6, i4, 1);
                        }
                    });
                    i3.show();
                    i3.setCanceledOnTouchOutside(false);
                    i3.setOnDismissListener(new o1(this, (byte) 19));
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
                hd hdVar2 = new hd(3, null, this);
                hdVar2.setOnCancelListener(new i84((byte) 0, i, iArr));
                hdVar2.show();
                iArr[0] = ConnectionsManager.getInstance(i).sendRequest(getauthorizationform, new w81(this, iArr, i, hdVar2, getauthorizationform, stringExtra2, stringExtra, (byte) 1), 10);
                return;
            }
            finish();
            return;
        }
        if (gl.P1()) {
            if (this.d.getFragmentStack().isEmpty()) {
                this.d.b(-1, new a71());
            }
        } else if (this.c.getFragmentStack().isEmpty()) {
            this.c.b(-1, new a71());
        }
        if (!gl.P1()) {
            this.e.setVisibility(8);
        }
        this.c.e0();
        if (gl.P1()) {
            this.d.e0();
        }
        intent.setAction(null);
    }

    public final void f() {
        ActionBarLayout actionBarLayout;
        if (gl.P1() && (actionBarLayout = this.d) != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) actionBarLayout.getView().getLayoutParams();
            Point point = gl.q;
            layoutParams.leftMargin = (point.x - layoutParams.width) / 2;
            int i = gl.m;
            layoutParams.topMargin = (((point.y - layoutParams.height) - i) / 2) + i;
            this.d.getView().setLayoutParams(layoutParams);
            if (gl.O1() && getResources().getConfiguration().orientation != 2) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = -1;
                this.c.getView().setLayoutParams(layoutParams2);
                return;
            }
            int i2 = (point.x / 100) * 35;
            if (i2 < gl.M(320.0f)) {
                i2 = gl.M(320.0f);
            }
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
            layoutParams3.width = i2;
            layoutParams3.height = -1;
            this.c.getView().setLayoutParams(layoutParams3);
            if (gl.O1() && this.c.getFragmentStack().size() == 2) {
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
        i04 i04Var = this.x;
        if (i04Var != null) {
            gl.r(i04Var);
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
        kha.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
            PhotoViewer.q0().A(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.b.m(false, -1, -1, null);
        kha.B = true;
        this.b.setDelegate(new ou3(this, (byte) 16));
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (gl.P1()) {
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
    public final boolean l(ActionBarLayout actionBarLayout, sl5 sl5Var) {
        org.telegram.ui.ActionBar.e eVar = sl5Var.a;
        return true;
    }

    @Override
    public final void onBackPressed() {
        ActionBarLayout actionBarLayout;
        if (this.b.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.q0().V0()) {
            PhotoViewer.q0().A(true, false);
        } else if (gl.P1() && (actionBarLayout = this.d) != null) {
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
        gl.v(this, configuration);
        gl.s3(getWindow());
        super.onConfigurationChanged(configuration);
        if (!gl.P1() || (actionBarLayout = this.c) == null) {
            return;
        }
        actionBarLayout.getView().getViewTreeObserver().addOnGlobalLayoutListener(new up(this, (byte) 3));
    }

    @Override
    public final void onCreate(Bundle bundle) {
        boolean z;
        int i;
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(2131755318);
        getWindow().setBackgroundDrawable(new x9((byte) 0));
        if (!kha.r.isEmpty() && !kha.z) {
            try {
                getWindow().setFlags(8192, 8192);
                gl.g2();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!kha.r.isEmpty() && kha.w) {
            kha.A = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = gl.a;
        pqb.S(this);
        pqb.J(this, false);
        this.c = new ActionBarLayout(this, false);
        nr3 nr3Var = new nr3(this);
        this.f = nr3Var;
        setContentView(nr3Var, new ViewGroup.LayoutParams(-1, -1));
        if (gl.P1()) {
            getWindow().setSoftInputMode(16);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f.addView(relativeLayout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            relativeLayout.setLayoutParams(layoutParams);
            k84 k84Var = new k84(this, null, (byte) 0);
            this.e = k84Var;
            k84Var.setOccupyStatusBar(false);
            this.e.U(pqb.r0());
            relativeLayout.addView(this.e, que.w(-1, -1));
            relativeLayout.addView(this.c.getView(), que.w(-1, -1));
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(2130706432);
            relativeLayout.addView(frameLayout, que.w(-1, -1));
            frameLayout.setOnTouchListener(new a7(this, (byte) 5));
            frameLayout.setOnClickListener(new x00((byte) 4));
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.d = actionBarLayout;
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            this.d.setBackgroundView(frameLayout);
            this.d.setUseAlphaAnimations(true);
            this.d.getView().setBackgroundResource(2131230903);
            ViewGroup view = this.d.getView();
            if (gl.O1()) {
                i = 528;
            } else {
                i = 700;
            }
            relativeLayout.addView(view, que.w(530, i));
            this.d.setFragmentStack(E);
            this.d.setDelegate(this);
            this.d.setDrawerLayoutContainer(this.f);
        } else {
            RelativeLayout relativeLayout2 = new RelativeLayout(this);
            this.f.addView(relativeLayout2, que.c(-1.0f, -1));
            k84 k84Var2 = new k84(this, null, (byte) 1);
            this.e = k84Var2;
            k84Var2.setOccupyStatusBar(false);
            this.e.U(pqb.r0());
            relativeLayout2.addView(this.e, que.w(-1, -1));
            relativeLayout2.addView(this.c.getView(), que.w(-1, -1));
        }
        this.f.setParentActionBarLayout(this.c);
        this.c.setDrawerLayoutContainer(this.f);
        this.c.setFragmentStack(y);
        this.c.setDelegate(this);
        e18 e18Var = new e18(this);
        this.b = e18Var;
        this.f.addView(e18Var, que.c(-1.0f, -1));
        ep7.e().k(ep7.n4, this);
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
        d(intent, false, z, false, pdc.t0, 0);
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
        if (gl.P1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.K();
        }
    }

    @Override
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        d(intent, true, false, false, pdc.t0, 0);
    }

    @Override
    public final void onPause() {
        ActionBarLayout actionBarLayout;
        super.onPause();
        this.c.M();
        if (gl.P1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.M();
        }
        org.telegram.messenger.a.E = true;
        i04 i04Var = this.x;
        if (i04Var != null) {
            gl.r(i04Var);
            this.x = null;
        }
        if (!kha.r.isEmpty()) {
            kha.A = (int) (SystemClock.elapsedRealtime() / 1000);
            i04 i04Var2 = new i04(this, (byte) 1);
            this.x = i04Var2;
            if (kha.w) {
                gl.e3(i04Var2, 1000L);
            } else {
                int i = kha.x;
                if (i != 0) {
                    gl.e3(i04Var2, (i * 1000) + 1000);
                }
            }
        } else {
            kha.A = 0;
        }
        kha.x();
        e18 e18Var = this.b;
        if (e18Var != null) {
            e18Var.k();
        }
    }

    @Override
    public final void onResume() {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        super.onResume();
        this.c.N();
        if (gl.P1() && (actionBarLayout3 = this.d) != null) {
            actionBarLayout3.N();
        }
        org.telegram.messenger.a.E = false;
        i04 i04Var = this.x;
        if (i04Var != null) {
            gl.r(i04Var);
            this.x = null;
        }
        if (gl.o2(true)) {
            i();
        }
        if (kha.A != 0) {
            kha.A = 0;
            kha.x();
        }
        int visibility = this.b.getVisibility();
        ActionBarLayout actionBarLayout4 = this.c;
        if (visibility != 0) {
            actionBarLayout4.N();
            if (gl.P1() && (actionBarLayout2 = this.d) != null) {
                actionBarLayout2.N();
                return;
            }
            return;
        }
        actionBarLayout4.l();
        if (gl.P1() && (actionBarLayout = this.d) != null) {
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
