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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements r28 {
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
    public final fe8 W;
    public ge8 X;
    public bj6 Y;
    public jn4 Z;
    public yi9 a;
    private int autoLockRow;
    public ra2 b;
    public un9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public a6c e;
    public da8 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public ks6 n;
    public TextView r;
    public ImageView s;
    public ka3 w;
    public uy4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.H = false;
        this.I = false;
        this.W = new fe8(this, (byte) 5);
        this.y = i;
    }

    public static int g0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.autoLockRow;
    }

    public static int h0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.changePasscodeRow;
    }

    public static int i0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.disablePasscodeRow;
    }

    public static int j0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.fingerprintRow;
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

    public static org.telegram.ui.ActionBar.e v0() {
        if (!xwa.q.isEmpty()) {
            return new PasscodeActivity(2);
        }
        return new x8(6);
    }

    public final void A0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = uo6.M0(2131751356, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131751355, null);
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.j(uo6.M0(2131751354, null), new dc8(this, (byte) 2));
                efVar.show();
                f8c.X((TextView) efVar.d(-1), d7c.k7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = uo6.M0(2131753754, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = M02;
                    t58 t58Var = new t58(getParentActivity(), null);
                    t58Var.setMinValue(0);
                    t58Var.setMaxValue(4);
                    int i2 = xwa.w;
                    if (i2 == 0) {
                        t58Var.setValue(0);
                    } else if (i2 == 60) {
                        t58Var.setValue(1);
                    } else if (i2 == 300) {
                        t58Var.setValue(2);
                    } else if (i2 == 3600) {
                        t58Var.setValue(3);
                    } else if (i2 == 18000) {
                        t58Var.setValue(4);
                    }
                    t58Var.setFormatter(new rs7((byte) 29));
                    alertDialog$Builder2.n(t58Var);
                    alertDialog$Builder2.g(uo6.M0(2131751277, null), new xg(this, t58Var, i, (byte) 12));
                    showDialog(efVar2);
                }
            } else if (i == this.fingerprintRow) {
                xwa.B = !xwa.B;
                yuc.h(this.currentAccount).u(false);
                ((a4c) view).setChecked(xwa.B);
            } else if (i == this.R) {
                xwa.y = !xwa.y;
                yuc.h(this.currentAccount).u(false);
                ((a4c) view).setChecked(xwa.y);
                v28.e().k(v28.p0, Boolean.FALSE);
                if (!xwa.y) {
                    el.r0(this, null, uo6.M0(2131745406, null), null);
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
                yuc.h(this.currentAccount).u(false);
                ((a4c) view).setChecked(F.Y());
            } else if (i == this.O) {
                org.telegram.ui.Wallet.c F2 = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean X = F2.X();
                boolean z2 = !X;
                va vaVar = new va((byte) 3, view, X);
                lf5 lf5Var = F2.c;
                if (lf5Var == null) {
                    vaVar.a(Boolean.FALSE);
                    return;
                }
                lf5.i.execute(new k91(lf5Var, lf5Var.l(), z2, new jq3(vaVar, (byte) 14), (byte) 1));
            }
        }
    }

    public final void B0() {
        View view;
        float f;
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (y0()) {
            for (cp2 cp2Var : this.n.f) {
                cp2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        if (y0()) {
            view = this.n;
        } else {
            view = this.f;
        }
        if (y0()) {
            f = 10.0f;
        } else {
            f = 4.0f;
        }
        cn.E3(f, view, new fe8(this, (byte) 3));
    }

    public final void C0() {
        String obj;
        cp2[] cp2VarArr;
        cp2[] cp2VarArr2;
        if (x0() && this.h.getText().length() == 0) {
            B0();
            return;
        }
        if (y0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        byte b = this.y;
        if (b == 1) {
            if (!this.J.equals(obj)) {
                cn.V3(this.r, true);
                for (cp2 cp2Var : this.n.f) {
                    cp2Var.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                B0();
                this.n.removeCallbacks(this.W);
                this.n.post(new fe8(this, (byte) 0));
                return;
            }
            boolean isEmpty = xwa.q.isEmpty();
            try {
                xwa.u = new byte[16];
                Utilities.b.nextBytes(xwa.u);
                byte[] bytes = this.J.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(xwa.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(xwa.u, 0, bArr, bytes.length + 16, 16);
                xwa.q = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                rk4.g(e, true);
            }
            xwa.y = true;
            xwa.p = this.H ? 1 : 0;
            xwa.z();
            this.h.clearFocus();
            cn.x1(this.h);
            for (cp2 cp2Var2 : this.n.f) {
                cp2Var2.clearFocus();
                cn.x1(cp2Var2);
            }
            this.w.setEditText(null);
            t0(new ge8(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = xwa.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), uo6.a0("TooManyTries", null, 2131743484, uo6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (cp2 cp2Var3 : this.n.f) {
                    cp2Var3.setText("");
                }
                this.h.setText("");
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
            } else if (!xwa.g(obj)) {
                xwa.r();
                this.h.setText("");
                for (cp2 cp2Var4 : this.n.f) {
                    cp2Var4.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
            } else {
                xwa.t = 0;
                xwa.z();
                this.h.clearFocus();
                cn.x1(this.h);
                for (cp2 cp2Var5 : this.n.f) {
                    cp2Var5.clearFocus();
                    cn.x1(cp2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    t0(new fe8(this, (byte) 1));
                } else {
                    t0(new fe8(this, (byte) 2));
                }
            }
        }
    }

    public final void D0() {
        String obj;
        if ((this.H && this.h.getText().length() == 0) || (!this.H && this.n.getCode().length() != 4)) {
            B0();
            return;
        }
        t7 t7Var = this.U;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        this.d.setText(uo6.M0(2131751738, null));
        this.e.setText(cn.W2(uo6.M0(2131747221, null)));
        if (y0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.J = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (cp2 cp2Var : this.n.f) {
            cp2Var.setText("");
        }
        F0();
        this.I = true;
    }

    public final void E0(boolean z, boolean z2) {
        k93 k93Var;
        if (z) {
            cn.x1(this.fragmentView);
            cn.a3(getParentActivity(), this.classGuid);
        } else {
            cn.D2(getParentActivity(), this.classGuid);
        }
        int i = 0;
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            ka3 ka3Var = this.w;
            if (!z) {
                i = 8;
            }
            ka3Var.setVisibility(i);
            ka3 ka3Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            ka3Var2.setAlpha(f);
            ka3 ka3Var3 = this.w;
            if (!z) {
                f2 = cn.M(230.0f);
            }
            ka3Var3.setTranslationY(f2);
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(150L);
        if (z) {
            k93Var = k93.f;
        } else {
            k93Var = xz3.e;
        }
        duration.setInterpolator(k93Var);
        duration.addUpdateListener(new qg6(this, (byte) 13));
        duration.addListener(new wp4((byte) 17, this, z));
        duration.start();
    }

    public final void F0() {
        if (y0()) {
            this.n.f[0].requestFocus();
            if (!w0()) {
                cn.I3(this.n.f[0]);
            }
        } else if (x0()) {
            this.h.requestFocus();
            cn.I3(this.h);
        }
    }

    public final void G0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751629;
        byte b = this.y;
        if (b == 2) {
            charSequence = uo6.M0(2131751034, null);
        } else if (b == 3) {
            charSequence = uo6.M0(2131742637, null);
        } else if (!this.I) {
            if (!this.H) {
                i = 2131751630;
            } else {
                i = 2131751629;
            }
            charSequence = uo6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(uo6.M0(2131751034, null), z, false);
        } else if (b == 3) {
            this.e.setText(uo6.M0(2131742637, null));
        } else if (!this.I) {
            a6c a6cVar = this.e;
            if (!this.H) {
                i2 = 2131751630;
            }
            a6cVar.a(uo6.M0(i2, null), z, false);
        }
        if (y0()) {
            cn.X3(this.n, true, 1.0f, true, z);
            cn.X3(this.f, false, 1.0f, true, z);
        } else if (x0()) {
            cn.X3(this.n, false, 1.0f, true, z);
            cn.X3(this.f, true, 1.0f, true, z);
        }
        if (x0()) {
            ge8 ge8Var = new ge8(this, z, (byte) 1);
            this.X = ge8Var;
            cn.h3(ge8Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        E0(w0(), z);
        F0();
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
            if (new am0(new zl0(org.telegram.messenger.a.b)).a(15) == 0) {
                Typeface typeface = cn.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.T;
                    this.T = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            rk4.g(th, true);
        }
        int i2 = this.T;
        this.autoLockRow = i2;
        this.T = i2 + 2;
        this.L = i2 + 1;
        if (getMessagesController().r4.B0.f) {
            int i3 = this.T;
            this.M = i3;
            this.T = i3 + 2;
            this.N = i3 + 1;
            if (lf5.i(org.telegram.messenger.a.b)) {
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
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final android.view.View createView(android.content.Context r33) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                H0();
                ra2 ra2Var = this.b;
                if (ra2Var != null) {
                    ra2Var.f();
                }
            }
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.U6));
        if (this.y != 0) {
            arrayList.add(new h8c(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m8));
        }
        arrayList.add(new h8c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A8));
        arrayList.add(new h8c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.y8));
        arrayList.add(new h8c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.z8));
        arrayList.add(new h8c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.x6));
        arrayList.add(new h8c(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.e6));
        arrayList.add(new h8c(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f6));
        arrayList.add(new h8c(this.c, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.G6));
        arrayList.add(new h8c(this.c, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.H6));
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
        cp2[] cp2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        E0(w0(), false);
        yi9 yi9Var = this.a;
        if (yi9Var != null) {
            if (!cn.Q1()) {
                Point point = cn.q;
                if (point.x < point.y) {
                    i = 0;
                    yi9Var.setVisibility(i);
                }
            }
            i = 8;
            yi9Var.setVisibility(i);
        }
        ks6 ks6Var = this.n;
        if (ks6Var != null && (cp2VarArr = ks6Var.f) != null) {
            for (cp2 cp2Var : cp2VarArr) {
                cp2Var.setShowSoftInputOnFocusCompat(!w0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        H0();
        if (this.y == 0) {
            v28.e().b(this, v28.p0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            v28.e().n(this, v28.p0);
        }
        cn.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        cn.D2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ra2 ra2Var = this.b;
        if (ra2Var != null) {
            ra2Var.f();
        }
        if (this.y != 0 && !w0()) {
            cn.h3(new fe8(this, (byte) 6), 200L);
        }
        cn.Z2(getParentActivity(), this.classGuid);
        if (w0()) {
            cn.x1(this.fragmentView);
            cn.a3(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                f8c.l(editTextBoldCursor, 30, d7c.f6, null);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.y != 0) {
            F0();
        }
    }

    public final void t0(Runnable runnable) {
        if (!y0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            ks6 ks6Var = this.n;
            cp2[] cp2VarArr = ks6Var.f;
            if (i < cp2VarArr.length) {
                cp2 cp2Var = cp2VarArr[i];
                cp2Var.postDelayed(new he8(cp2Var, (byte) 0), i * 75);
                i++;
            } else {
                ks6Var.postDelayed(new t18(this, runnable, (byte) 16), (cp2VarArr.length * 75) + 350);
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

    public final boolean w0() {
        if (y0() && this.y != 0 && !cn.S1()) {
            Point point = cn.q;
            if (point.x < point.y && !cn.E1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean x0() {
        byte b = this.y;
        if ((b == 1 && this.H) || ((b == 2 || b == 3) && xwa.p == 1)) {
            return true;
        }
        return false;
    }

    public final boolean y0() {
        byte b = this.y;
        if ((b == 1 && !this.H) || ((b == 2 || b == 3) && xwa.p == 0)) {
            return true;
        }
        return false;
    }

    public final void z0(t58 t58Var, int i) {
        int value = t58Var.getValue();
        if (value == 0) {
            xwa.w = 0;
        } else if (value == 1) {
            xwa.w = 60;
        } else if (value == 2) {
            xwa.w = 300;
        } else if (value == 3) {
            xwa.w = 3600;
        } else if (value == 4) {
            xwa.w = 18000;
        }
        this.b.g(i);
        yuc.h(this.currentAccount).u(false);
    }
}
