package org.telegram.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ThemeEditorView;
public class BubbleActivity extends pj0 implements dx5 {
    public static BubbleActivity e0;
    public boolean T;
    public final ArrayList U = new ArrayList();
    public ag8 V;
    public ActionBarLayout W;
    public by3 X;
    public Intent Y;
    public boolean Z;
    public int a0;
    public boolean b0;
    public o1 c0;
    public long d0;

    public final void A() {
        if (this.V == null) {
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
        this.V.m(false, -1, -1, null);
        yxa.A = true;
        this.V.setDelegate(new wg0(this, (byte) 19));
    }

    @Override
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() > 1) {
            return true;
        }
        if (!this.T) {
            o1 o1Var = this.c0;
            if (o1Var != null) {
                cn.r(o1Var);
                this.c0 = null;
            }
            this.T = true;
            e0 = null;
        }
        finish();
        return false;
    }

    @Override
    public final boolean l(ActionBarLayout actionBarLayout, ex5 ex5Var) {
        org.telegram.ui.ActionBar.e eVar = ex5Var.a;
        return true;
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        rq2 rq2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (rq2Var = themeEditorView.m) != null) {
            rq2Var.v(i, i2, intent);
        }
        if (!this.W.getFragmentStack().isEmpty()) {
            ((org.telegram.ui.ActionBar.e) this.W.getFragmentStack().get(this.W.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.U.size() == 1) {
            super.onBackPressed();
        } else if (this.V.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.r0().W0()) {
            PhotoViewer.r0().C(true, false);
        } else {
            this.W.F();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        cn.v(this, configuration);
        cn.v3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        boolean z;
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
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.W = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.W.setRemoveActionBarExtraHeight(true);
        by3 by3Var = new by3(this);
        this.X = by3Var;
        setContentView(by3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.X.addView(relativeLayout, mgf.c(-1.0f, -1));
        relativeLayout.addView(this.W.getView(), mgf.w(-1, -1));
        this.X.setParentActionBarLayout(this.W);
        this.W.setDrawerLayoutContainer(this.X);
        this.W.setFragmentStack(this.U);
        this.W.setDelegate(this);
        ag8 ag8Var = new ag8(this);
        this.V = ag8Var;
        this.X.addView(ag8Var, mgf.c(-1.0f, -1));
        j38.e().k(j38.t4, this);
        this.W.Z();
        Intent intent = getIntent();
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        z(intent, false, z, false, hwc.w0);
        e0 = this;
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        int i = this.S;
        if (i != -1) {
            h58.o0.b(new wt2((f38) h58.n(k5.a(i).a), false, this.d0, (byte) 2));
            ConnectionsManager.getInstance(k5.a(this.S).a).setAppPaused(false, false);
        }
        if (!this.T) {
            o1 o1Var = this.c0;
            if (o1Var != null) {
                cn.r(o1Var);
                this.c0 = null;
            }
            this.T = true;
            e0 = null;
        }
        e0 = null;
    }

    @Override
    public final void onLowMemory() {
        super.onLowMemory();
        this.W.K();
    }

    @Override
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, hwc.w0);
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.W.M();
        org.telegram.messenger.a.H = true;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            cn.r(o1Var);
            this.c0 = null;
        }
        if (!yxa.q.isEmpty()) {
            yxa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            o1 o1Var2 = new o1(this, (byte) 11);
            this.c0 = o1Var2;
            if (yxa.v) {
                cn.h3(o1Var2, 1000L);
            } else {
                int i = yxa.w;
                if (i != 0) {
                    cn.h3(o1Var2, (i * 1000) + 1000);
                }
            }
        } else {
            yxa.z = 0;
        }
        yxa.z();
        ag8 ag8Var = this.V;
        if (ag8Var != null) {
            ag8Var.k();
        }
        e0 = null;
    }

    @Override
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (!w(i, strArr, iArr)) {
            return;
        }
        if (!this.W.getFragmentStack().isEmpty()) {
            ((org.telegram.ui.ActionBar.e) this.W.getFragmentStack().get(this.W.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
        }
        r7d.h(iArr, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.W.N();
        org.telegram.messenger.a.H = false;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            cn.r(o1Var);
            this.c0 = null;
        }
        if (cn.r2(true)) {
            A();
        }
        if (yxa.z != 0) {
            yxa.z = 0;
            yxa.z();
        }
        int visibility = this.V.getVisibility();
        ActionBarLayout actionBarLayout = this.W;
        if (visibility != 0) {
            actionBarLayout.N();
        } else {
            actionBarLayout.m();
            this.V.l();
        }
        e0 = this;
    }

    public final void z(Intent intent, boolean z, boolean z2, boolean z3, int i) {
        yx1 yx1Var;
        if (!z3 && (cn.r2(true) || yxa.A)) {
            A();
            this.Y = intent;
            this.Z = z;
            this.b0 = z2;
            this.a0 = i;
            hwc.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", hwc.w0);
        this.S = intExtra;
        if (!hwc.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() != null && intent.getAction().startsWith("com.tmessages.openchat")) {
            long longExtra = intent.getLongExtra("chatId", 0L);
            long longExtra2 = intent.getLongExtra("userId", 0L);
            Bundle bundle = new Bundle();
            if (longExtra2 != 0) {
                this.d0 = longExtra2;
                bundle.putLong("user_id", longExtra2);
            } else {
                this.d0 = -longExtra;
                bundle.putLong("chat_id", longExtra);
            }
            yx1Var = new yx1(bundle);
            yx1Var.setInBubbleMode(true);
            yx1Var.setCurrentAccount(this.S);
        } else {
            yx1Var = null;
        }
        if (yx1Var == null) {
            finish();
            return;
        }
        j38.f(this.S).k(j38.s, Long.valueOf(this.d0));
        this.W.Z();
        this.W.b(-1, yx1Var);
        h58.o0.b(new wt2((f38) h58.n(k5.a(this.S).a), true, this.d0, (byte) 2));
        ConnectionsManager.getInstance(k5.a(this.S).a).setAppPaused(false, false);
        this.W.e0();
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void e(int[] iArr) {
    }

    @Override
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
