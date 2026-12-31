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
public class BubbleActivity extends ni0 implements bo5 {
    public static BubbleActivity e0;
    public boolean T;
    public final ArrayList U = new ArrayList();
    public g58 V;
    public ActionBarLayout W;
    public ft3 X;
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
        oia.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.B0() && PhotoViewer.q0().W0()) {
            PhotoViewer.q0().A(false, true);
        } else if (l.F() && l.u().Z) {
            l.u().l(false, true);
        }
        this.V.m(false, -1, -1, null);
        oia.A = true;
        this.V.setDelegate(new uf0(this, (byte) 19));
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
                pm.r(o1Var);
                this.c0 = null;
            }
            this.T = true;
            e0 = null;
        }
        finish();
        return false;
    }

    @Override
    public final boolean l(ActionBarLayout actionBarLayout, co5 co5Var) {
        org.telegram.ui.ActionBar.e eVar = co5Var.a;
        return true;
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        hm2 hm2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (hm2Var = themeEditorView.m) != null) {
            hm2Var.A(i, i2, intent);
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
        } else if (PhotoViewer.q0().W0()) {
            PhotoViewer.q0().A(true, false);
        } else {
            this.W.F();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        pm.v(this, configuration);
        pm.w3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        boolean z;
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(2131755318);
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        if (!oia.q.isEmpty() && !oia.y) {
            try {
                getWindow().setFlags(8192, 8192);
                pm.j2();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!oia.q.isEmpty() && oia.v) {
            oia.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = pm.a;
        ave.Q(this);
        ave.H(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.W = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.W.setRemoveActionBarExtraHeight(true);
        ft3 ft3Var = new ft3(this);
        this.X = ft3Var;
        setContentView(ft3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.X.addView(relativeLayout, g2i.c(-1.0f, -1));
        relativeLayout.addView(this.W.getView(), g2i.w(-1, -1));
        this.X.setParentActionBarLayout(this.W);
        this.W.setDrawerLayoutContainer(this.X);
        this.W.setFragmentStack(this.U);
        this.W.setDelegate(this);
        g58 g58Var = new g58(this);
        this.V = g58Var;
        this.X.addView(g58Var, g2i.c(-1.0f, -1));
        ws7.e().k(ws7.t4, this);
        this.W.Z();
        Intent intent = getIntent();
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        z(intent, false, z, false, zhf.w0);
        e0 = this;
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        int i = this.S;
        if (i != -1) {
            vu7.o0.b(new lp2((ss7) vu7.o(l5.a(i).a), false, this.d0, (byte) 2));
            ConnectionsManager.getInstance(l5.a(this.S).a).setAppPaused(false, false);
        }
        if (!this.T) {
            o1 o1Var = this.c0;
            if (o1Var != null) {
                pm.r(o1Var);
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
        z(intent, true, false, false, zhf.w0);
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.W.M();
        org.telegram.messenger.a.H = true;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            pm.r(o1Var);
            this.c0 = null;
        }
        if (!oia.q.isEmpty()) {
            oia.z = (int) (SystemClock.elapsedRealtime() / 1000);
            o1 o1Var2 = new o1(this, (byte) 12);
            this.c0 = o1Var2;
            if (oia.v) {
                pm.i3(o1Var2, 1000L);
            } else {
                int i = oia.w;
                if (i != 0) {
                    pm.i3(o1Var2, (i * 1000) + 1000);
                }
            }
        } else {
            oia.z = 0;
        }
        oia.z();
        g58 g58Var = this.V;
        if (g58Var != null) {
            g58Var.k();
        }
        e0 = null;
    }

    @Override
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (!v(i, strArr, iArr)) {
            return;
        }
        if (!this.W.getFragmentStack().isEmpty()) {
            ((org.telegram.ui.ActionBar.e) this.W.getFragmentStack().get(this.W.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
        }
        mtf.h(iArr, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.W.N();
        org.telegram.messenger.a.H = false;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            pm.r(o1Var);
            this.c0 = null;
        }
        if (pm.r2(true)) {
            A();
        }
        if (oia.z != 0) {
            oia.z = 0;
            oia.z();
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
        wu1 wu1Var;
        if (!z3 && (pm.r2(true) || oia.A)) {
            A();
            this.Y = intent;
            this.Z = z;
            this.b0 = z2;
            this.a0 = i;
            zhf.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", zhf.w0);
        this.S = intExtra;
        if (!zhf.q(intExtra)) {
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
            wu1Var = new wu1(bundle);
            wu1Var.setInBubbleMode(true);
            wu1Var.setCurrentAccount(this.S);
        } else {
            wu1Var = null;
        }
        if (wu1Var == null) {
            finish();
            return;
        }
        ws7.f(this.S).k(ws7.s, Long.valueOf(this.d0));
        this.W.Z();
        this.W.b(-1, wu1Var);
        vu7.o0.b(new lp2((ss7) vu7.o(l5.a(this.S).a), true, this.d0, (byte) 2));
        ConnectionsManager.getInstance(l5.a(this.S).a).setAppPaused(false, false);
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
