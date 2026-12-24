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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements tw7 {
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
    public final t88 T;
    public u88 U;
    public cd6 V;
    public pi4 W;
    public fd9 a;
    private int autoLockRow;
    public o82 b;
    public bi9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public lzb e;
    public n48 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public lm6 n;
    public TextView r;
    public ImageView s;
    public a83 w;
    public wt4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new t88(this, (byte) 5);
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
        if (!hqa.q.isEmpty()) {
            return new PasscodeActivity(2);
        }
        return new x8(6);
    }

    public final void A0() {
        this.J = -1;
        this.K = -1;
        this.fingerprintRow = -1;
        this.L = -1;
        this.M = -1;
        this.H = true;
        this.Q = 3;
        this.changePasscodeRow = 2;
        try {
            if (new ok0(new nk0(org.telegram.messenger.a.b)).a(15) == 0) {
                Typeface typeface = bm.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
        int i2 = this.Q;
        this.autoLockRow = i2;
        this.Q = i2 + 2;
        this.I = i2 + 1;
        if (getMessagesController().n4.B0.f) {
            int i3 = this.Q;
            this.J = i3;
            this.Q = i3 + 2;
            this.K = i3 + 1;
            if (y95.i(org.telegram.messenger.a.b)) {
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

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override
    public final android.view.View createView(android.content.Context r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                A0();
                o82 o82Var = this.b;
                if (o82Var != null) {
                    o82Var.f();
                }
            }
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.U6));
        if (this.y != 0) {
            arrayList.add(new t1c(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.m8));
        }
        arrayList.add(new t1c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A8));
        arrayList.add(new t1c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.y8));
        arrayList.add(new t1c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.z8));
        arrayList.add(new t1c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.x6));
        arrayList.add(new t1c(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.e6));
        arrayList.add(new t1c(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f6));
        arrayList.add(new t1c(this.c, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.G6));
        arrayList.add(new t1c(this.c, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.H6));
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
        if (!r0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            lm6 lm6Var = this.n;
            ym2[] ym2VarArr = lm6Var.f;
            if (i < ym2VarArr.length) {
                ym2 ym2Var = ym2VarArr[i];
                ym2Var.postDelayed(new v88(ym2Var, (byte) 0), i * 75);
                i++;
            } else {
                lm6Var.postDelayed(new b08(this, runnable, (byte) 9), (ym2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        ym2[] ym2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        x0(p0(), false);
        fd9 fd9Var = this.a;
        if (fd9Var != null) {
            if (!bm.Q1()) {
                Point point = bm.q;
                if (point.x < point.y) {
                    i = 0;
                    fd9Var.setVisibility(i);
                }
            }
            i = 8;
            fd9Var.setVisibility(i);
        }
        lm6 lm6Var = this.n;
        if (lm6Var != null && (ym2VarArr = lm6Var.f) != null) {
            for (ym2 ym2Var : ym2VarArr) {
                ym2Var.setShowSoftInputOnFocusCompat(!p0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        A0();
        if (this.y == 0) {
            xw7.e().b(this, xw7.p0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            xw7.e().n(this, xw7.p0);
        }
        bm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        bm.D2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        o82 o82Var = this.b;
        if (o82Var != null) {
            o82Var.f();
        }
        if (this.y != 0 && !p0()) {
            bm.h3(new t88(this, (byte) 6), 200L);
        }
        bm.Z2(getParentActivity(), this.classGuid);
        if (p0()) {
            bm.x1(this.fragmentView);
            bm.a3(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                r1c.l(editTextBoldCursor, 30, p0c.f6, null);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.y != 0) {
            y0();
        }
    }

    public final boolean p0() {
        if (r0() && this.y != 0 && !bm.S1()) {
            Point point = bm.q;
            if (point.x < point.y && !bm.E1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean q0() {
        byte b = this.y;
        if ((b == 1 && this.E) || ((b == 2 || b == 3) && hqa.p == 1)) {
            return true;
        }
        return false;
    }

    public final boolean r0() {
        byte b = this.y;
        if ((b == 1 && !this.E) || ((b == 2 || b == 3) && hqa.p == 0)) {
            return true;
        }
        return false;
    }

    public final void s0(uz7 uz7Var, int i) {
        int value = uz7Var.getValue();
        if (value == 0) {
            hqa.w = 0;
        } else if (value == 1) {
            hqa.w = 60;
        } else if (value == 2) {
            hqa.w = 300;
        } else if (value == 3) {
            hqa.w = 3600;
        } else if (value == 4) {
            hqa.w = 18000;
        }
        this.b.g(i);
        znc.h(this.currentAccount).u(false);
    }

    public final void t0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = wi6.M0(2131751389, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131751388, null);
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.j(wi6.M0(2131751387, null), new e78(this, (byte) 1));
                deVar.show();
                r1c.X((TextView) deVar.d(-1), p0c.k7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = wi6.M0(2131753786, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    uz7 uz7Var = new uz7(getParentActivity(), null);
                    uz7Var.setMinValue(0);
                    uz7Var.setMaxValue(4);
                    int i2 = hqa.w;
                    if (i2 == 0) {
                        uz7Var.setValue(0);
                    } else if (i2 == 60) {
                        uz7Var.setValue(1);
                    } else if (i2 == 300) {
                        uz7Var.setValue(2);
                    } else if (i2 == 3600) {
                        uz7Var.setValue(3);
                    } else if (i2 == 18000) {
                        uz7Var.setValue(4);
                    }
                    uz7Var.setFormatter(new ut7((byte) 24));
                    alertDialog$Builder2.n(uz7Var);
                    alertDialog$Builder2.g(wi6.M0(2131751310, null), new wf(this, uz7Var, i, (byte) 12));
                    showDialog(deVar2);
                }
            } else if (i == this.fingerprintRow) {
                hqa.B = !hqa.B;
                znc.h(this.currentAccount).u(false);
                ((kxb) view).setChecked(hqa.B);
            } else if (i == this.O) {
                hqa.y = !hqa.y;
                znc.h(this.currentAccount).u(false);
                ((kxb) view).setChecked(hqa.y);
                xw7.e().k(xw7.p0, Boolean.FALSE);
                if (!hqa.y) {
                    dk.r0(this, null, wi6.M0(2131745434, null), null);
                }
            } else if (i == this.K) {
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
                znc.h(this.currentAccount).u(false);
                ((kxb) view).setChecked(F.Y());
            } else if (i == this.L) {
                org.telegram.ui.Wallet.c F2 = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean X = F2.X();
                boolean z2 = !X;
                va vaVar = new va((byte) 3, view, X);
                y95 y95Var = F2.c;
                if (y95Var == null) {
                    vaVar.a(Boolean.FALSE);
                    return;
                }
                y95.i.execute(new s71(y95Var, y95Var.l(), z2, new zh3(vaVar, (byte) 15), (byte) 1));
            }
        }
    }

    public final void u0() {
        View view;
        float f;
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (r0()) {
            for (ym2 ym2Var : this.n.f) {
                ym2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        if (r0()) {
            view = this.n;
        } else {
            view = this.f;
        }
        if (r0()) {
            f = 10.0f;
        } else {
            f = 4.0f;
        }
        bm.E3(f, view, new t88(this, (byte) 3));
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
        ym2[] ym2VarArr;
        ym2[] ym2VarArr2;
        if (q0() && this.h.getText().length() == 0) {
            u0();
            return;
        }
        if (r0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        byte b = this.y;
        if (b == 1) {
            if (!this.G.equals(obj)) {
                bm.V3(this.r, true);
                for (ym2 ym2Var : this.n.f) {
                    ym2Var.setText("");
                }
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                u0();
                this.n.removeCallbacks(this.T);
                this.n.post(new t88(this, (byte) 0));
                return;
            }
            boolean isEmpty = hqa.q.isEmpty();
            try {
                hqa.u = new byte[16];
                Utilities.b.nextBytes(hqa.u);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(hqa.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(hqa.u, 0, bArr, bytes.length + 16, 16);
                hqa.q = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                zf4.g(e, true);
            }
            hqa.y = true;
            hqa.p = this.E ? 1 : 0;
            hqa.z();
            this.h.clearFocus();
            bm.x1(this.h);
            for (ym2 ym2Var2 : this.n.f) {
                ym2Var2.clearFocus();
                bm.x1(ym2Var2);
            }
            this.w.setEditText(null);
            m0(new u88(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = hqa.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), wi6.a0("TooManyTries", null, 2131743512, wi6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (ym2 ym2Var3 : this.n.f) {
                    ym2Var3.setText("");
                }
                this.h.setText("");
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                u0();
            } else if (!hqa.g(obj)) {
                hqa.r();
                this.h.setText("");
                for (ym2 ym2Var4 : this.n.f) {
                    ym2Var4.setText("");
                }
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                u0();
            } else {
                hqa.t = 0;
                hqa.z();
                this.h.clearFocus();
                bm.x1(this.h);
                for (ym2 ym2Var5 : this.n.f) {
                    ym2Var5.clearFocus();
                    bm.x1(ym2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    m0(new t88(this, (byte) 1));
                } else {
                    m0(new t88(this, (byte) 2));
                }
            }
        }
    }

    public final void w0() {
        String obj;
        if ((this.E && this.h.getText().length() == 0) || (!this.E && this.n.getCode().length() != 4)) {
            u0();
            return;
        }
        t7 t7Var = this.R;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        this.d.setText(wi6.M0(2131751771, null));
        this.e.setText(bm.W2(wi6.M0(2131747249, null)));
        if (r0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.G = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (ym2 ym2Var : this.n.f) {
            ym2Var.setText("");
        }
        y0();
        this.F = true;
    }

    public final void x0(boolean z, boolean z2) {
        a73 a73Var;
        if (z) {
            bm.x1(this.fragmentView);
            bm.a3(getParentActivity(), this.classGuid);
        } else {
            bm.D2(getParentActivity(), this.classGuid);
        }
        int i = 0;
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            a83 a83Var = this.w;
            if (!z) {
                i = 8;
            }
            a83Var.setVisibility(i);
            a83 a83Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            a83Var2.setAlpha(f);
            a83 a83Var3 = this.w;
            if (!z) {
                f2 = bm.M(230.0f);
            }
            a83Var3.setTranslationY(f2);
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(150L);
        if (z) {
            a73Var = a73.f;
        } else {
            a73Var = fw3.e;
        }
        duration.setInterpolator(a73Var);
        duration.addUpdateListener(new hg6(this, (byte) 10));
        duration.addListener(new xk4((byte) 17, this, z));
        duration.start();
    }

    public final void y0() {
        if (r0()) {
            this.n.f[0].requestFocus();
            if (!p0()) {
                bm.I3(this.n.f[0]);
            }
        } else if (q0()) {
            this.h.requestFocus();
            bm.I3(this.h);
        }
    }

    public final void z0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751662;
        byte b = this.y;
        if (b == 2) {
            charSequence = wi6.M0(2131751067, null);
        } else if (b == 3) {
            charSequence = wi6.M0(2131742665, null);
        } else if (!this.F) {
            if (!this.E) {
                i = 2131751663;
            } else {
                i = 2131751662;
            }
            charSequence = wi6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(wi6.M0(2131751067, null), z, false);
        } else if (b == 3) {
            this.e.setText(wi6.M0(2131742665, null));
        } else if (!this.F) {
            lzb lzbVar = this.e;
            if (!this.E) {
                i2 = 2131751663;
            }
            lzbVar.a(wi6.M0(i2, null), z, false);
        }
        if (r0()) {
            bm.X3(this.n, true, 1.0f, true, z);
            bm.X3(this.f, false, 1.0f, true, z);
        } else if (q0()) {
            bm.X3(this.n, false, 1.0f, true, z);
            bm.X3(this.f, true, 1.0f, true, z);
        }
        if (q0()) {
            u88 u88Var = new u88(this, z, (byte) 1);
            this.U = u88Var;
            bm.h3(u88Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        x0(p0(), z);
        y0();
    }
}
