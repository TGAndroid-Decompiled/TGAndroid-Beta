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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements kv7 {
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
    public final w68 T;
    public x68 U;
    public lc6 V;
    public pi4 W;
    public db9 a;
    private int autoLockRow;
    public t82 b;
    public ag9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public twb e;
    public t28 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public tl6 n;
    public TextView r;
    public ImageView s;
    public f83 w;
    public tt4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new w68(this, (byte) 5);
        this.y = i;
    }

    public static int a0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.autoLockRow;
    }

    public static int b0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.changePasscodeRow;
    }

    public static int c0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.disablePasscodeRow;
    }

    public static int d0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.fingerprintRow;
    }

    public static int k0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static int l0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static int m0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static org.telegram.ui.ActionBar.e o0() {
        if (!doa.r.isEmpty()) {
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
            if (new pk0(new ok0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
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
        if (getMessagesController().n4.w0.f) {
            int i3 = this.Q;
            this.J = i3;
            this.Q = i3 + 2;
            this.K = i3 + 1;
            if (n95.i(org.telegram.messenger.a.b)) {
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
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.C6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    @Override
    public final android.view.View createView(android.content.Context r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                A0();
                t82 t82Var = this.b;
                if (t82Var != null) {
                    t82Var.f();
                }
            }
        }
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.U6));
        if (this.y != 0) {
            arrayList.add(new zyb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.m8));
        }
        arrayList.add(new zyb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.A8));
        arrayList.add(new zyb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.y8));
        arrayList.add(new zyb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.z8));
        arrayList.add(new zyb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.x6));
        arrayList.add(new zyb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.e6));
        arrayList.add(new zyb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.f6));
        arrayList.add(new zyb(this.c, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.G6));
        arrayList.add(new zyb(this.c, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.H6));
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

    public final void n0(Runnable runnable) {
        if (!r0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            tl6 tl6Var = this.n;
            zm2[] zm2VarArr = tl6Var.f;
            if (i < zm2VarArr.length) {
                zm2 zm2Var = zm2VarArr[i];
                zm2Var.postDelayed(new y68(zm2Var, (byte) 0), i * 75);
                i++;
            } else {
                tl6Var.postDelayed(new p48(this, runnable, (byte) 3), (zm2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        zm2[] zm2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        x0(p0(), false);
        db9 db9Var = this.a;
        if (db9Var != null) {
            if (!bm.P1()) {
                Point point = bm.q;
                if (point.x < point.y) {
                    i = 0;
                    db9Var.setVisibility(i);
                }
            }
            i = 8;
            db9Var.setVisibility(i);
        }
        tl6 tl6Var = this.n;
        if (tl6Var != null && (zm2VarArr = tl6Var.f) != null) {
            for (zm2 zm2Var : zm2VarArr) {
                zm2Var.setShowSoftInputOnFocusCompat(!p0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        A0();
        if (this.y == 0) {
            ov7.e().b(this, ov7.p0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            ov7.e().n(this, ov7.p0);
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
        t82 t82Var = this.b;
        if (t82Var != null) {
            t82Var.f();
        }
        if (this.y != 0 && !p0()) {
            bm.g3(new w68(this, (byte) 6), 200L);
        }
        bm.Y2(getParentActivity(), this.classGuid);
        if (p0()) {
            bm.w1(this.fragmentView);
            bm.Z2(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                xyb.l(editTextBoldCursor, 30, vxb.f6, null);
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
        if (r0() && this.y != 0 && !bm.R1()) {
            Point point = bm.q;
            if (point.x < point.y && !bm.D1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean q0() {
        byte b = this.y;
        if ((b == 1 && this.E) || ((b == 2 || b == 3) && doa.q == 1)) {
            return true;
        }
        return false;
    }

    public final boolean r0() {
        byte b = this.y;
        if ((b == 1 && !this.E) || ((b == 2 || b == 3) && doa.q == 0)) {
            return true;
        }
        return false;
    }

    public final void s0(ly7 ly7Var, int i) {
        int value = ly7Var.getValue();
        if (value == 0) {
            doa.x = 0;
        } else if (value == 1) {
            doa.x = 60;
        } else if (value == 2) {
            doa.x = 300;
        } else if (value == 3) {
            doa.x = 3600;
        } else if (value == 4) {
            doa.x = 18000;
        }
        this.b.g(i);
        wkc.h(this.currentAccount).u(false);
    }

    public final void t0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fi6.M0(2131751392, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = fi6.M0(2131751391, null);
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.j(fi6.M0(2131751390, null), new rs6(this, (byte) 28));
                deVar.show();
                xyb.X((TextView) deVar.d(-1), vxb.k7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = fi6.M0(2131753786, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    ly7 ly7Var = new ly7(getParentActivity(), null);
                    ly7Var.setMinValue(0);
                    ly7Var.setMaxValue(4);
                    int i2 = doa.x;
                    if (i2 == 0) {
                        ly7Var.setValue(0);
                    } else if (i2 == 60) {
                        ly7Var.setValue(1);
                    } else if (i2 == 300) {
                        ly7Var.setValue(2);
                    } else if (i2 == 3600) {
                        ly7Var.setValue(3);
                    } else if (i2 == 18000) {
                        ly7Var.setValue(4);
                    }
                    ly7Var.setFormatter(new ms7((byte) 24));
                    alertDialog$Builder2.n(ly7Var);
                    alertDialog$Builder2.g(fi6.M0(2131751313, null), new wf(this, ly7Var, i, (byte) 12));
                    showDialog(deVar2);
                }
            } else if (i == this.fingerprintRow) {
                doa.C = !doa.C;
                wkc.h(this.currentAccount).u(false);
                ((tub) view).setChecked(doa.C);
            } else if (i == this.O) {
                doa.z = !doa.z;
                wkc.h(this.currentAccount).u(false);
                ((tub) view).setChecked(doa.z);
                ov7.e().k(ov7.p0, Boolean.FALSE);
                if (!doa.z) {
                    dk.r0(this, null, fi6.M0(2131745484, null), null);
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
                wkc.h(this.currentAccount).u(false);
                ((tub) view).setChecked(D.V());
            } else if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                va vaVar = new va((byte) 3, view, U);
                n95 n95Var = D2.c;
                if (n95Var == null) {
                    vaVar.a(Boolean.FALSE);
                    return;
                }
                n95.i.execute(new v71(n95Var, n95Var.l(), z2, new sm3(vaVar, (byte) 14), (byte) 1));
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
            for (zm2 zm2Var : this.n.f) {
                zm2Var.B(1.0f);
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
        bm.D3(f, view, new w68(this, (byte) 3));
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
        zm2[] zm2VarArr;
        zm2[] zm2VarArr2;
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
                bm.U3(this.r, true);
                for (zm2 zm2Var : this.n.f) {
                    zm2Var.setText("");
                }
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                u0();
                this.n.removeCallbacks(this.T);
                this.n.post(new w68(this, (byte) 0));
                return;
            }
            boolean isEmpty = doa.r.isEmpty();
            try {
                doa.v = new byte[16];
                Utilities.b.nextBytes(doa.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(doa.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(doa.v, 0, bArr, bytes.length + 16, 16);
                doa.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                zf4.g(e, true);
            }
            doa.z = true;
            doa.q = this.E ? 1 : 0;
            doa.x();
            this.h.clearFocus();
            bm.w1(this.h);
            for (zm2 zm2Var2 : this.n.f) {
                zm2Var2.clearFocus();
                bm.w1(zm2Var2);
            }
            this.w.setEditText(null);
            n0(new x68(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = doa.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), fi6.a0("TooManyTries", null, 2131743593, fi6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (zm2 zm2Var3 : this.n.f) {
                    zm2Var3.setText("");
                }
                this.h.setText("");
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                u0();
            } else if (!doa.g(obj)) {
                doa.r();
                this.h.setText("");
                for (zm2 zm2Var4 : this.n.f) {
                    zm2Var4.setText("");
                }
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                u0();
            } else {
                doa.u = 0;
                doa.x();
                this.h.clearFocus();
                bm.w1(this.h);
                for (zm2 zm2Var5 : this.n.f) {
                    zm2Var5.clearFocus();
                    bm.w1(zm2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    n0(new w68(this, (byte) 1));
                } else {
                    n0(new w68(this, (byte) 2));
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
        this.d.setText(fi6.M0(2131751774, null));
        this.e.setText(bm.V2(fi6.M0(2131747298, null)));
        if (r0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.G = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (zm2 zm2Var : this.n.f) {
            zm2Var.setText("");
        }
        y0();
        this.F = true;
    }

    public final void x0(boolean z, boolean z2) {
        f73 f73Var;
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
            f83 f83Var = this.w;
            if (!z) {
                i = 8;
            }
            f83Var.setVisibility(i);
            f83 f83Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            f83Var2.setAlpha(f);
            f83 f83Var3 = this.w;
            if (!z) {
                f2 = bm.M(230.0f);
            }
            f83Var3.setTranslationY(f2);
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(150L);
        if (z) {
            f73Var = f73.f;
        } else {
            f73Var = bw3.e;
        }
        duration.setInterpolator(f73Var);
        duration.addUpdateListener(new qf6(this, (byte) 10));
        duration.addListener(new dj4((byte) 18, this, z));
        duration.start();
    }

    public final void y0() {
        if (r0()) {
            this.n.f[0].requestFocus();
            if (!p0()) {
                bm.H3(this.n.f[0]);
            }
        } else if (q0()) {
            this.h.requestFocus();
            bm.H3(this.h);
        }
    }

    public final void z0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751665;
        byte b = this.y;
        if (b == 2) {
            charSequence = fi6.M0(2131751070, null);
        } else if (b == 3) {
            charSequence = fi6.M0(2131742746, null);
        } else if (!this.F) {
            if (!this.E) {
                i = 2131751666;
            } else {
                i = 2131751665;
            }
            charSequence = fi6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(fi6.M0(2131751070, null), z, false);
        } else if (b == 3) {
            this.e.setText(fi6.M0(2131742746, null));
        } else if (!this.F) {
            twb twbVar = this.e;
            if (!this.E) {
                i2 = 2131751666;
            }
            twbVar.a(fi6.M0(i2, null), z, false);
        }
        if (r0()) {
            bm.W3(this.n, true, 1.0f, true, z);
            bm.W3(this.f, false, 1.0f, true, z);
        } else if (q0()) {
            bm.W3(this.n, false, 1.0f, true, z);
            bm.W3(this.f, true, 1.0f, true, z);
        }
        if (q0()) {
            x68 x68Var = new x68(this, z, (byte) 1);
            this.U = x68Var;
            bm.g3(x68Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        x0(p0(), z);
        y0();
    }
}
