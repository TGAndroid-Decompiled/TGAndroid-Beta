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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements a38 {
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
    public final af8 W;
    public bf8 X;
    public xi6 Y;
    public en4 Z;
    public tj9 a;
    private int autoLockRow;
    public ma2 b;
    public oo9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public lqd e;
    public wa8 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public gs6 n;
    public TextView r;
    public ImageView s;
    public da3 w;
    public qy4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.H = false;
        this.I = false;
        this.W = new af8(this, (byte) 5);
        this.y = i;
    }

    public static int h0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.autoLockRow;
    }

    public static int i0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.changePasscodeRow;
    }

    public static int j0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.disablePasscodeRow;
    }

    public static int k0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.fingerprintRow;
    }

    public static int r0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static int s0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static int t0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static org.telegram.ui.ActionBar.e v0() {
        if (!pxa.q.isEmpty()) {
            return new PasscodeActivity(2);
        }
        return new x8(6);
    }

    public final void A0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = qo6.M0(2131751356, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131751355, null);
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.j(qo6.M0(2131751354, null), new ha8(this, (byte) 4));
                dfVar.show();
                qsd.X((TextView) dfVar.d(-1), ord.k7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = qo6.M0(2131753754, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = M02;
                    c68 c68Var = new c68(getParentActivity(), null);
                    c68Var.setMinValue(0);
                    c68Var.setMaxValue(4);
                    int i2 = pxa.w;
                    if (i2 == 0) {
                        c68Var.setValue(0);
                    } else if (i2 == 60) {
                        c68Var.setValue(1);
                    } else if (i2 == 300) {
                        c68Var.setValue(2);
                    } else if (i2 == 3600) {
                        c68Var.setValue(3);
                    } else if (i2 == 18000) {
                        c68Var.setValue(4);
                    }
                    c68Var.setFormatter(new bt7((byte) 29));
                    alertDialog$Builder2.n(c68Var);
                    alertDialog$Builder2.g(qo6.M0(2131751277, null), new wg(this, c68Var, i, (byte) 12));
                    showDialog(dfVar2);
                }
            } else if (i == this.fingerprintRow) {
                pxa.B = !pxa.B;
                mfe.h(this.currentAccount).u(false);
                ((lod) view).setChecked(pxa.B);
            } else if (i == this.R) {
                pxa.y = !pxa.y;
                mfe.h(this.currentAccount).u(false);
                ((lod) view).setChecked(pxa.y);
                e38.e().k(e38.p0, Boolean.FALSE);
                if (!pxa.y) {
                    dl.r0(this, null, qo6.M0(2131745406, null), null);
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
                mfe.h(this.currentAccount).u(false);
                ((lod) view).setChecked(F.Y());
            } else if (i == this.O) {
                org.telegram.ui.Wallet.c F2 = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean X = F2.X();
                boolean z2 = !X;
                va vaVar = new va((byte) 3, view, X);
                hf5 hf5Var = F2.c;
                if (hf5Var == null) {
                    vaVar.a(Boolean.FALSE);
                    return;
                }
                hf5.i.execute(new g91(hf5Var, hf5Var.l(), z2, new eq3(vaVar, (byte) 14), (byte) 1));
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
            for (wo2 wo2Var : this.n.f) {
                wo2Var.B(1.0f);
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
        an.F3(f, view, new af8(this, (byte) 3));
    }

    public final void C0() {
        String obj;
        wo2[] wo2VarArr;
        wo2[] wo2VarArr2;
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
                an.W3(this.r, true);
                for (wo2 wo2Var : this.n.f) {
                    wo2Var.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                B0();
                this.n.removeCallbacks(this.W);
                this.n.post(new af8(this, (byte) 0));
                return;
            }
            boolean isEmpty = pxa.q.isEmpty();
            try {
                pxa.u = new byte[16];
                Utilities.b.nextBytes(pxa.u);
                byte[] bytes = this.J.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(pxa.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(pxa.u, 0, bArr, bytes.length + 16, 16);
                pxa.q = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                mk4.g(e, true);
            }
            pxa.y = true;
            pxa.p = this.H ? 1 : 0;
            pxa.z();
            this.h.clearFocus();
            an.x1(this.h);
            for (wo2 wo2Var2 : this.n.f) {
                wo2Var2.clearFocus();
                an.x1(wo2Var2);
            }
            this.w.setEditText(null);
            u0(new bf8(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = pxa.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), qo6.a0("TooManyTries", null, 2131743484, qo6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (wo2 wo2Var3 : this.n.f) {
                    wo2Var3.setText("");
                }
                this.h.setText("");
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
            } else if (!pxa.g(obj)) {
                pxa.r();
                this.h.setText("");
                for (wo2 wo2Var4 : this.n.f) {
                    wo2Var4.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
            } else {
                pxa.t = 0;
                pxa.z();
                this.h.clearFocus();
                an.x1(this.h);
                for (wo2 wo2Var5 : this.n.f) {
                    wo2Var5.clearFocus();
                    an.x1(wo2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    u0(new af8(this, (byte) 1));
                } else {
                    u0(new af8(this, (byte) 2));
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
        this.d.setText(qo6.M0(2131751738, null));
        this.e.setText(an.X2(qo6.M0(2131747221, null)));
        if (y0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.J = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (wo2 wo2Var : this.n.f) {
            wo2Var.setText("");
        }
        F0();
        this.I = true;
    }

    public final void E0(boolean z, boolean z2) {
        d93 d93Var;
        if (z) {
            an.x1(this.fragmentView);
            an.b3(getParentActivity(), this.classGuid);
        } else {
            an.D2(getParentActivity(), this.classGuid);
        }
        int i = 0;
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            da3 da3Var = this.w;
            if (!z) {
                i = 8;
            }
            da3Var.setVisibility(i);
            da3 da3Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            da3Var2.setAlpha(f);
            da3 da3Var3 = this.w;
            if (!z) {
                f2 = an.M(230.0f);
            }
            da3Var3.setTranslationY(f2);
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(150L);
        if (z) {
            d93Var = d93.f;
        } else {
            d93Var = tz3.e;
        }
        duration.setInterpolator(d93Var);
        duration.addUpdateListener(new lg6(this, (byte) 13));
        duration.addListener(new pp4((byte) 17, this, z));
        duration.start();
    }

    public final void F0() {
        if (y0()) {
            this.n.f[0].requestFocus();
            if (!w0()) {
                an.J3(this.n.f[0]);
            }
        } else if (x0()) {
            this.h.requestFocus();
            an.J3(this.h);
        }
    }

    public final void G0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751629;
        byte b = this.y;
        if (b == 2) {
            charSequence = qo6.M0(2131751034, null);
        } else if (b == 3) {
            charSequence = qo6.M0(2131742637, null);
        } else if (!this.I) {
            if (!this.H) {
                i = 2131751630;
            } else {
                i = 2131751629;
            }
            charSequence = qo6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(qo6.M0(2131751034, null), z, false);
        } else if (b == 3) {
            this.e.setText(qo6.M0(2131742637, null));
        } else if (!this.I) {
            lqd lqdVar = this.e;
            if (!this.H) {
                i2 = 2131751630;
            }
            lqdVar.a(qo6.M0(i2, null), z, false);
        }
        if (y0()) {
            an.Y3(this.n, true, 1.0f, true, z);
            an.Y3(this.f, false, 1.0f, true, z);
        } else if (x0()) {
            an.Y3(this.n, false, 1.0f, true, z);
            an.Y3(this.f, true, 1.0f, true, z);
        }
        if (x0()) {
            bf8 bf8Var = new bf8(this, z, (byte) 1);
            this.X = bf8Var;
            an.i3(bf8Var, 3000L);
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
            if (new xl0(new wl0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = an.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.T;
                    this.T = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            mk4.g(th, true);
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
            if (hf5.i(org.telegram.messenger.a.b)) {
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
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final android.view.View createView(android.content.Context r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                H0();
                ma2 ma2Var = this.b;
                if (ma2Var != null) {
                    ma2Var.f();
                }
            }
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.U6));
        if (this.y != 0) {
            arrayList.add(new ssd(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m8));
        }
        arrayList.add(new ssd(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A8));
        arrayList.add(new ssd(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.y8));
        arrayList.add(new ssd(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.z8));
        arrayList.add(new ssd(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.x6));
        arrayList.add(new ssd(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.e6));
        arrayList.add(new ssd(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f6));
        arrayList.add(new ssd(this.c, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.G6));
        arrayList.add(new ssd(this.c, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.H6));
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
        wo2[] wo2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        E0(w0(), false);
        tj9 tj9Var = this.a;
        if (tj9Var != null) {
            if (!an.Q1()) {
                Point point = an.q;
                if (point.x < point.y) {
                    i = 0;
                    tj9Var.setVisibility(i);
                }
            }
            i = 8;
            tj9Var.setVisibility(i);
        }
        gs6 gs6Var = this.n;
        if (gs6Var != null && (wo2VarArr = gs6Var.f) != null) {
            for (wo2 wo2Var : wo2VarArr) {
                wo2Var.setShowSoftInputOnFocusCompat(!w0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        H0();
        if (this.y == 0) {
            e38.e().b(this, e38.p0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            e38.e().n(this, e38.p0);
        }
        an.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        an.D2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ma2 ma2Var = this.b;
        if (ma2Var != null) {
            ma2Var.f();
        }
        if (this.y != 0 && !w0()) {
            an.i3(new af8(this, (byte) 6), 200L);
        }
        an.a3(getParentActivity(), this.classGuid);
        if (w0()) {
            an.x1(this.fragmentView);
            an.b3(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                qsd.l(editTextBoldCursor, 30, ord.f6, null);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.y != 0) {
            F0();
        }
    }

    public final void u0(Runnable runnable) {
        if (!y0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            gs6 gs6Var = this.n;
            wo2[] wo2VarArr = gs6Var.f;
            if (i < wo2VarArr.length) {
                wo2 wo2Var = wo2VarArr[i];
                wo2Var.postDelayed(new cf8(wo2Var, (byte) 0), i * 75);
                i++;
            } else {
                gs6Var.postDelayed(new y18(this, runnable, (byte) 19), (wo2VarArr.length * 75) + 350);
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
        if (y0() && this.y != 0 && !an.S1()) {
            Point point = an.q;
            if (point.x < point.y && !an.E1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean x0() {
        byte b = this.y;
        if ((b == 1 && this.H) || ((b == 2 || b == 3) && pxa.p == 1)) {
            return true;
        }
        return false;
    }

    public final boolean y0() {
        byte b = this.y;
        if ((b == 1 && !this.H) || ((b == 2 || b == 3) && pxa.p == 0)) {
            return true;
        }
        return false;
    }

    public final void z0(c68 c68Var, int i) {
        int value = c68Var.getValue();
        if (value == 0) {
            pxa.w = 0;
        } else if (value == 1) {
            pxa.w = 60;
        } else if (value == 2) {
            pxa.w = 300;
        } else if (value == 3) {
            pxa.w = 3600;
        } else if (value == 4) {
            pxa.w = 18000;
        }
        this.b.g(i);
        mfe.h(this.currentAccount).u(false);
    }
}
