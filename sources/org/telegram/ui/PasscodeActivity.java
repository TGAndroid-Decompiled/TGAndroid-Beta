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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements kr7 {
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
    public final u28 T;
    public v28 U;
    public z86 V;
    public nh4 W;
    public w69 a;
    private int autoLockRow;
    public c30 b;
    public ub9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public bsb e;
    public sy7 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public ii6 n;
    public TextView r;
    public ImageView s;
    public q63 w;
    public xr4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new u28(this, (byte) 5);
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
        if (!wja.r.isEmpty()) {
            return new PasscodeActivity(2);
        }
        return new u8(6);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    @Override
    public final android.view.View createView(android.content.Context r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.n0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                z0();
                c30 c30Var = this.b;
                if (c30Var != null) {
                    c30Var.f();
                }
            }
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.a7));
        if (this.y != 0) {
            arrayList.add(new eub(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.s8));
        }
        arrayList.add(new eub(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.G8));
        arrayList.add(new eub(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.E8));
        arrayList.add(new eub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.F8));
        arrayList.add(new eub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.D6));
        arrayList.add(new eub(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.k6));
        arrayList.add(new eub(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l6));
        arrayList.add(new eub(this.c, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.M6));
        arrayList.add(new eub(this.c, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.N6));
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
            ii6 ii6Var = this.n;
            rl2[] rl2VarArr = ii6Var.f;
            if (i < rl2VarArr.length) {
                rl2 rl2Var = rl2VarArr[i];
                rl2Var.postDelayed(new w28(rl2Var, (byte) 0), i * 75);
                i++;
            } else {
                ii6Var.postDelayed(new cp7(this, runnable, (byte) 21), (rl2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean o0() {
        if (q0() && this.y != 0 && !gl.P1()) {
            Point point = gl.q;
            if (point.x < point.y && !gl.B1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        rl2[] rl2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        w0(o0(), false);
        w69 w69Var = this.a;
        if (w69Var != null) {
            if (!gl.N1()) {
                Point point = gl.q;
                if (point.x < point.y) {
                    i = 0;
                    w69Var.setVisibility(i);
                }
            }
            i = 8;
            w69Var.setVisibility(i);
        }
        ii6 ii6Var = this.n;
        if (ii6Var != null && (rl2VarArr = ii6Var.f) != null) {
            for (rl2 rl2Var : rl2VarArr) {
                rl2Var.setShowSoftInputOnFocusCompat(!o0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        if (this.y == 0) {
            or7.e().b(this, or7.n0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            or7.e().n(this, or7.n0);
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
        c30 c30Var = this.b;
        if (c30Var != null) {
            c30Var.f();
        }
        if (this.y != 0 && !o0()) {
            gl.e3(new u28(this, (byte) 6), 200L);
        }
        gl.W2(getParentActivity(), this.classGuid);
        if (o0()) {
            gl.u1(this.fragmentView);
            gl.X2(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                cub.l(editTextBoldCursor, 30, etb.l6, null);
            }
        } catch (Exception e) {
            zd4.g(e, true);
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
        if ((b == 1 && this.E) || ((b == 2 || b == 3) && wja.q == 1)) {
            return true;
        }
        return false;
    }

    public final boolean q0() {
        byte b = this.y;
        if ((b == 1 && !this.E) || ((b == 2 || b == 3) && wja.q == 0)) {
            return true;
        }
        return false;
    }

    public final void r0(pu7 pu7Var, int i) {
        int value = pu7Var.getValue();
        if (value == 0) {
            wja.x = 0;
        } else if (value == 1) {
            wja.x = 60;
        } else if (value == 2) {
            wja.x = 300;
        } else if (value == 3) {
            wja.x = 3600;
        } else if (value == 4) {
            wja.x = 18000;
        }
        this.b.g(i);
        dgc.h(this.currentAccount).u(false);
    }

    public final void s0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ue6.M0(2131751390, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131751389, null);
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.j(ue6.M0(2131751388, null), new gp6(this, (byte) 28));
                hdVar.show();
                cub.X((TextView) hdVar.c(-1), etb.q7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = ue6.M0(2131753785, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M02;
                    pu7 pu7Var = new pu7(getParentActivity(), null);
                    pu7Var.setMinValue(0);
                    pu7Var.setMaxValue(4);
                    int i2 = wja.x;
                    if (i2 == 0) {
                        pu7Var.setValue(0);
                    } else if (i2 == 60) {
                        pu7Var.setValue(1);
                    } else if (i2 == 300) {
                        pu7Var.setValue(2);
                    } else if (i2 == 3600) {
                        pu7Var.setValue(3);
                    } else if (i2 == 18000) {
                        pu7Var.setValue(4);
                    }
                    pu7Var.setFormatter(new bt7((byte) 19));
                    alertDialog$Builder2.n(pu7Var);
                    alertDialog$Builder2.g(ue6.M0(2131751311, null), new af(this, pu7Var, i, (byte) 12));
                    showDialog(hdVar2);
                }
            } else if (i == this.fingerprintRow) {
                wja.C = !wja.C;
                dgc.h(this.currentAccount).u(false);
                ((bqb) view).setChecked(wja.C);
            } else if (i == this.O) {
                wja.z = !wja.z;
                dgc.h(this.currentAccount).u(false);
                ((bqb) view).setChecked(wja.z);
                or7.e().k(or7.n0, Boolean.FALSE);
                if (!wja.z) {
                    ij.r0(this, null, ue6.M0(2131745559, null), null);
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
                dgc.h(this.currentAccount).u(false);
                ((bqb) view).setChecked(D.V());
            } else if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                ra raVar = new ra((byte) 3, view, U);
                i65 i65Var = D2.c;
                if (i65Var == null) {
                    raVar.a(Boolean.FALSE);
                    return;
                }
                i65.i.execute(new v61(i65Var, i65Var.l(), z2, new dl3(raVar, (byte) 13), (byte) 1));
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
            for (rl2 rl2Var : this.n.f) {
                rl2Var.A(1.0f);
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
        gl.B3(f, view, new u28(this, (byte) 3));
    }

    public final void u0() {
        String obj;
        rl2[] rl2VarArr;
        rl2[] rl2VarArr2;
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
                gl.S3(this.r, true);
                for (rl2 rl2Var : this.n.f) {
                    rl2Var.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                t0();
                this.n.removeCallbacks(this.T);
                this.n.post(new u28(this, (byte) 0));
                return;
            }
            boolean isEmpty = wja.r.isEmpty();
            try {
                wja.v = new byte[16];
                Utilities.b.nextBytes(wja.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(wja.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(wja.v, 0, bArr, bytes.length + 16, 16);
                wja.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                zd4.g(e, true);
            }
            wja.z = true;
            wja.q = this.E ? 1 : 0;
            wja.x();
            this.h.clearFocus();
            gl.u1(this.h);
            for (rl2 rl2Var2 : this.n.f) {
                rl2Var2.clearFocus();
                gl.u1(rl2Var2);
            }
            this.w.setEditText(null);
            m0(new v28(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = wja.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), ue6.a0("TooManyTries", null, 2131743677, ue6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (rl2 rl2Var3 : this.n.f) {
                    rl2Var3.setText("");
                }
                this.h.setText("");
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
            } else if (!wja.g(obj)) {
                wja.r();
                this.h.setText("");
                for (rl2 rl2Var4 : this.n.f) {
                    rl2Var4.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
            } else {
                wja.u = 0;
                wja.x();
                this.h.clearFocus();
                gl.u1(this.h);
                for (rl2 rl2Var5 : this.n.f) {
                    rl2Var5.clearFocus();
                    gl.u1(rl2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    m0(new u28(this, (byte) 1));
                } else {
                    m0(new u28(this, (byte) 2));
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
        r7 r7Var = this.R;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        this.d.setText(ue6.M0(2131751772, null));
        this.e.setText(gl.T2(ue6.M0(2131747370, null)));
        if (q0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.G = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (rl2 rl2Var : this.n.f) {
            rl2Var.setText("");
        }
        x0();
        this.F = true;
    }

    public final void w0(boolean z, boolean z2) {
        q53 q53Var;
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
            q63 q63Var = this.w;
            if (!z) {
                i = 8;
            }
            q63Var.setVisibility(i);
            q63 q63Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            q63Var2.setAlpha(f);
            q63 q63Var3 = this.w;
            if (!z) {
                f2 = gl.M(230.0f);
            }
            q63Var3.setTranslationY(f2);
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(150L);
        if (z) {
            q53Var = q53.f;
        } else {
            q53Var = lu3.e;
        }
        duration.setInterpolator(q53Var);
        duration.addUpdateListener(new ws7(this, (byte) 3));
        duration.addListener(new eh4((byte) 18, this, z));
        duration.start();
    }

    public final void x0() {
        if (q0()) {
            this.n.f[0].requestFocus();
            if (!o0()) {
                gl.F3(this.n.f[0]);
            }
        } else if (p0()) {
            this.h.requestFocus();
            gl.F3(this.h);
        }
    }

    public final void y0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751663;
        byte b = this.y;
        if (b == 2) {
            charSequence = ue6.M0(2131751068, null);
        } else if (b == 3) {
            charSequence = ue6.M0(2131742831, null);
        } else if (!this.F) {
            if (!this.E) {
                i = 2131751664;
            } else {
                i = 2131751663;
            }
            charSequence = ue6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(ue6.M0(2131751068, null), z, false);
        } else if (b == 3) {
            this.e.setText(ue6.M0(2131742831, null));
        } else if (!this.F) {
            bsb bsbVar = this.e;
            if (!this.E) {
                i2 = 2131751664;
            }
            bsbVar.a(ue6.M0(i2, null), z, false);
        }
        if (q0()) {
            gl.U3(this.n, true, 1.0f, true, z);
            gl.U3(this.f, false, 1.0f, true, z);
        } else if (p0()) {
            gl.U3(this.n, false, 1.0f, true, z);
            gl.U3(this.f, true, 1.0f, true, z);
        }
        if (p0()) {
            v28 v28Var = new v28(this, z, (byte) 1);
            this.U = v28Var;
            gl.e3(v28Var, 3000L);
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
            if (new qj0(new pj0(org.telegram.messenger.a.b)).a(15) == 0) {
                Typeface typeface = gl.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            zd4.g(th, true);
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
            if (i65.i(org.telegram.messenger.a.b)) {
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
