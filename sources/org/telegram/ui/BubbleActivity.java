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
public class BubbleActivity extends eh0 implements tn5 {
    public static BubbleActivity b0;
    public boolean Q;
    public final ArrayList R = new ArrayList();
    public o38 S;
    public ActionBarLayout T;
    public ls3 U;
    public Intent V;
    public boolean W;
    public int X;
    public boolean Y;
    public p1 Z;
    public long a0;

    public final void A() {
        if (this.S == null) {
            return;
        }
        vja.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().A(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.S.m(false, -1, -1, null);
        vja.B = true;
        this.S.setDelegate(new ng0(this, (byte) 17));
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
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                gl.r(p1Var);
                this.Z = null;
            }
            this.Q = true;
            b0 = null;
        }
        finish();
        return false;
    }

    @Override
    public final boolean l(ActionBarLayout actionBarLayout, un5 un5Var) {
        org.telegram.ui.ActionBar.e eVar = un5Var.a;
        return true;
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        dn2 dn2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (dn2Var = themeEditorView.m) != null) {
            dn2Var.s(i, i2, intent);
        }
        if (!this.T.getFragmentStack().isEmpty()) {
            ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.R.size() == 1) {
            super.onBackPressed();
        } else if (this.S.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.r0().V0()) {
            PhotoViewer.r0().A(true, false);
        } else {
            this.T.G();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        gl.v(this, configuration);
        gl.s3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        boolean z;
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(2131755318);
        getWindow().setBackgroundDrawable(new x9((byte) 0));
        if (!vja.r.isEmpty() && !vja.z) {
            try {
                getWindow().setFlags(8192, 8192);
                gl.g2();
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!vja.r.isEmpty() && vja.w) {
            vja.A = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = gl.a;
        ctb.S(this);
        ctb.J(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.T = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.T.setRemoveActionBarExtraHeight(true);
        ls3 ls3Var = new ls3(this);
        this.U = ls3Var;
        setContentView(ls3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.U.addView(relativeLayout, uxe.c(-1.0f, -1));
        relativeLayout.addView(this.T.getView(), uxe.w(-1, -1));
        this.U.setParentActionBarLayout(this.T);
        this.T.setDrawerLayoutContainer(this.U);
        this.T.setFragmentStack(this.R);
        this.T.setDelegate(this);
        o38 o38Var = new o38(this);
        this.S = o38Var;
        this.U.addView(o38Var, uxe.c(-1.0f, -1));
        nr7.e().k(nr7.n4, this);
        this.T.Z();
        Intent intent = getIntent();
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        z(intent, false, z, false, bgc.t0);
        b0 = this;
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        int i = this.P;
        if (i != -1) {
            ot7.l0.c(new gq2((jr7) ot7.n(k5.a(i).a), false, this.a0, (byte) 1));
            ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                gl.r(p1Var);
                this.Z = null;
            }
            this.Q = true;
            b0 = null;
        }
        b0 = null;
    }

    @Override
    public final void onLowMemory() {
        super.onLowMemory();
        this.T.K();
    }

    @Override
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, bgc.t0);
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.T.M();
        org.telegram.messenger.a.E = true;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            gl.r(p1Var);
            this.Z = null;
        }
        if (!vja.r.isEmpty()) {
            vja.A = (int) (SystemClock.elapsedRealtime() / 1000);
            p1 p1Var2 = new p1(this, (byte) 11);
            this.Z = p1Var2;
            if (vja.w) {
                gl.e3(p1Var2, 1000L);
            } else {
                int i = vja.x;
                if (i != 0) {
                    gl.e3(p1Var2, (i * 1000) + 1000);
                }
            }
        } else {
            vja.A = 0;
        }
        vja.x();
        o38 o38Var = this.S;
        if (o38Var != null) {
            o38Var.k();
        }
        b0 = null;
    }

    @Override
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (!w(i, strArr, iArr)) {
            return;
        }
        if (!this.T.getFragmentStack().isEmpty()) {
            ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
        }
        spc.h(iArr, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.T.N();
        org.telegram.messenger.a.E = false;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            gl.r(p1Var);
            this.Z = null;
        }
        if (gl.o2(true)) {
            A();
        }
        if (vja.A != 0) {
            vja.A = 0;
            vja.x();
        }
        int visibility = this.S.getVisibility();
        ActionBarLayout actionBarLayout = this.T;
        if (visibility != 0) {
            actionBarLayout.N();
        } else {
            actionBarLayout.l();
            this.S.l();
        }
        b0 = this;
    }

    public final void z(Intent intent, boolean z, boolean z2, boolean z3, int i) {
        ov1 ov1Var;
        if (!z3 && (gl.o2(true) || vja.B)) {
            A();
            this.V = intent;
            this.W = z;
            this.Y = z2;
            this.X = i;
            bgc.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", bgc.t0);
        this.P = intExtra;
        if (!bgc.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() != null && intent.getAction().startsWith("com.tmessages.openchat")) {
            long longExtra = intent.getLongExtra("chatId", 0L);
            long longExtra2 = intent.getLongExtra("userId", 0L);
            Bundle bundle = new Bundle();
            if (longExtra2 != 0) {
                this.a0 = longExtra2;
                bundle.putLong("user_id", longExtra2);
            } else {
                this.a0 = -longExtra;
                bundle.putLong("chat_id", longExtra);
            }
            ov1Var = new ov1(bundle);
            ov1Var.setInBubbleMode(true);
            ov1Var.setCurrentAccount(this.P);
        } else {
            ov1Var = null;
        }
        if (ov1Var == null) {
            finish();
            return;
        }
        nr7.f(this.P).k(nr7.s, Long.valueOf(this.a0));
        this.T.Z();
        this.T.b(-1, ov1Var);
        ot7.l0.c(new gq2((jr7) ot7.n(k5.a(this.P).a), true, this.a0, (byte) 1));
        ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        this.T.e0();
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
