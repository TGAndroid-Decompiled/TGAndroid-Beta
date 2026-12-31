package org.telegram.ui;

import android.animation.ValueAnimator;
import android.app.KeyguardManager;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public boolean H;
    public boolean I;
    public String J;
    public boolean K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public t7 U;
    public boolean V;
    public final o48 W;
    public p48 X;
    public j96 Y;
    public hh4 Z;
    public d79 a;
    private int autoLockRow;
    public st b;
    public rb9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public xte e;
    public m08 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public cj6 n;
    public TextView r;
    public ImageView s;
    public s53 w;
    public ds4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.H = false;
        this.I = false;
        this.W = new o48(this, (byte) 5);
        this.y = i;
    }

    public static int e0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.autoLockRow;
    }

    public static int f0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.changePasscodeRow;
    }

    public static int i0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.disablePasscodeRow;
    }

    public static int j0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.fingerprintRow;
    }

    public static poa k0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.simpleActionBar;
    }

    public static poa l0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.simpleActionBar;
    }

    public static org.telegram.ui.ActionBar.a m0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.actionBar;
    }

    public static poa n0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.simpleActionBar;
    }

    public static poa o0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.simpleActionBar;
    }

    public static org.telegram.ui.ActionBar.a p0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.actionBar;
    }

    public static int q0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static int r0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static int s0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static org.telegram.ui.ActionBar.e u0() {
        if (!oia.q.isEmpty()) {
            return new PasscodeActivity(2);
        }
        return new x8(6);
    }

    public final void A0() {
        View view;
        float f;
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (x0()) {
            for (vk2 vk2Var : this.n.f) {
                vk2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        if (x0()) {
            view = this.n;
        } else {
            view = this.f;
        }
        if (x0()) {
            f = 10.0f;
        } else {
            f = 4.0f;
        }
        pm.F3(f, view, new o48(this, (byte) 3));
    }

    public final void B0() {
        String obj;
        vk2[] vk2VarArr;
        vk2[] vk2VarArr2;
        if (w0() && this.h.getText().length() == 0) {
            A0();
            return;
        }
        if (x0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        byte b = this.y;
        if (b == 1) {
            if (!this.J.equals(obj)) {
                pm.W3(this.r, true);
                for (vk2 vk2Var : this.n.f) {
                    vk2Var.setText("");
                }
                if (x0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                A0();
                this.n.removeCallbacks(this.W);
                this.n.post(new o48(this, (byte) 0));
                return;
            }
            boolean isEmpty = oia.q.isEmpty();
            try {
                oia.u = new byte[16];
                Utilities.b.nextBytes(oia.u);
                byte[] bytes = this.J.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(oia.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(oia.u, 0, bArr, bytes.length + 16, 16);
                oia.q = Utilities.f(Utilities.o(length, bArr, 0));
            } catch (Exception e) {
                qe4.g(e, true);
            }
            oia.y = true;
            oia.p = this.H ? 1 : 0;
            oia.z();
            this.h.clearFocus();
            pm.x1(this.h);
            for (vk2 vk2Var2 : this.n.f) {
                vk2Var2.clearFocus();
                pm.x1(vk2Var2);
            }
            this.w.setEditText(null);
            t0(new p48(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = oia.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), rf6.a0("TooManyTries", null, 2131743448, rf6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (vk2 vk2Var3 : this.n.f) {
                    vk2Var3.setText("");
                }
                this.h.setText("");
                if (x0()) {
                    this.n.f[0].requestFocus();
                }
                A0();
            } else if (!oia.g(obj)) {
                oia.r();
                this.h.setText("");
                for (vk2 vk2Var4 : this.n.f) {
                    vk2Var4.setText("");
                }
                if (x0()) {
                    this.n.f[0].requestFocus();
                }
                A0();
            } else {
                oia.t = 0;
                oia.z();
                this.h.clearFocus();
                pm.x1(this.h);
                for (vk2 vk2Var5 : this.n.f) {
                    vk2Var5.clearFocus();
                    pm.x1(vk2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    t0(new o48(this, (byte) 1));
                } else {
                    t0(new o48(this, (byte) 2));
                }
            }
        }
    }

    public final void C0() {
        String obj;
        if ((this.H && this.h.getText().length() == 0) || (!this.H && this.n.getCode().length() != 4)) {
            A0();
            return;
        }
        t7 t7Var = this.U;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        this.d.setText(rf6.M0(2131751738, null));
        this.e.setText(pm.X2(rf6.M0(2131747188, null)));
        if (x0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.J = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (vk2 vk2Var : this.n.f) {
            vk2Var.setText("");
        }
        E0();
        this.I = true;
    }

    public final void D0(boolean z, boolean z2) {
        t43 t43Var;
        if (z) {
            pm.x1(this.fragmentView);
            pm.b3(getParentActivity(), this.classGuid);
        } else {
            pm.D2(getParentActivity(), this.classGuid);
        }
        int i = 0;
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            s53 s53Var = this.w;
            if (!z) {
                i = 8;
            }
            s53Var.setVisibility(i);
            s53 s53Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            s53Var2.setAlpha(f);
            s53 s53Var3 = this.w;
            if (!z) {
                f2 = pm.M(230.0f);
            }
            s53Var3.setTranslationY(f2);
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(150L);
        if (z) {
            t43Var = t43.f;
        } else {
            t43Var = dv3.e;
        }
        duration.setInterpolator(t43Var);
        duration.addUpdateListener(new c76(this, (byte) 13));
        duration.addListener(new ij4(this, z, (byte) 17));
        duration.start();
    }

    public final void E0() {
        if (x0()) {
            this.n.f[0].requestFocus();
            if (!v0()) {
                pm.J3(this.n.f[0]);
            }
        } else if (w0()) {
            this.h.requestFocus();
            pm.J3(this.h);
        }
    }

    public final void F0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751629;
        byte b = this.y;
        if (b == 2) {
            charSequence = rf6.M0(2131751034, null);
        } else if (b == 3) {
            charSequence = rf6.M0(2131742600, null);
        } else if (!this.I) {
            if (!this.H) {
                i = 2131751630;
            } else {
                i = 2131751629;
            }
            charSequence = rf6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(rf6.M0(2131751034, null), z, false);
        } else if (b == 3) {
            this.e.setText(rf6.M0(2131742600, null));
        } else if (!this.I) {
            xte xteVar = this.e;
            if (!this.H) {
                i2 = 2131751630;
            }
            xteVar.a(rf6.M0(i2, null), z, false);
        }
        if (x0()) {
            pm.Y3(this.n, true, 1.0f, true, z);
            pm.Y3(this.f, false, 1.0f, true, z);
        } else if (w0()) {
            pm.Y3(this.n, false, 1.0f, true, z);
            pm.Y3(this.f, true, 1.0f, true, z);
        }
        if (w0()) {
            p48 p48Var = new p48(this, z, (byte) 1);
            this.X = p48Var;
            pm.i3(p48Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        D0(v0(), z);
        E0();
    }

    public final void H0() {
        this.M = -1;
        this.N = -1;
        this.fingerprintRow = -1;
        this.O = -1;
        this.P = -1;
        this.K = true;
        this.T = 3;
        this.changePasscodeRow = 2;
        try {
            if (new xk0(new wk0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = pm.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.T;
                    this.T = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            qe4.g(th, true);
        }
        int i2 = this.T;
        this.autoLockRow = i2;
        this.T = i2 + 2;
        this.L = i2 + 1;
        if (getMessagesController().r4.D0.f) {
            int i3 = this.T;
            this.M = i3;
            this.T = i3 + 2;
            this.N = i3 + 1;
            if (l85.i(org.telegram.messenger.a.b)) {
                int i4 = this.T;
                this.T = i4 + 1;
                this.O = i4;
            }
            int i5 = this.T;
            this.T = i5 + 1;
            this.P = i5;
        }
        int i6 = this.T;
        this.Q = i6;
        this.R = i6 + 1;
        this.S = i6 + 2;
        this.T = i6 + 4;
        this.disablePasscodeRow = i6 + 3;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final android.view.View createView(android.content.Context r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                H0();
                st stVar = this.b;
                if (stVar != null) {
                    stVar.f();
                }
            }
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.U6));
        if (this.y != 0) {
            arrayList.add(new dwe(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
        }
        arrayList.add(new dwe(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A8));
        arrayList.add(new dwe(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.y8));
        arrayList.add(new dwe(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.z8));
        arrayList.add(new dwe(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.x6));
        arrayList.add(new dwe(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
        arrayList.add(new dwe(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
        arrayList.add(new dwe(this.c, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        arrayList.add(new dwe(this.c, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.H6));
        return arrayList;
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        if (this.y != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        if (this.y == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        vk2[] vk2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        D0(v0(), false);
        d79 d79Var = this.a;
        if (d79Var != null) {
            if (!pm.Q1()) {
                Point point = pm.q;
                if (point.x < point.y) {
                    i = 0;
                    d79Var.setVisibility(i);
                }
            }
            i = 8;
            d79Var.setVisibility(i);
        }
        cj6 cj6Var = this.n;
        if (cj6Var != null && (vk2VarArr = cj6Var.f) != null) {
            for (vk2 vk2Var : vk2VarArr) {
                vk2Var.setShowSoftInputOnFocusCompat(!v0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        H0();
        if (this.y == 0) {
            ws7.e().b(this, ws7.p0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            ws7.e().n(this, ws7.p0);
        }
        pm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        pm.D2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        st stVar = this.b;
        if (stVar != null) {
            stVar.f();
        }
        if (this.y != 0 && !v0()) {
            pm.i3(new o48(this, (byte) 6), 200L);
        }
        pm.a3(getParentActivity(), this.classGuid);
        if (v0()) {
            pm.x1(this.fragmentView);
            pm.b3(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                bwe.l(editTextBoldCursor, 30, ave.f6, null);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.y != 0) {
            E0();
        }
    }

    public final void t0(Runnable runnable) {
        if (!x0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            cj6 cj6Var = this.n;
            vk2[] vk2VarArr = cj6Var.f;
            if (i < vk2VarArr.length) {
                vk2 vk2Var = vk2VarArr[i];
                vk2Var.postDelayed(new q48(vk2Var, (byte) 0), i * 75);
                i++;
            } else {
                cj6Var.postDelayed(new dr7(this, runnable, (byte) 21), (vk2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        if (this.y == 0) {
            return true;
        }
        return false;
    }

    public final boolean v0() {
        if (x0() && this.y != 0 && !pm.S1()) {
            Point point = pm.q;
            if (point.x < point.y && !pm.E1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean w0() {
        byte b = this.y;
        if ((b == 1 && this.H) || ((b == 2 || b == 3) && oia.p == 1)) {
            return true;
        }
        return false;
    }

    public final boolean x0() {
        byte b = this.y;
        if ((b == 1 && !this.H) || ((b == 2 || b == 3) && oia.p == 0)) {
            return true;
        }
        return false;
    }

    public final void y0(vv7 vv7Var, int i) {
        int value = vv7Var.getValue();
        if (value == 0) {
            oia.w = 0;
        } else if (value == 1) {
            oia.w = 60;
        } else if (value == 2) {
            oia.w = 300;
        } else if (value == 3) {
            oia.w = 3600;
        } else if (value == 4) {
            oia.w = 18000;
        }
        this.b.g(i);
        zhf.h(this.currentAccount).u(false);
    }

    public final void z0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = rf6.M0(2131751356, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131751355, null);
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.j(rf6.M0(2131751354, null), new kv7(this, (byte) 8));
                bfVar.show();
                bwe.X((TextView) bfVar.d(-1), ave.k7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = rf6.M0(2131753754, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M02;
                    vv7 vv7Var = new vv7(getParentActivity(), null);
                    vv7Var.setMinValue(0);
                    vv7Var.setMaxValue(4);
                    int i2 = oia.w;
                    if (i2 == 0) {
                        vv7Var.setValue(0);
                    } else if (i2 == 60) {
                        vv7Var.setValue(1);
                    } else if (i2 == 300) {
                        vv7Var.setValue(2);
                    } else if (i2 == 3600) {
                        vv7Var.setValue(3);
                    } else if (i2 == 18000) {
                        vv7Var.setValue(4);
                    }
                    vv7Var.setFormatter(new xi7((byte) 28));
                    alertDialog$Builder2.n(vv7Var);
                    alertDialog$Builder2.g(rf6.M0(2131751277, null), new ug(this, vv7Var, i, (byte) 12));
                    showDialog(bfVar2);
                }
            } else if (i == this.fingerprintRow) {
                oia.B = !oia.B;
                zhf.h(this.currentAccount).u(false);
                ((vre) view).setChecked(oia.B);
            } else if (i == this.R) {
                oia.y = !oia.y;
                zhf.h(this.currentAccount).u(false);
                ((vre) view).setChecked(oia.y);
                ws7.e().k(ws7.p0, Boolean.FALSE);
                if (!oia.y) {
                    sk.r0(this, null, rf6.M0(2131745373, null), null);
                }
            } else if (i == this.N) {
                org.telegram.ui.Wallet.c F = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean z = !F.Y();
                if (F.m != z) {
                    F.m = z;
                    try {
                        org.telegram.ui.Wallet.c.E().getSharedPreferences("gram_wallet", 0).edit().putBoolean("passcode", F.m).apply();
                    } catch (Exception e) {
                        org.telegram.ui.Wallet.c.p("failed to save prefs", e);
                    }
                }
                zhf.h(this.currentAccount).u(false);
                ((vre) view).setChecked(F.Y());
            } else if (i == this.O) {
                org.telegram.ui.Wallet.c F2 = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean X = F2.X();
                boolean z2 = !X;
                va vaVar = new va(view, X, (byte) 3);
                l85 l85Var = F2.c;
                if (l85Var == null) {
                    vaVar.a(Boolean.FALSE);
                    return;
                }
                l85.i.execute(new q71(l85Var, l85Var.l(), z2, new ol3(vaVar, (byte) 14), (byte) 1));
            }
        }
    }
}
