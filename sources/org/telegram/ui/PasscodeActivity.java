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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements hq7 {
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
    public r7 R;
    public boolean S;
    public final q18 T;
    public r18 U;
    public d86 V;
    public vf4 W;
    public s59 a;
    private int autoLockRow;
    public s20 b;
    public ra9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public uqb e;
    public nx7 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public lh6 n;
    public TextView r;
    public ImageView s;
    public v53 w;
    public br4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new q18(this, (byte) 5);
        this.y = i;
    }

    public static int Y(PasscodeActivity passcodeActivity) {
        return passcodeActivity.autoLockRow;
    }

    public static int Z(PasscodeActivity passcodeActivity) {
        return passcodeActivity.changePasscodeRow;
    }

    public static int a0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.disablePasscodeRow;
    }

    public static int b0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.fingerprintRow;
    }

    public static int i0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static int j0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static int k0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static org.telegram.ui.ActionBar.e m0() {
        if (!qia.r.isEmpty()) {
            return new PasscodeActivity(2);
        }
        return new u8(6);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.I6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    @Override
    public final android.view.View createView(android.content.Context r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.n0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                y0();
                s20 s20Var = this.b;
                if (s20Var != null) {
                    s20Var.f();
                }
            }
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.a7));
        if (this.y != 0) {
            arrayList.add(new xsb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.s8));
        }
        arrayList.add(new xsb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G8));
        arrayList.add(new xsb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.E8));
        arrayList.add(new xsb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.F8));
        arrayList.add(new xsb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.D6));
        arrayList.add(new xsb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.k6));
        arrayList.add(new xsb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l6));
        arrayList.add(new xsb(this.c, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.M6));
        arrayList.add(new xsb(this.c, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.N6));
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

    public final void l0(Runnable runnable) {
        if (!p0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            lh6 lh6Var = this.n;
            yk2[] yk2VarArr = lh6Var.f;
            if (i < yk2VarArr.length) {
                yk2 yk2Var = yk2VarArr[i];
                yk2Var.postDelayed(new s18(yk2Var, (byte) 0), i * 75);
                i++;
            } else {
                lh6Var.postDelayed(new co7(this, runnable, (byte) 21), (yk2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean n0() {
        if (p0() && this.y != 0 && !hl.P1()) {
            Point point = hl.q;
            if (point.x < point.y && !hl.B1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean o0() {
        byte b = this.y;
        if ((b == 1 && this.E) || ((b == 2 || b == 3) && qia.q == 1)) {
            return true;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        yk2[] yk2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        v0(n0(), false);
        s59 s59Var = this.a;
        if (s59Var != null) {
            if (!hl.N1()) {
                Point point = hl.q;
                if (point.x < point.y) {
                    i = 0;
                    s59Var.setVisibility(i);
                }
            }
            i = 8;
            s59Var.setVisibility(i);
        }
        lh6 lh6Var = this.n;
        if (lh6Var != null && (yk2VarArr = lh6Var.f) != null) {
            for (yk2 yk2Var : yk2VarArr) {
                yk2Var.setShowSoftInputOnFocusCompat(!n0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        y0();
        if (this.y == 0) {
            lq7.e().b(this, lq7.n0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            lq7.e().n(this, lq7.n0);
        }
        hl.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        hl.A2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.b;
        if (s20Var != null) {
            s20Var.f();
        }
        if (this.y != 0 && !n0()) {
            hl.e3(new q18(this, (byte) 6), 200L);
        }
        hl.W2(getParentActivity(), this.classGuid);
        if (n0()) {
            hl.u1(this.fragmentView);
            hl.X2(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                vsb.l(editTextBoldCursor, 30, xrb.l6, null);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.y != 0) {
            w0();
        }
    }

    public final boolean p0() {
        byte b = this.y;
        if ((b == 1 && !this.E) || ((b == 2 || b == 3) && qia.q == 0)) {
            return true;
        }
        return false;
    }

    public final void q0(kt7 kt7Var, int i) {
        int value = kt7Var.getValue();
        if (value == 0) {
            qia.x = 0;
        } else if (value == 1) {
            qia.x = 60;
        } else if (value == 2) {
            qia.x = 300;
        } else if (value == 3) {
            qia.x = 3600;
        } else if (value == 4) {
            qia.x = 18000;
        }
        this.b.g(i);
        wec.h(this.currentAccount).u(false);
    }

    public final void r0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = xd6.M0(2131751390, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131751389, null);
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.j(xd6.M0(2131751388, null), new fp6(this, (byte) 28));
                idVar.show();
                vsb.X((TextView) idVar.c(-1), xrb.q7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = xd6.M0(2131753785, null);
                    id idVar2 = alertDialog$Builder2.a;
                    idVar2.S = M02;
                    kt7 kt7Var = new kt7(getParentActivity(), null);
                    kt7Var.setMinValue(0);
                    kt7Var.setMaxValue(4);
                    int i2 = qia.x;
                    if (i2 == 0) {
                        kt7Var.setValue(0);
                    } else if (i2 == 60) {
                        kt7Var.setValue(1);
                    } else if (i2 == 300) {
                        kt7Var.setValue(2);
                    } else if (i2 == 3600) {
                        kt7Var.setValue(3);
                    } else if (i2 == 18000) {
                        kt7Var.setValue(4);
                    }
                    kt7Var.setFormatter(new xr7((byte) 19));
                    alertDialog$Builder2.n(kt7Var);
                    alertDialog$Builder2.g(xd6.M0(2131751311, null), new bf(this, kt7Var, i, (byte) 12));
                    showDialog(idVar2);
                }
            } else if (i == this.fingerprintRow) {
                qia.C = !qia.C;
                wec.h(this.currentAccount).u(false);
                ((tob) view).setChecked(qia.C);
            } else if (i == this.O) {
                qia.z = !qia.z;
                wec.h(this.currentAccount).u(false);
                ((tob) view).setChecked(qia.z);
                lq7.e().k(lq7.n0, Boolean.FALSE);
                if (!qia.z) {
                    jj.r0(this, null, xd6.M0(2131745564, null), null);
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
                wec.h(this.currentAccount).u(false);
                ((tob) view).setChecked(D.V());
            } else if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                sa saVar = new sa((byte) 3, view, U);
                l55 l55Var = D2.c;
                if (l55Var == null) {
                    saVar.a(Boolean.FALSE);
                    return;
                }
                l55.i.execute(new k61(l55Var, l55Var.l(), z2, new lk3(saVar, (byte) 13), (byte) 1));
            }
        }
    }

    public final void s0() {
        View view;
        float f;
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (p0()) {
            for (yk2 yk2Var : this.n.f) {
                yk2Var.A(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        if (p0()) {
            view = this.n;
        } else {
            view = this.f;
        }
        if (p0()) {
            f = 10.0f;
        } else {
            f = 4.0f;
        }
        hl.B3(f, view, new q18(this, (byte) 3));
    }

    public final void t0() {
        String obj;
        yk2[] yk2VarArr;
        yk2[] yk2VarArr2;
        if (o0() && this.h.getText().length() == 0) {
            s0();
            return;
        }
        if (p0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        byte b = this.y;
        if (b == 1) {
            if (!this.G.equals(obj)) {
                hl.S3(this.r, true);
                for (yk2 yk2Var : this.n.f) {
                    yk2Var.setText("");
                }
                if (p0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                s0();
                this.n.removeCallbacks(this.T);
                this.n.post(new q18(this, (byte) 0));
                return;
            }
            boolean isEmpty = qia.r.isEmpty();
            try {
                qia.v = new byte[16];
                Utilities.b.nextBytes(qia.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(qia.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(qia.v, 0, bArr, bytes.length + 16, 16);
                qia.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                ed4.g(e, true);
            }
            qia.z = true;
            qia.q = this.E ? 1 : 0;
            qia.x();
            this.h.clearFocus();
            hl.u1(this.h);
            for (yk2 yk2Var2 : this.n.f) {
                yk2Var2.clearFocus();
                hl.u1(yk2Var2);
            }
            this.w.setEditText(null);
            l0(new r18(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = qia.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), xd6.a0("TooManyTries", null, 2131743682, xd6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (yk2 yk2Var3 : this.n.f) {
                    yk2Var3.setText("");
                }
                this.h.setText("");
                if (p0()) {
                    this.n.f[0].requestFocus();
                }
                s0();
            } else if (!qia.g(obj)) {
                qia.r();
                this.h.setText("");
                for (yk2 yk2Var4 : this.n.f) {
                    yk2Var4.setText("");
                }
                if (p0()) {
                    this.n.f[0].requestFocus();
                }
                s0();
            } else {
                qia.u = 0;
                qia.x();
                this.h.clearFocus();
                hl.u1(this.h);
                for (yk2 yk2Var5 : this.n.f) {
                    yk2Var5.clearFocus();
                    hl.u1(yk2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    l0(new q18(this, (byte) 1));
                } else {
                    l0(new q18(this, (byte) 2));
                }
            }
        }
    }

    public final void u0() {
        String obj;
        if ((this.E && this.h.getText().length() == 0) || (!this.E && this.n.getCode().length() != 4)) {
            s0();
            return;
        }
        r7 r7Var = this.R;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        this.d.setText(xd6.M0(2131751772, null));
        this.e.setText(hl.T2(xd6.M0(2131747375, null)));
        if (p0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.G = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (yk2 yk2Var : this.n.f) {
            yk2Var.setText("");
        }
        w0();
        this.F = true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        if (this.y == 0) {
            return true;
        }
        return false;
    }

    public final void v0(boolean z, boolean z2) {
        v43 v43Var;
        if (z) {
            hl.u1(this.fragmentView);
            hl.X2(getParentActivity(), this.classGuid);
        } else {
            hl.A2(getParentActivity(), this.classGuid);
        }
        int i = 0;
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            v53 v53Var = this.w;
            if (!z) {
                i = 8;
            }
            v53Var.setVisibility(i);
            v53 v53Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            v53Var2.setAlpha(f);
            v53 v53Var3 = this.w;
            if (!z) {
                f2 = hl.M(230.0f);
            }
            v53Var3.setTranslationY(f2);
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(150L);
        if (z) {
            v43Var = v43.f;
        } else {
            v43Var = rt3.e;
        }
        duration.setInterpolator(v43Var);
        duration.addUpdateListener(new p18(this, (byte) 0));
        duration.addListener(new jg4((byte) 18, this, z));
        duration.start();
    }

    public final void w0() {
        if (p0()) {
            this.n.f[0].requestFocus();
            if (!n0()) {
                hl.F3(this.n.f[0]);
            }
        } else if (o0()) {
            this.h.requestFocus();
            hl.F3(this.h);
        }
    }

    public final void x0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751663;
        byte b = this.y;
        if (b == 2) {
            charSequence = xd6.M0(2131751068, null);
        } else if (b == 3) {
            charSequence = xd6.M0(2131742836, null);
        } else if (!this.F) {
            if (!this.E) {
                i = 2131751664;
            } else {
                i = 2131751663;
            }
            charSequence = xd6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(xd6.M0(2131751068, null), z, false);
        } else if (b == 3) {
            this.e.setText(xd6.M0(2131742836, null));
        } else if (!this.F) {
            uqb uqbVar = this.e;
            if (!this.E) {
                i2 = 2131751664;
            }
            uqbVar.a(xd6.M0(i2, null), z, false);
        }
        if (p0()) {
            hl.U3(this.n, true, 1.0f, true, z);
            hl.U3(this.f, false, 1.0f, true, z);
        } else if (o0()) {
            hl.U3(this.n, false, 1.0f, true, z);
            hl.U3(this.f, true, 1.0f, true, z);
        }
        if (o0()) {
            r18 r18Var = new r18(this, z, (byte) 1);
            this.U = r18Var;
            hl.e3(r18Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        v0(n0(), z);
        w0();
    }

    public final void y0() {
        this.J = -1;
        this.K = -1;
        this.fingerprintRow = -1;
        this.L = -1;
        this.M = -1;
        this.H = true;
        this.Q = 3;
        this.changePasscodeRow = 2;
        try {
            if (new fj0(new ej0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = hl.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            ed4.g(th, true);
        }
        int i2 = this.Q;
        this.autoLockRow = i2;
        this.Q = i2 + 2;
        this.I = i2 + 1;
        if (getMessagesController().l4.v0.f) {
            int i3 = this.Q;
            this.J = i3;
            this.Q = i3 + 2;
            this.K = i3 + 1;
            if (l55.i(org.telegram.messenger.a.b)) {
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
