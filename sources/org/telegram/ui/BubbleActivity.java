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
public class BubbleActivity extends ti0 implements fr5 {
    public static BubbleActivity e0;
    public boolean T;
    public final ArrayList U = new ArrayList();
    public a88 V;
    public ActionBarLayout W;
    public uu3 X;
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
        fna.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().A(false, true);
        } else if (l.F() && l.u().Z) {
            l.u().l(false, true);
        }
        this.V.m(false, -1, -1, null);
        fna.A = true;
        this.V.setDelegate(new ag0(this, (byte) 19));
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
                nm.r(o1Var);
                this.c0 = null;
            }
            this.T = true;
            e0 = null;
        }
        finish();
        return false;
    }

    @Override
    public final boolean l(ActionBarLayout actionBarLayout, gr5 gr5Var) {
        org.telegram.ui.ActionBar.e eVar = gr5Var.a;
        return true;
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        un2 un2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (un2Var = themeEditorView.m) != null) {
            un2Var.x(i, i2, intent);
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
        } else if (PhotoViewer.s0().W0()) {
            PhotoViewer.s0().A(true, false);
        } else {
            this.W.F();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        nm.v(this, configuration);
        nm.w3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        boolean z;
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(2131755318);
        getWindow().setBackgroundDrawable(new z9((byte) 0));
        if (!fna.q.isEmpty() && !fna.y) {
            try {
                getWindow().setFlags(8192, 8192);
                nm.j2();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!fna.q.isEmpty() && fna.v) {
            fna.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = nm.a;
        aje.Q(this);
        aje.H(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.W = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.W.setRemoveActionBarExtraHeight(true);
        uu3 uu3Var = new uu3(this);
        this.X = uu3Var;
        setContentView(uu3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.X.addView(relativeLayout, nqh.c(-1.0f, -1));
        relativeLayout.addView(this.W.getView(), nqh.w(-1, -1));
        this.X.setParentActionBarLayout(this.W);
        this.W.setDrawerLayoutContainer(this.X);
        this.W.setFragmentStack(this.U);
        this.W.setDelegate(this);
        a88 a88Var = new a88(this);
        this.V = a88Var;
        this.X.addView(a88Var, nqh.c(-1.0f, -1));
        yv7.e().k(yv7.t4, this);
        this.W.Z();
        Intent intent = getIntent();
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        z(intent, false, z, false, b6f.w0);
        e0 = this;
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        int i = this.S;
        if (i != -1) {
            xx7.o0.b(new zq2((uv7) xx7.n(j5.a(i).a), false, this.d0, (byte) 2));
            ConnectionsManager.getInstance(j5.a(this.S).a).setAppPaused(false, false);
        }
        if (!this.T) {
            o1 o1Var = this.c0;
            if (o1Var != null) {
                nm.r(o1Var);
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
        z(intent, true, false, false, b6f.w0);
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.W.M();
        org.telegram.messenger.a.H = true;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            nm.r(o1Var);
            this.c0 = null;
        }
        if (!fna.q.isEmpty()) {
            fna.z = (int) (SystemClock.elapsedRealtime() / 1000);
            o1 o1Var2 = new o1(this, (byte) 12);
            this.c0 = o1Var2;
            if (fna.v) {
                nm.i3(o1Var2, 1000L);
            } else {
                int i = fna.w;
                if (i != 0) {
                    nm.i3(o1Var2, (i * 1000) + 1000);
                }
            }
        } else {
            fna.z = 0;
        }
        fna.z();
        a88 a88Var = this.V;
        if (a88Var != null) {
            a88Var.k();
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
        lhf.h(iArr, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.W.N();
        org.telegram.messenger.a.H = false;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            nm.r(o1Var);
            this.c0 = null;
        }
        if (nm.r2(true)) {
            A();
        }
        if (fna.z != 0) {
            fna.z = 0;
            fna.z();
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
        yv1 yv1Var;
        if (!z3 && (nm.r2(true) || fna.A)) {
            A();
            this.Y = intent;
            this.Z = z;
            this.b0 = z2;
            this.a0 = i;
            b6f.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", b6f.w0);
        this.S = intExtra;
        if (!b6f.q(intExtra)) {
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
            yv1Var = new yv1(bundle);
            yv1Var.setInBubbleMode(true);
            yv1Var.setCurrentAccount(this.S);
        } else {
            yv1Var = null;
        }
        if (yv1Var == null) {
            finish();
            return;
        }
        yv7.f(this.S).k(yv7.s, Long.valueOf(this.d0));
        this.W.Z();
        this.W.b(-1, yv1Var);
        xx7.o0.b(new zq2((uv7) xx7.n(j5.a(this.S).a), true, this.d0, (byte) 2));
        ConnectionsManager.getInstance(j5.a(this.S).a).setAppPaused(false, false);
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
