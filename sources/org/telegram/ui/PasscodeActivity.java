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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements kp7 {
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
    public final u08 T;
    public v08 U;
    public u76 V;
    public vf4 W;
    public t49 a;
    private int autoLockRow;
    public s30 b;
    public u99 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public xpb e;
    public qw7 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public bh6 n;
    public TextView r;
    public ImageView s;
    public r63 w;
    public br4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new u08(this, (byte) 5);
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
        if (!rha.r.isEmpty()) {
            return new PasscodeActivity(2);
        }
        return new u8(6);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.I6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    @Override
    public final android.view.View createView(android.content.Context r29) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.n0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                z0();
                s30 s30Var = this.b;
                if (s30Var != null) {
                    s30Var.f();
                }
            }
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.a7));
        if (this.y != 0) {
            arrayList.add(new csb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.s8));
        }
        arrayList.add(new csb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G8));
        arrayList.add(new csb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.E8));
        arrayList.add(new csb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.F8));
        arrayList.add(new csb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.D6));
        arrayList.add(new csb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.k6));
        arrayList.add(new csb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l6));
        arrayList.add(new csb(this.c, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.M6));
        arrayList.add(new csb(this.c, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.N6));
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
            bh6 bh6Var = this.n;
            vl2[] vl2VarArr = bh6Var.f;
            if (i < vl2VarArr.length) {
                vl2 vl2Var = vl2VarArr[i];
                vl2Var.postDelayed(new w08(vl2Var, (byte) 0), i * 75);
                i++;
            } else {
                bh6Var.postDelayed(new vn7(this, runnable, (byte) 17), (vl2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean o0() {
        if (q0() && this.y != 0 && !hm.O1()) {
            Point point = hm.q;
            if (point.x < point.y && !hm.A1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        vl2[] vl2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        w0(o0(), false);
        t49 t49Var = this.a;
        if (t49Var != null) {
            if (!hm.M1()) {
                Point point = hm.q;
                if (point.x < point.y) {
                    i = 0;
                    t49Var.setVisibility(i);
                }
            }
            i = 8;
            t49Var.setVisibility(i);
        }
        bh6 bh6Var = this.n;
        if (bh6Var != null && (vl2VarArr = bh6Var.f) != null) {
            for (vl2 vl2Var : vl2VarArr) {
                vl2Var.setShowSoftInputOnFocusCompat(!o0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        if (this.y == 0) {
            op7.e().b(this, op7.n0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            op7.e().n(this, op7.n0);
        }
        hm.y2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        hm.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        s30 s30Var = this.b;
        if (s30Var != null) {
            s30Var.f();
        }
        if (this.y != 0 && !o0()) {
            hm.d3(new u08(this, (byte) 6), 200L);
        }
        hm.V2(getParentActivity(), this.classGuid);
        if (o0()) {
            hm.t1(this.fragmentView);
            hm.W2(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                asb.l(editTextBoldCursor, 30, brb.l6, null);
            }
        } catch (Exception e) {
            fd4.g(e, true);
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
        if ((b == 1 && this.E) || ((b == 2 || b == 3) && rha.q == 1)) {
            return true;
        }
        return false;
    }

    public final boolean q0() {
        byte b = this.y;
        if ((b == 1 && !this.E) || ((b == 2 || b == 3) && rha.q == 0)) {
            return true;
        }
        return false;
    }

    public final void r0(ns7 ns7Var, int i) {
        int value = ns7Var.getValue();
        if (value == 0) {
            rha.x = 0;
        } else if (value == 1) {
            rha.x = 60;
        } else if (value == 2) {
            rha.x = 300;
        } else if (value == 3) {
            rha.x = 3600;
        } else if (value == 4) {
            rha.x = 18000;
        }
        this.b.g(i);
        aec.h(this.currentAccount).u(false);
    }

    public final void s0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = nd6.M0(2131751366, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131751365, null);
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.j(nd6.M0(2131751364, null), new ez7(this, (byte) 1));
                ieVar.show();
                asb.X((TextView) ieVar.c(-1), brb.q7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = nd6.M0(2131753761, null);
                    ie ieVar2 = alertDialog$Builder2.a;
                    ieVar2.S = M02;
                    ns7 ns7Var = new ns7(getParentActivity(), null);
                    ns7Var.setMinValue(0);
                    ns7Var.setMaxValue(4);
                    int i2 = rha.x;
                    if (i2 == 0) {
                        ns7Var.setValue(0);
                    } else if (i2 == 60) {
                        ns7Var.setValue(1);
                    } else if (i2 == 300) {
                        ns7Var.setValue(2);
                    } else if (i2 == 3600) {
                        ns7Var.setValue(3);
                    } else if (i2 == 18000) {
                        ns7Var.setValue(4);
                    }
                    ns7Var.setFormatter(new pw7((byte) 14));
                    alertDialog$Builder2.n(ns7Var);
                    alertDialog$Builder2.g(nd6.M0(2131751287, null), new cg(this, ns7Var, i, (byte) 12));
                    showDialog(ieVar2);
                }
            } else if (i == this.fingerprintRow) {
                rha.C = !rha.C;
                aec.h(this.currentAccount).u(false);
                ((xnb) view).setChecked(rha.C);
            } else if (i == this.O) {
                rha.z = !rha.z;
                aec.h(this.currentAccount).u(false);
                ((xnb) view).setChecked(rha.z);
                op7.e().k(op7.n0, Boolean.FALSE);
                if (!rha.z) {
                    jk.r0(this, null, nd6.M0(2131745540, null), null);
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
                aec.h(this.currentAccount).u(false);
                ((xnb) view).setChecked(C.S());
            } else if (i == this.L) {
                org.telegram.ui.Wallet.c C2 = org.telegram.ui.Wallet.c.C(this.currentAccount);
                boolean R = C2.R();
                boolean z2 = !R;
                sa saVar = new sa((byte) 3, view, R);
                d55 d55Var = C2.c;
                if (d55Var == null) {
                    saVar.a(Boolean.FALSE);
                    return;
                }
                d55.i.execute(new j71(d55Var, d55Var.l(), z2, new gl3(saVar, (byte) 13), (byte) 1));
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
            for (vl2 vl2Var : this.n.f) {
                vl2Var.A(1.0f);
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
        hm.A3(f, view, new u08(this, (byte) 3));
    }

    public final void u0() {
        String obj;
        vl2[] vl2VarArr;
        vl2[] vl2VarArr2;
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
                hm.R3(this.r, true);
                for (vl2 vl2Var : this.n.f) {
                    vl2Var.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                t0();
                this.n.removeCallbacks(this.T);
                this.n.post(new u08(this, (byte) 0));
                return;
            }
            boolean isEmpty = rha.r.isEmpty();
            try {
                rha.v = new byte[16];
                Utilities.b.nextBytes(rha.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(rha.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(rha.v, 0, bArr, bytes.length + 16, 16);
                rha.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                fd4.g(e, true);
            }
            rha.z = true;
            rha.q = this.E ? 1 : 0;
            rha.x();
            this.h.clearFocus();
            hm.t1(this.h);
            for (vl2 vl2Var2 : this.n.f) {
                vl2Var2.clearFocus();
                hm.t1(vl2Var2);
            }
            this.w.setEditText(null);
            m0(new v08(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = rha.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), nd6.a0("TooManyTries", null, 2131743658, nd6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (vl2 vl2Var3 : this.n.f) {
                    vl2Var3.setText("");
                }
                this.h.setText("");
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
            } else if (!rha.g(obj)) {
                rha.r();
                this.h.setText("");
                for (vl2 vl2Var4 : this.n.f) {
                    vl2Var4.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
            } else {
                rha.u = 0;
                rha.x();
                this.h.clearFocus();
                hm.t1(this.h);
                for (vl2 vl2Var5 : this.n.f) {
                    vl2Var5.clearFocus();
                    hm.t1(vl2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    m0(new u08(this, (byte) 1));
                } else {
                    m0(new u08(this, (byte) 2));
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
        this.d.setText(nd6.M0(2131751748, null));
        this.e.setText(hm.S2(nd6.M0(2131747351, null)));
        if (q0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.G = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (vl2 vl2Var : this.n.f) {
            vl2Var.setText("");
        }
        x0();
        this.F = true;
    }

    public final void w0(boolean z, boolean z2) {
        r53 r53Var;
        if (z) {
            hm.t1(this.fragmentView);
            hm.W2(getParentActivity(), this.classGuid);
        } else {
            hm.z2(getParentActivity(), this.classGuid);
        }
        int i = 0;
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            r63 r63Var = this.w;
            if (!z) {
                i = 8;
            }
            r63Var.setVisibility(i);
            r63 r63Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            r63Var2.setAlpha(f);
            r63 r63Var3 = this.w;
            if (!z) {
                f2 = hm.L(230.0f);
            }
            r63Var3.setTranslationY(f2);
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(150L);
        if (z) {
            r53Var = r53.f;
        } else {
            r53Var = mu3.e;
        }
        duration.setInterpolator(r53Var);
        duration.addUpdateListener(new fx7(this, (byte) 2));
        duration.addListener(new kg4((byte) 18, this, z));
        duration.start();
    }

    public final void x0() {
        if (q0()) {
            this.n.f[0].requestFocus();
            if (!o0()) {
                hm.E3(this.n.f[0]);
            }
        } else if (p0()) {
            this.h.requestFocus();
            hm.E3(this.h);
        }
    }

    public final void y0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751639;
        byte b = this.y;
        if (b == 2) {
            charSequence = nd6.M0(2131751044, null);
        } else if (b == 3) {
            charSequence = nd6.M0(2131742812, null);
        } else if (!this.F) {
            if (!this.E) {
                i = 2131751640;
            } else {
                i = 2131751639;
            }
            charSequence = nd6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(nd6.M0(2131751044, null), z, false);
        } else if (b == 3) {
            this.e.setText(nd6.M0(2131742812, null));
        } else if (!this.F) {
            xpb xpbVar = this.e;
            if (!this.E) {
                i2 = 2131751640;
            }
            xpbVar.a(nd6.M0(i2, null), z, false);
        }
        if (q0()) {
            hm.T3(this.n, true, 1.0f, true, z);
            hm.T3(this.f, false, 1.0f, true, z);
        } else if (p0()) {
            hm.T3(this.n, false, 1.0f, true, z);
            hm.T3(this.f, true, 1.0f, true, z);
        }
        if (p0()) {
            v08 v08Var = new v08(this, z, (byte) 1);
            this.U = v08Var;
            hm.d3(v08Var, 3000L);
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
            if (new fk0(new ek0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = hm.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            fd4.g(th, true);
        }
        int i2 = this.Q;
        this.autoLockRow = i2;
        this.Q = i2 + 2;
        this.I = i2 + 1;
        if (getMessagesController().m4.v0.f) {
            int i3 = this.Q;
            this.J = i3;
            this.Q = i3 + 2;
            this.K = i3 + 1;
            if (d55.i(org.telegram.messenger.a.b)) {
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
