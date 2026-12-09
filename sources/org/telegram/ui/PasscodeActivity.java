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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements zu7 {
    public boolean E;
    public boolean F;
    public String G;
    public boolean H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public t7 R;
    public boolean S;
    public final g68 T;
    public h68 U;
    public qb6 V;
    public di4 W;
    public la9 a;
    private int autoLockRow;
    public a40 b;
    public hf9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public kvb e;
    public c28 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public yk6 n;
    public TextView r;
    public ImageView s;
    public t73 w;
    public it4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new g68(this, (byte) 5);
        this.y = i;
    }

    public static int Z(PasscodeActivity passcodeActivity) {
        return passcodeActivity.autoLockRow;
    }

    public static int a0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.changePasscodeRow;
    }

    public static int b0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.disablePasscodeRow;
    }

    public static int c0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.fingerprintRow;
    }

    public static int j0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static int k0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static int l0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static org.telegram.ui.ActionBar.e n0() {
        if (!bna.r.isEmpty()) {
            return new PasscodeActivity(2);
        }
        return new w8(6);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.I6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    @Override
    public final android.view.View createView(android.content.Context r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                z0();
                a40 a40Var = this.b;
                if (a40Var != null) {
                    a40Var.f();
                }
            }
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.a7));
        if (this.y != 0) {
            arrayList.add(new nxb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.s8));
        }
        arrayList.add(new nxb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G8));
        arrayList.add(new nxb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.E8));
        arrayList.add(new nxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.F8));
        arrayList.add(new nxb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.D6));
        arrayList.add(new nxb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.k6));
        arrayList.add(new nxb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l6));
        arrayList.add(new nxb(this.c, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.M6));
        arrayList.add(new nxb(this.c, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.N6));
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

    public final void m0(Runnable runnable) {
        if (!q0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            yk6 yk6Var = this.n;
            nm2[] nm2VarArr = yk6Var.f;
            if (i < nm2VarArr.length) {
                nm2 nm2Var = nm2VarArr[i];
                nm2Var.postDelayed(new i68(nm2Var, (byte) 0), i * 75);
                i++;
            } else {
                yk6Var.postDelayed(new y38(this, runnable, (byte) 3), (nm2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean o0() {
        if (q0() && this.y != 0 && !bm.R1()) {
            Point point = bm.q;
            if (point.x < point.y && !bm.D1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        nm2[] nm2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        w0(o0(), false);
        la9 la9Var = this.a;
        if (la9Var != null) {
            if (!bm.P1()) {
                Point point = bm.q;
                if (point.x < point.y) {
                    i = 0;
                    la9Var.setVisibility(i);
                }
            }
            i = 8;
            la9Var.setVisibility(i);
        }
        yk6 yk6Var = this.n;
        if (yk6Var != null && (nm2VarArr = yk6Var.f) != null) {
            for (nm2 nm2Var : nm2VarArr) {
                nm2Var.setShowSoftInputOnFocusCompat(!o0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        if (this.y == 0) {
            dv7.e().b(this, dv7.p0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            dv7.e().n(this, dv7.p0);
        }
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        bm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        a40 a40Var = this.b;
        if (a40Var != null) {
            a40Var.f();
        }
        if (this.y != 0 && !o0()) {
            bm.g3(new g68(this, (byte) 6), 200L);
        }
        bm.Y2(getParentActivity(), this.classGuid);
        if (o0()) {
            bm.w1(this.fragmentView);
            bm.Z2(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                lxb.l(editTextBoldCursor, 30, nwb.l6, null);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.y != 0) {
            x0();
        }
    }

    public final boolean p0() {
        byte b = this.y;
        if ((b == 1 && this.E) || ((b == 2 || b == 3) && bna.q == 1)) {
            return true;
        }
        return false;
    }

    public final boolean q0() {
        byte b = this.y;
        if ((b == 1 && !this.E) || ((b == 2 || b == 3) && bna.q == 0)) {
            return true;
        }
        return false;
    }

    public final void r0(by7 by7Var, int i) {
        int value = by7Var.getValue();
        if (value == 0) {
            bna.x = 0;
        } else if (value == 1) {
            bna.x = 60;
        } else if (value == 2) {
            bna.x = 300;
        } else if (value == 3) {
            bna.x = 3600;
        } else if (value == 4) {
            bna.x = 18000;
        }
        this.b.g(i);
        njc.h(this.currentAccount).u(false);
    }

    public final void s0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = kh6.M0(2131751391, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131751390, null);
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.j(kh6.M0(2131751389, null), new dp6(this, (byte) 29));
                deVar.show();
                lxb.X((TextView) deVar.d(-1), nwb.q7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = kh6.M0(2131753785, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    by7 by7Var = new by7(getParentActivity(), null);
                    by7Var.setMinValue(0);
                    by7Var.setMaxValue(4);
                    int i2 = bna.x;
                    if (i2 == 0) {
                        by7Var.setValue(0);
                    } else if (i2 == 60) {
                        by7Var.setValue(1);
                    } else if (i2 == 300) {
                        by7Var.setValue(2);
                    } else if (i2 == 3600) {
                        by7Var.setValue(3);
                    } else if (i2 == 18000) {
                        by7Var.setValue(4);
                    }
                    by7Var.setFormatter(new yt7((byte) 23));
                    alertDialog$Builder2.n(by7Var);
                    alertDialog$Builder2.g(kh6.M0(2131751312, null), new wf(this, by7Var, i, (byte) 12));
                    showDialog(deVar2);
                }
            } else if (i == this.fingerprintRow) {
                bna.C = !bna.C;
                njc.h(this.currentAccount).u(false);
                ((ktb) view).setChecked(bna.C);
            } else if (i == this.O) {
                bna.z = !bna.z;
                njc.h(this.currentAccount).u(false);
                ((ktb) view).setChecked(bna.z);
                dv7.e().k(dv7.p0, Boolean.FALSE);
                if (!bna.z) {
                    dk.r0(this, null, kh6.M0(2131745508, null), null);
                }
            } else if (i == this.K) {
                org.telegram.ui.Wallet.c D = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean z = !D.V();
                if (D.m != z) {
                    D.m = z;
                    try {
                        org.telegram.ui.Wallet.c.C().getSharedPreferences("gram_wallet", 0).edit().putBoolean("passcode", D.m).apply();
                    } catch (Exception e) {
                        org.telegram.ui.Wallet.c.n("failed to save prefs", e);
                    }
                }
                njc.h(this.currentAccount).u(false);
                ((ktb) view).setChecked(D.V());
            } else if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                va vaVar = new va((byte) 3, view, U);
                x85 x85Var = D2.c;
                if (x85Var == null) {
                    vaVar.a(Boolean.FALSE);
                    return;
                }
                x85.i.execute(new s71(x85Var, x85Var.l(), z2, new gm3(vaVar, (byte) 13), (byte) 1));
            }
        }
    }

    public final void t0() {
        View view;
        float f;
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (q0()) {
            for (nm2 nm2Var : this.n.f) {
                nm2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        if (q0()) {
            view = this.n;
        } else {
            view = this.f;
        }
        if (q0()) {
            f = 10.0f;
        } else {
            f = 4.0f;
        }
        bm.D3(f, view, new g68(this, (byte) 3));
    }

    public final void u0() {
        String obj;
        nm2[] nm2VarArr;
        nm2[] nm2VarArr2;
        if (p0() && this.h.getText().length() == 0) {
            t0();
            return;
        }
        if (q0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        byte b = this.y;
        if (b == 1) {
            if (!this.G.equals(obj)) {
                bm.U3(this.r, true);
                for (nm2 nm2Var : this.n.f) {
                    nm2Var.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                t0();
                this.n.removeCallbacks(this.T);
                this.n.post(new g68(this, (byte) 0));
                return;
            }
            boolean isEmpty = bna.r.isEmpty();
            try {
                bna.v = new byte[16];
                Utilities.b.nextBytes(bna.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(bna.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(bna.v, 0, bArr, bytes.length + 16, 16);
                bna.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                mf4.g(e, true);
            }
            bna.z = true;
            bna.q = this.E ? 1 : 0;
            bna.x();
            this.h.clearFocus();
            bm.w1(this.h);
            for (nm2 nm2Var2 : this.n.f) {
                nm2Var2.clearFocus();
                bm.w1(nm2Var2);
            }
            this.w.setEditText(null);
            m0(new h68(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = bna.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), kh6.a0("TooManyTries", null, 2131743623, kh6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (nm2 nm2Var3 : this.n.f) {
                    nm2Var3.setText("");
                }
                this.h.setText("");
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
            } else if (!bna.g(obj)) {
                bna.r();
                this.h.setText("");
                for (nm2 nm2Var4 : this.n.f) {
                    nm2Var4.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
            } else {
                bna.u = 0;
                bna.x();
                this.h.clearFocus();
                bm.w1(this.h);
                for (nm2 nm2Var5 : this.n.f) {
                    nm2Var5.clearFocus();
                    bm.w1(nm2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    m0(new g68(this, (byte) 1));
                } else {
                    m0(new g68(this, (byte) 2));
                }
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

    public final void v0() {
        String obj;
        if ((this.E && this.h.getText().length() == 0) || (!this.E && this.n.getCode().length() != 4)) {
            t0();
            return;
        }
        t7 t7Var = this.R;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        this.d.setText(kh6.M0(2131751773, null));
        this.e.setText(bm.V2(kh6.M0(2131747322, null)));
        if (q0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.G = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (nm2 nm2Var : this.n.f) {
            nm2Var.setText("");
        }
        x0();
        this.F = true;
    }

    public final void w0(boolean z, boolean z2) {
        t63 t63Var;
        if (z) {
            bm.w1(this.fragmentView);
            bm.Z2(getParentActivity(), this.classGuid);
        } else {
            bm.C2(getParentActivity(), this.classGuid);
        }
        int i = 0;
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            t73 t73Var = this.w;
            if (!z) {
                i = 8;
            }
            t73Var.setVisibility(i);
            t73 t73Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            t73Var2.setAlpha(f);
            t73 t73Var3 = this.w;
            if (!z) {
                f2 = bm.M(230.0f);
            }
            t73Var3.setTranslationY(f2);
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(150L);
        if (z) {
            t63Var = t63.f;
        } else {
            t63Var = pv3.e;
        }
        duration.setInterpolator(t63Var);
        duration.addUpdateListener(new oe6(this, (byte) 11));
        duration.addListener(new si4((byte) 18, this, z));
        duration.start();
    }

    public final void x0() {
        if (q0()) {
            this.n.f[0].requestFocus();
            if (!o0()) {
                bm.H3(this.n.f[0]);
            }
        } else if (p0()) {
            this.h.requestFocus();
            bm.H3(this.h);
        }
    }

    public final void y0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751664;
        byte b = this.y;
        if (b == 2) {
            charSequence = kh6.M0(2131751069, null);
        } else if (b == 3) {
            charSequence = kh6.M0(2131742777, null);
        } else if (!this.F) {
            if (!this.E) {
                i = 2131751665;
            } else {
                i = 2131751664;
            }
            charSequence = kh6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(kh6.M0(2131751069, null), z, false);
        } else if (b == 3) {
            this.e.setText(kh6.M0(2131742777, null));
        } else if (!this.F) {
            kvb kvbVar = this.e;
            if (!this.E) {
                i2 = 2131751665;
            }
            kvbVar.a(kh6.M0(i2, null), z, false);
        }
        if (q0()) {
            bm.W3(this.n, true, 1.0f, true, z);
            bm.W3(this.f, false, 1.0f, true, z);
        } else if (p0()) {
            bm.W3(this.n, false, 1.0f, true, z);
            bm.W3(this.f, true, 1.0f, true, z);
        }
        if (p0()) {
            h68 h68Var = new h68(this, z, (byte) 1);
            this.U = h68Var;
            bm.g3(h68Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        w0(o0(), z);
        x0();
    }

    public final void z0() {
        this.J = -1;
        this.K = -1;
        this.fingerprintRow = -1;
        this.L = -1;
        this.M = -1;
        this.H = true;
        this.Q = 3;
        this.changePasscodeRow = 2;
        try {
            if (new ok0(new nk0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = bm.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            mf4.g(th, true);
        }
        int i2 = this.Q;
        this.autoLockRow = i2;
        this.Q = i2 + 2;
        this.I = i2 + 1;
        if (getMessagesController().n4.x0.f) {
            int i3 = this.Q;
            this.J = i3;
            this.Q = i3 + 2;
            this.K = i3 + 1;
            if (x85.i(org.telegram.messenger.a.b)) {
                int i4 = this.Q;
                this.Q = i4 + 1;
                this.L = i4;
            }
            int i5 = this.Q;
            this.Q = i5 + 1;
            this.M = i5;
        }
        int i6 = this.Q;
        this.N = i6;
        this.O = i6 + 1;
        this.P = i6 + 2;
        this.Q = i6 + 4;
        this.disablePasscodeRow = i6 + 3;
    }
}
