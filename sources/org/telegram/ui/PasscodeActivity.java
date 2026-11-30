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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements ap7 {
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
    public final j08 T;
    public k08 U;
    public z66 V;
    public pf4 W;
    public m49 a;
    private int autoLockRow;
    public s20 b;
    public l99 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public mpb e;
    public hw7 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public gg6 n;
    public TextView r;
    public ImageView s;
    public t53 w;
    public wq4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new j08(this, (byte) 5);
        this.y = i;
    }

    public static int X(PasscodeActivity passcodeActivity) {
        return passcodeActivity.autoLockRow;
    }

    public static int Y(PasscodeActivity passcodeActivity) {
        return passcodeActivity.changePasscodeRow;
    }

    public static int Z(PasscodeActivity passcodeActivity) {
        return passcodeActivity.disablePasscodeRow;
    }

    public static int a0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.fingerprintRow;
    }

    public static int h0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static int i0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static int j0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static org.telegram.ui.ActionBar.e l0() {
        if (!kha.r.isEmpty()) {
            return new PasscodeActivity(2);
        }
        return new u8(6);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    @Override
    public final android.view.View createView(android.content.Context r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.n0) {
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
    public final l99 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.a7));
        if (this.y != 0) {
            arrayList.add(new prb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.s8));
        }
        arrayList.add(new prb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G8));
        arrayList.add(new prb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.E8));
        arrayList.add(new prb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.F8));
        arrayList.add(new prb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.D6));
        arrayList.add(new prb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.k6));
        arrayList.add(new prb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l6));
        arrayList.add(new prb(this.c, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.M6));
        arrayList.add(new prb(this.c, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.N6));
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

    public final void k0(Runnable runnable) {
        if (!o0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            gg6 gg6Var = this.n;
            xk2[] xk2VarArr = gg6Var.f;
            if (i < xk2VarArr.length) {
                xk2 xk2Var = xk2VarArr[i];
                xk2Var.postDelayed(new l08(xk2Var, (byte) 0), i * 75);
                i++;
            } else {
                gg6Var.postDelayed(new an7(this, runnable, (byte) 20), (xk2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean m0() {
        if (o0() && this.y != 0 && !gl.P1()) {
            Point point = gl.q;
            if (point.x < point.y && !gl.B1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean n0() {
        byte b = this.y;
        if ((b == 1 && this.E) || ((b == 2 || b == 3) && kha.q == 1)) {
            return true;
        }
        return false;
    }

    public final boolean o0() {
        byte b = this.y;
        if ((b == 1 && !this.E) || ((b == 2 || b == 3) && kha.q == 0)) {
            return true;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        xk2[] xk2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        u0(m0(), false);
        m49 m49Var = this.a;
        if (m49Var != null) {
            if (!gl.N1()) {
                Point point = gl.q;
                if (point.x < point.y) {
                    i = 0;
                    m49Var.setVisibility(i);
                }
            }
            i = 8;
            m49Var.setVisibility(i);
        }
        gg6 gg6Var = this.n;
        if (gg6Var != null && (xk2VarArr = gg6Var.f) != null) {
            for (xk2 xk2Var : xk2VarArr) {
                xk2Var.setShowSoftInputOnFocusCompat(!m0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        y0();
        if (this.y == 0) {
            ep7.e().b(this, ep7.n0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            ep7.e().n(this, ep7.n0);
        }
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        gl.A2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.b;
        if (s20Var != null) {
            s20Var.f();
        }
        if (this.y != 0 && !m0()) {
            gl.e3(new j08(this, (byte) 6), 200L);
        }
        gl.W2(getParentActivity(), this.classGuid);
        if (m0()) {
            gl.u1(this.fragmentView);
            gl.X2(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                nrb.l(editTextBoldCursor, 30, pqb.l6, null);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.y != 0) {
            w0();
        }
    }

    public final void p0(cs7 cs7Var, int i) {
        int value = cs7Var.getValue();
        if (value == 0) {
            kha.x = 0;
        } else if (value == 1) {
            kha.x = 60;
        } else if (value == 2) {
            kha.x = 300;
        } else if (value == 3) {
            kha.x = 3600;
        } else if (value == 4) {
            kha.x = 18000;
        }
        this.b.g(i);
        pdc.h(this.currentAccount).u(false);
    }

    public final void q0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = sc6.M0(2131751390, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131751389, null);
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.j(sc6.M0(2131751388, null), new gn6(this, (byte) 29));
                hdVar.show();
                nrb.X((TextView) hdVar.c(-1), pqb.q7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = sc6.M0(2131753785, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M02;
                    cs7 cs7Var = new cs7(getParentActivity(), null);
                    cs7Var.setMinValue(0);
                    cs7Var.setMaxValue(4);
                    int i2 = kha.x;
                    if (i2 == 0) {
                        cs7Var.setValue(0);
                    } else if (i2 == 60) {
                        cs7Var.setValue(1);
                    } else if (i2 == 300) {
                        cs7Var.setValue(2);
                    } else if (i2 == 3600) {
                        cs7Var.setValue(3);
                    } else if (i2 == 18000) {
                        cs7Var.setValue(4);
                    }
                    cs7Var.setFormatter(new gw7((byte) 9));
                    alertDialog$Builder2.n(cs7Var);
                    alertDialog$Builder2.g(sc6.M0(2131751311, null), new af(this, cs7Var, i, (byte) 12));
                    showDialog(hdVar2);
                }
            } else if (i == this.fingerprintRow) {
                kha.C = !kha.C;
                pdc.h(this.currentAccount).u(false);
                ((lnb) view).setChecked(kha.C);
            } else if (i == this.O) {
                kha.z = !kha.z;
                pdc.h(this.currentAccount).u(false);
                ((lnb) view).setChecked(kha.z);
                ep7.e().k(ep7.n0, Boolean.FALSE);
                if (!kha.z) {
                    ij.r0(this, null, sc6.M0(2131745564, null), null);
                }
            } else if (i == this.K) {
                org.telegram.ui.Wallet.c C = org.telegram.ui.Wallet.c.C(this.currentAccount);
                boolean z = !C.S();
                if (C.m != z) {
                    C.m = z;
                    try {
                        org.telegram.ui.Wallet.c.B().getSharedPreferences("gram_wallet", 0).edit().putBoolean("passcode", C.m).apply();
                    } catch (Exception e) {
                        org.telegram.ui.Wallet.c.n("failed to save prefs", e);
                    }
                }
                pdc.h(this.currentAccount).u(false);
                ((lnb) view).setChecked(C.S());
            } else if (i == this.L) {
                org.telegram.ui.Wallet.c C2 = org.telegram.ui.Wallet.c.C(this.currentAccount);
                boolean R = C2.R();
                boolean z2 = !R;
                ra raVar = new ra((byte) 3, view, R);
                h45 h45Var = C2.c;
                if (h45Var == null) {
                    raVar.a(Boolean.FALSE);
                    return;
                }
                h45.i.execute(new k61(h45Var, h45Var.l(), z2, new ik3(raVar, (byte) 13), (byte) 1));
            }
        }
    }

    public final void r0() {
        View view;
        float f;
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (o0()) {
            for (xk2 xk2Var : this.n.f) {
                xk2Var.A(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        if (o0()) {
            view = this.n;
        } else {
            view = this.f;
        }
        if (o0()) {
            f = 10.0f;
        } else {
            f = 4.0f;
        }
        gl.B3(f, view, new j08(this, (byte) 3));
    }

    public final void s0() {
        String obj;
        xk2[] xk2VarArr;
        xk2[] xk2VarArr2;
        if (n0() && this.h.getText().length() == 0) {
            r0();
            return;
        }
        if (o0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        byte b = this.y;
        if (b == 1) {
            if (!this.G.equals(obj)) {
                gl.S3(this.r, true);
                for (xk2 xk2Var : this.n.f) {
                    xk2Var.setText("");
                }
                if (o0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                r0();
                this.n.removeCallbacks(this.T);
                this.n.post(new j08(this, (byte) 0));
                return;
            }
            boolean isEmpty = kha.r.isEmpty();
            try {
                kha.v = new byte[16];
                Utilities.b.nextBytes(kha.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(kha.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(kha.v, 0, bArr, bytes.length + 16, 16);
                kha.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                yc4.g(e, true);
            }
            kha.z = true;
            kha.q = this.E ? 1 : 0;
            kha.x();
            this.h.clearFocus();
            gl.u1(this.h);
            for (xk2 xk2Var2 : this.n.f) {
                xk2Var2.clearFocus();
                gl.u1(xk2Var2);
            }
            this.w.setEditText(null);
            k0(new k08(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = kha.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), sc6.a0("TooManyTries", null, 2131743682, sc6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (xk2 xk2Var3 : this.n.f) {
                    xk2Var3.setText("");
                }
                this.h.setText("");
                if (o0()) {
                    this.n.f[0].requestFocus();
                }
                r0();
            } else if (!kha.g(obj)) {
                kha.r();
                this.h.setText("");
                for (xk2 xk2Var4 : this.n.f) {
                    xk2Var4.setText("");
                }
                if (o0()) {
                    this.n.f[0].requestFocus();
                }
                r0();
            } else {
                kha.u = 0;
                kha.x();
                this.h.clearFocus();
                gl.u1(this.h);
                for (xk2 xk2Var5 : this.n.f) {
                    xk2Var5.clearFocus();
                    gl.u1(xk2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    k0(new j08(this, (byte) 1));
                } else {
                    k0(new j08(this, (byte) 2));
                }
            }
        }
    }

    public final void t0() {
        String obj;
        if ((this.E && this.h.getText().length() == 0) || (!this.E && this.n.getCode().length() != 4)) {
            r0();
            return;
        }
        r7 r7Var = this.R;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        this.d.setText(sc6.M0(2131751772, null));
        this.e.setText(gl.T2(sc6.M0(2131747375, null)));
        if (o0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.G = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (xk2 xk2Var : this.n.f) {
            xk2Var.setText("");
        }
        w0();
        this.F = true;
    }

    public final void u0(boolean z, boolean z2) {
        t43 t43Var;
        if (z) {
            gl.u1(this.fragmentView);
            gl.X2(getParentActivity(), this.classGuid);
        } else {
            gl.A2(getParentActivity(), this.classGuid);
        }
        int i = 0;
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            t53 t53Var = this.w;
            if (!z) {
                i = 8;
            }
            t53Var.setVisibility(i);
            t53 t53Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            t53Var2.setAlpha(f);
            t53 t53Var3 = this.w;
            if (!z) {
                f2 = gl.M(230.0f);
            }
            t53Var3.setTranslationY(f2);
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
            t43Var = nt3.e;
        }
        duration.setInterpolator(t43Var);
        duration.addUpdateListener(new i08(this, (byte) 0));
        duration.addListener(new dg4((byte) 18, this, z));
        duration.start();
    }

    @Override
    public final boolean useSimpleActionBar() {
        if (this.y == 0) {
            return true;
        }
        return false;
    }

    public final void w0() {
        if (o0()) {
            this.n.f[0].requestFocus();
            if (!m0()) {
                gl.F3(this.n.f[0]);
            }
        } else if (n0()) {
            this.h.requestFocus();
            gl.F3(this.h);
        }
    }

    public final void x0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751663;
        byte b = this.y;
        if (b == 2) {
            charSequence = sc6.M0(2131751068, null);
        } else if (b == 3) {
            charSequence = sc6.M0(2131742836, null);
        } else if (!this.F) {
            if (!this.E) {
                i = 2131751664;
            } else {
                i = 2131751663;
            }
            charSequence = sc6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(sc6.M0(2131751068, null), z, false);
        } else if (b == 3) {
            this.e.setText(sc6.M0(2131742836, null));
        } else if (!this.F) {
            mpb mpbVar = this.e;
            if (!this.E) {
                i2 = 2131751664;
            }
            mpbVar.a(sc6.M0(i2, null), z, false);
        }
        if (o0()) {
            gl.U3(this.n, true, 1.0f, true, z);
            gl.U3(this.f, false, 1.0f, true, z);
        } else if (n0()) {
            gl.U3(this.n, false, 1.0f, true, z);
            gl.U3(this.f, true, 1.0f, true, z);
        }
        if (n0()) {
            k08 k08Var = new k08(this, z, (byte) 1);
            this.U = k08Var;
            gl.e3(k08Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        u0(m0(), z);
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
                Typeface typeface = gl.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            yc4.g(th, true);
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
            if (h45.i(org.telegram.messenger.a.b)) {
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
