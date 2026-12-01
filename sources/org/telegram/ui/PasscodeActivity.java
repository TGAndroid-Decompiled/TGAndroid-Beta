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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements jr7 {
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
    public final t28 T;
    public u28 U;
    public a96 V;
    public oh4 W;
    public u69 a;
    private int autoLockRow;
    public c30 b;
    public tb9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public zrb e;
    public ry7 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public ji6 n;
    public TextView r;
    public ImageView s;
    public q63 w;
    public yr4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new t28(this, (byte) 5);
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
        if (!vja.r.isEmpty()) {
            return new PasscodeActivity(2);
        }
        return new u8(6);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.I6));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    @Override
    public final android.view.View createView(android.content.Context r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.n0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                y0();
                c30 c30Var = this.b;
                if (c30Var != null) {
                    c30Var.f();
                }
            }
        }
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.a7));
        if (this.y != 0) {
            arrayList.add(new cub(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.s8));
        }
        arrayList.add(new cub(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.G8));
        arrayList.add(new cub(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.E8));
        arrayList.add(new cub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.F8));
        arrayList.add(new cub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.D6));
        arrayList.add(new cub(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.k6));
        arrayList.add(new cub(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l6));
        arrayList.add(new cub(this.c, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.M6));
        arrayList.add(new cub(this.c, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.N6));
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
            ji6 ji6Var = this.n;
            rl2[] rl2VarArr = ji6Var.f;
            if (i < rl2VarArr.length) {
                rl2 rl2Var = rl2VarArr[i];
                rl2Var.postDelayed(new v28(rl2Var, (byte) 0), i * 75);
                i++;
            } else {
                ji6Var.postDelayed(new cp7(this, runnable, (byte) 20), (rl2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean n0() {
        if (p0() && this.y != 0 && !gl.P1()) {
            Point point = gl.q;
            if (point.x < point.y && !gl.B1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean o0() {
        byte b = this.y;
        if ((b == 1 && this.E) || ((b == 2 || b == 3) && vja.q == 1)) {
            return true;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        rl2[] rl2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        v0(n0(), false);
        u69 u69Var = this.a;
        if (u69Var != null) {
            if (!gl.N1()) {
                Point point = gl.q;
                if (point.x < point.y) {
                    i = 0;
                    u69Var.setVisibility(i);
                }
            }
            i = 8;
            u69Var.setVisibility(i);
        }
        ji6 ji6Var = this.n;
        if (ji6Var != null && (rl2VarArr = ji6Var.f) != null) {
            for (rl2 rl2Var : rl2VarArr) {
                rl2Var.setShowSoftInputOnFocusCompat(!n0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        y0();
        if (this.y == 0) {
            nr7.e().b(this, nr7.n0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            nr7.e().n(this, nr7.n0);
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
        if (this.y != 0 && !n0()) {
            gl.e3(new t28(this, (byte) 6), 200L);
        }
        gl.W2(getParentActivity(), this.classGuid);
        if (n0()) {
            gl.u1(this.fragmentView);
            gl.X2(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                aub.l(editTextBoldCursor, 30, ctb.l6, null);
            }
        } catch (Exception e) {
            ae4.g(e, true);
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
        if ((b == 1 && !this.E) || ((b == 2 || b == 3) && vja.q == 0)) {
            return true;
        }
        return false;
    }

    public final void q0(ou7 ou7Var, int i) {
        int value = ou7Var.getValue();
        if (value == 0) {
            vja.x = 0;
        } else if (value == 1) {
            vja.x = 60;
        } else if (value == 2) {
            vja.x = 300;
        } else if (value == 3) {
            vja.x = 3600;
        } else if (value == 4) {
            vja.x = 18000;
        }
        this.b.g(i);
        bgc.h(this.currentAccount).u(false);
    }

    public final void r0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ve6.M0(2131751390, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.M0(2131751389, null);
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                alertDialog$Builder.j(ve6.M0(2131751388, null), new hp6(this, (byte) 29));
                hdVar.show();
                aub.X((TextView) hdVar.c(-1), ctb.q7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = ve6.M0(2131753785, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M02;
                    ou7 ou7Var = new ou7(getParentActivity(), null);
                    ou7Var.setMinValue(0);
                    ou7Var.setMaxValue(4);
                    int i2 = vja.x;
                    if (i2 == 0) {
                        ou7Var.setValue(0);
                    } else if (i2 == 60) {
                        ou7Var.setValue(1);
                    } else if (i2 == 300) {
                        ou7Var.setValue(2);
                    } else if (i2 == 3600) {
                        ou7Var.setValue(3);
                    } else if (i2 == 18000) {
                        ou7Var.setValue(4);
                    }
                    ou7Var.setFormatter(new at7((byte) 19));
                    alertDialog$Builder2.n(ou7Var);
                    alertDialog$Builder2.g(ve6.M0(2131751311, null), new af(this, ou7Var, i, (byte) 12));
                    showDialog(hdVar2);
                }
            } else if (i == this.fingerprintRow) {
                vja.C = !vja.C;
                bgc.h(this.currentAccount).u(false);
                ((zpb) view).setChecked(vja.C);
            } else if (i == this.O) {
                vja.z = !vja.z;
                bgc.h(this.currentAccount).u(false);
                ((zpb) view).setChecked(vja.z);
                nr7.e().k(nr7.n0, Boolean.FALSE);
                if (!vja.z) {
                    ij.r0(this, null, ve6.M0(2131745564, null), null);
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
                bgc.h(this.currentAccount).u(false);
                ((zpb) view).setChecked(D.V());
            } else if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                ra raVar = new ra((byte) 3, view, U);
                j65 j65Var = D2.c;
                if (j65Var == null) {
                    raVar.a(Boolean.FALSE);
                    return;
                }
                j65.i.execute(new v61(j65Var, j65Var.l(), z2, new dl3(raVar, (byte) 13), (byte) 1));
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
            for (rl2 rl2Var : this.n.f) {
                rl2Var.A(1.0f);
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
        gl.B3(f, view, new t28(this, (byte) 3));
    }

    public final void t0() {
        String obj;
        rl2[] rl2VarArr;
        rl2[] rl2VarArr2;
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
                gl.S3(this.r, true);
                for (rl2 rl2Var : this.n.f) {
                    rl2Var.setText("");
                }
                if (p0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                s0();
                this.n.removeCallbacks(this.T);
                this.n.post(new t28(this, (byte) 0));
                return;
            }
            boolean isEmpty = vja.r.isEmpty();
            try {
                vja.v = new byte[16];
                Utilities.b.nextBytes(vja.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(vja.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(vja.v, 0, bArr, bytes.length + 16, 16);
                vja.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                ae4.g(e, true);
            }
            vja.z = true;
            vja.q = this.E ? 1 : 0;
            vja.x();
            this.h.clearFocus();
            gl.u1(this.h);
            for (rl2 rl2Var2 : this.n.f) {
                rl2Var2.clearFocus();
                gl.u1(rl2Var2);
            }
            this.w.setEditText(null);
            l0(new u28(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = vja.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), ve6.a0("TooManyTries", null, 2131743682, ve6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (rl2 rl2Var3 : this.n.f) {
                    rl2Var3.setText("");
                }
                this.h.setText("");
                if (p0()) {
                    this.n.f[0].requestFocus();
                }
                s0();
            } else if (!vja.g(obj)) {
                vja.r();
                this.h.setText("");
                for (rl2 rl2Var4 : this.n.f) {
                    rl2Var4.setText("");
                }
                if (p0()) {
                    this.n.f[0].requestFocus();
                }
                s0();
            } else {
                vja.u = 0;
                vja.x();
                this.h.clearFocus();
                gl.u1(this.h);
                for (rl2 rl2Var5 : this.n.f) {
                    rl2Var5.clearFocus();
                    gl.u1(rl2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    l0(new t28(this, (byte) 1));
                } else {
                    l0(new t28(this, (byte) 2));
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
        this.d.setText(ve6.M0(2131751772, null));
        this.e.setText(gl.T2(ve6.M0(2131747375, null)));
        if (p0()) {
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
            q53Var = mu3.e;
        }
        duration.setInterpolator(q53Var);
        duration.addUpdateListener(new vs7(this, (byte) 3));
        duration.addListener(new fh4((byte) 18, this, z));
        duration.start();
    }

    public final void w0() {
        if (p0()) {
            this.n.f[0].requestFocus();
            if (!n0()) {
                gl.F3(this.n.f[0]);
            }
        } else if (o0()) {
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
            charSequence = ve6.M0(2131751068, null);
        } else if (b == 3) {
            charSequence = ve6.M0(2131742836, null);
        } else if (!this.F) {
            if (!this.E) {
                i = 2131751664;
            } else {
                i = 2131751663;
            }
            charSequence = ve6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(ve6.M0(2131751068, null), z, false);
        } else if (b == 3) {
            this.e.setText(ve6.M0(2131742836, null));
        } else if (!this.F) {
            zrb zrbVar = this.e;
            if (!this.E) {
                i2 = 2131751664;
            }
            zrbVar.a(ve6.M0(i2, null), z, false);
        }
        if (p0()) {
            gl.U3(this.n, true, 1.0f, true, z);
            gl.U3(this.f, false, 1.0f, true, z);
        } else if (o0()) {
            gl.U3(this.n, false, 1.0f, true, z);
            gl.U3(this.f, true, 1.0f, true, z);
        }
        if (o0()) {
            u28 u28Var = new u28(this, z, (byte) 1);
            this.U = u28Var;
            gl.e3(u28Var, 3000L);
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
            if (new qj0(new pj0(org.telegram.messenger.a.b)).a(15) == 0) {
                Typeface typeface = gl.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            ae4.g(th, true);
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
            if (j65.i(org.telegram.messenger.a.b)) {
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
