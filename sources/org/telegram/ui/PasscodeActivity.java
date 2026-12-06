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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements ut7 {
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
    public final y48 T;
    public z48 U;
    public ka6 V;
    public zh4 W;
    public g99 a;
    private int autoLockRow;
    public v30 b;
    public ce9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public oub e;
    public x08 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public tj6 n;
    public TextView r;
    public ImageView s;
    public n73 w;
    public ct4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new y48(this, (byte) 5);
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
        if (!fma.r.isEmpty()) {
            return new PasscodeActivity(2);
        }
        return new w8(6);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override
    public final android.view.View createView(android.content.Context r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                z0();
                v30 v30Var = this.b;
                if (v30Var != null) {
                    v30Var.f();
                }
            }
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.a7));
        if (this.y != 0) {
            arrayList.add(new swb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.s8));
        }
        arrayList.add(new swb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G8));
        arrayList.add(new swb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.E8));
        arrayList.add(new swb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.F8));
        arrayList.add(new swb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.D6));
        arrayList.add(new swb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.k6));
        arrayList.add(new swb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l6));
        arrayList.add(new swb(this.c, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.M6));
        arrayList.add(new swb(this.c, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.N6));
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
            tj6 tj6Var = this.n;
            jm2[] jm2VarArr = tj6Var.f;
            if (i < jm2VarArr.length) {
                jm2 jm2Var = jm2VarArr[i];
                jm2Var.postDelayed(new a58(jm2Var, (byte) 0), i * 75);
                i++;
            } else {
                tj6Var.postDelayed(new b58(this, runnable, (byte) 0), (jm2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean o0() {
        if (q0() && this.y != 0 && !ul.Q1()) {
            Point point = ul.q;
            if (point.x < point.y && !ul.C1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        jm2[] jm2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        w0(o0(), false);
        g99 g99Var = this.a;
        if (g99Var != null) {
            if (!ul.O1()) {
                Point point = ul.q;
                if (point.x < point.y) {
                    i = 0;
                    g99Var.setVisibility(i);
                }
            }
            i = 8;
            g99Var.setVisibility(i);
        }
        tj6 tj6Var = this.n;
        if (tj6Var != null && (jm2VarArr = tj6Var.f) != null) {
            for (jm2 jm2Var : jm2VarArr) {
                jm2Var.setShowSoftInputOnFocusCompat(!o0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        if (this.y == 0) {
            yt7.e().b(this, yt7.p0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            yt7.e().n(this, yt7.p0);
        }
        ul.A2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        ul.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        v30 v30Var = this.b;
        if (v30Var != null) {
            v30Var.f();
        }
        if (this.y != 0 && !o0()) {
            ul.f3(new y48(this, (byte) 6), 200L);
        }
        ul.X2(getParentActivity(), this.classGuid);
        if (o0()) {
            ul.v1(this.fragmentView);
            ul.Y2(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                qwb.l(editTextBoldCursor, 30, svb.l6, null);
            }
        } catch (Exception e) {
            if4.g(e, true);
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
        if ((b == 1 && this.E) || ((b == 2 || b == 3) && fma.q == 1)) {
            return true;
        }
        return false;
    }

    public final boolean q0() {
        byte b = this.y;
        if ((b == 1 && !this.E) || ((b == 2 || b == 3) && fma.q == 0)) {
            return true;
        }
        return false;
    }

    public final void r0(ww7 ww7Var, int i) {
        int value = ww7Var.getValue();
        if (value == 0) {
            fma.x = 0;
        } else if (value == 1) {
            fma.x = 60;
        } else if (value == 2) {
            fma.x = 300;
        } else if (value == 3) {
            fma.x = 3600;
        } else if (value == 4) {
            fma.x = 18000;
        }
        this.b.g(i);
        uic.h(this.currentAccount).u(false);
    }

    public final void s0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fg6.M0(2131751391, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131751390, null);
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.j(fg6.M0(2131751389, null), new sq6(this, (byte) 28));
                wdVar.show();
                qwb.X((TextView) wdVar.f(-1), svb.q7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = fg6.M0(2131753785, null);
                    wd wdVar2 = alertDialog$Builder2.a;
                    wdVar2.S = M02;
                    ww7 ww7Var = new ww7(getParentActivity(), null);
                    ww7Var.setMinValue(0);
                    ww7Var.setMaxValue(4);
                    int i2 = fma.x;
                    if (i2 == 0) {
                        ww7Var.setValue(0);
                    } else if (i2 == 60) {
                        ww7Var.setValue(1);
                    } else if (i2 == 300) {
                        ww7Var.setValue(2);
                    } else if (i2 == 3600) {
                        ww7Var.setValue(3);
                    } else if (i2 == 18000) {
                        ww7Var.setValue(4);
                    }
                    ww7Var.setFormatter(new ts7((byte) 23));
                    alertDialog$Builder2.n(ww7Var);
                    alertDialog$Builder2.g(fg6.M0(2131751312, null), new qf(this, ww7Var, i, (byte) 12));
                    showDialog(wdVar2);
                }
            } else if (i == this.fingerprintRow) {
                fma.C = !fma.C;
                uic.h(this.currentAccount).u(false);
                ((osb) view).setChecked(fma.C);
            } else if (i == this.O) {
                fma.z = !fma.z;
                uic.h(this.currentAccount).u(false);
                ((osb) view).setChecked(fma.z);
                yt7.e().k(yt7.p0, Boolean.FALSE);
                if (!fma.z) {
                    xj.r0(this, null, fg6.M0(2131745517, null), null);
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
                uic.h(this.currentAccount).u(false);
                ((osb) view).setChecked(D.V());
            } else if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                ua uaVar = new ua((byte) 3, view, U);
                s75 s75Var = D2.c;
                if (s75Var == null) {
                    uaVar.a(Boolean.FALSE);
                    return;
                }
                s75.i.execute(new n71(s75Var, s75Var.l(), z2, new cm3(uaVar, (byte) 13), (byte) 1));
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
            for (jm2 jm2Var : this.n.f) {
                jm2Var.B(1.0f);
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
        ul.C3(f, view, new y48(this, (byte) 3));
    }

    public final void u0() {
        String obj;
        jm2[] jm2VarArr;
        jm2[] jm2VarArr2;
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
                ul.T3(this.r, true);
                for (jm2 jm2Var : this.n.f) {
                    jm2Var.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                t0();
                this.n.removeCallbacks(this.T);
                this.n.post(new y48(this, (byte) 0));
                return;
            }
            boolean isEmpty = fma.r.isEmpty();
            try {
                fma.v = new byte[16];
                Utilities.b.nextBytes(fma.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(fma.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(fma.v, 0, bArr, bytes.length + 16, 16);
                fma.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                if4.g(e, true);
            }
            fma.z = true;
            fma.q = this.E ? 1 : 0;
            fma.x();
            this.h.clearFocus();
            ul.v1(this.h);
            for (jm2 jm2Var2 : this.n.f) {
                jm2Var2.clearFocus();
                ul.v1(jm2Var2);
            }
            this.w.setEditText(null);
            m0(new z48(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = fma.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), fg6.a0("TooManyTries", null, 2131743632, fg6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (jm2 jm2Var3 : this.n.f) {
                    jm2Var3.setText("");
                }
                this.h.setText("");
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
            } else if (!fma.g(obj)) {
                fma.r();
                this.h.setText("");
                for (jm2 jm2Var4 : this.n.f) {
                    jm2Var4.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
            } else {
                fma.u = 0;
                fma.x();
                this.h.clearFocus();
                ul.v1(this.h);
                for (jm2 jm2Var5 : this.n.f) {
                    jm2Var5.clearFocus();
                    ul.v1(jm2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    m0(new y48(this, (byte) 1));
                } else {
                    m0(new y48(this, (byte) 2));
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
        this.d.setText(fg6.M0(2131751773, null));
        this.e.setText(ul.U2(fg6.M0(2131747331, null)));
        if (q0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.G = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (jm2 jm2Var : this.n.f) {
            jm2Var.setText("");
        }
        x0();
        this.F = true;
    }

    public final void w0(boolean z, boolean z2) {
        n63 n63Var;
        if (z) {
            ul.v1(this.fragmentView);
            ul.Y2(getParentActivity(), this.classGuid);
        } else {
            ul.B2(getParentActivity(), this.classGuid);
        }
        int i = 0;
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            n73 n73Var = this.w;
            if (!z) {
                i = 8;
            }
            n73Var.setVisibility(i);
            n73 n73Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            n73Var2.setAlpha(f);
            n73 n73Var3 = this.w;
            if (!z) {
                f2 = ul.M(230.0f);
            }
            n73Var3.setTranslationY(f2);
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(150L);
        if (z) {
            n63Var = n63.f;
        } else {
            n63Var = lv3.e;
        }
        duration.setInterpolator(n63Var);
        duration.addUpdateListener(new ud6(this, (byte) 7));
        duration.addListener(new oi4((byte) 18, this, z));
        duration.start();
    }

    public final void x0() {
        if (q0()) {
            this.n.f[0].requestFocus();
            if (!o0()) {
                ul.G3(this.n.f[0]);
            }
        } else if (p0()) {
            this.h.requestFocus();
            ul.G3(this.h);
        }
    }

    public final void y0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751664;
        byte b = this.y;
        if (b == 2) {
            charSequence = fg6.M0(2131751069, null);
        } else if (b == 3) {
            charSequence = fg6.M0(2131742786, null);
        } else if (!this.F) {
            if (!this.E) {
                i = 2131751665;
            } else {
                i = 2131751664;
            }
            charSequence = fg6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(fg6.M0(2131751069, null), z, false);
        } else if (b == 3) {
            this.e.setText(fg6.M0(2131742786, null));
        } else if (!this.F) {
            oub oubVar = this.e;
            if (!this.E) {
                i2 = 2131751665;
            }
            oubVar.a(fg6.M0(i2, null), z, false);
        }
        if (q0()) {
            ul.V3(this.n, true, 1.0f, true, z);
            ul.V3(this.f, false, 1.0f, true, z);
        } else if (p0()) {
            ul.V3(this.n, false, 1.0f, true, z);
            ul.V3(this.f, true, 1.0f, true, z);
        }
        if (p0()) {
            z48 z48Var = new z48(this, z, (byte) 1);
            this.U = z48Var;
            ul.f3(z48Var, 3000L);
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
            if (new jk0(new ik0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = ul.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            if4.g(th, true);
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
            if (s75.i(org.telegram.messenger.a.b)) {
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
