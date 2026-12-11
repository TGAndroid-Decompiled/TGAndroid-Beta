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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements nu7 {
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
    public final v58 T;
    public w58 U;
    public pb6 V;
    public ci4 W;
    public ca9 a;
    private int autoLockRow;
    public t82 b;
    public ye9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public gvb e;
    public r18 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public xk6 n;
    public TextView r;
    public ImageView s;
    public r73 w;
    public gt4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new v58(this, (byte) 5);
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
        if (!uma.r.isEmpty()) {
            return new PasscodeActivity(2);
        }
        return new w8(6);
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
                Typeface typeface = am.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            lf4.g(th, true);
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
            if (w85.i(org.telegram.messenger.a.b)) {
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
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override
    public final android.view.View createView(android.content.Context r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.p0) {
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
    public final ye9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.a7));
        if (this.y != 0) {
            arrayList.add(new jxb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.s8));
        }
        arrayList.add(new jxb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G8));
        arrayList.add(new jxb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.E8));
        arrayList.add(new jxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.F8));
        arrayList.add(new jxb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.D6));
        arrayList.add(new jxb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.k6));
        arrayList.add(new jxb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l6));
        arrayList.add(new jxb(this.c, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.M6));
        arrayList.add(new jxb(this.c, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.N6));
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
            xk6 xk6Var = this.n;
            nm2[] nm2VarArr = xk6Var.f;
            if (i < nm2VarArr.length) {
                nm2 nm2Var = nm2VarArr[i];
                nm2Var.postDelayed(new x58(nm2Var, (byte) 0), i * 75);
                i++;
            } else {
                xk6Var.postDelayed(new m38(this, runnable, (byte) 3), (nm2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        nm2[] nm2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        x0(p0(), false);
        ca9 ca9Var = this.a;
        if (ca9Var != null) {
            if (!am.P1()) {
                Point point = am.q;
                if (point.x < point.y) {
                    i = 0;
                    ca9Var.setVisibility(i);
                }
            }
            i = 8;
            ca9Var.setVisibility(i);
        }
        xk6 xk6Var = this.n;
        if (xk6Var != null && (nm2VarArr = xk6Var.f) != null) {
            for (nm2 nm2Var : nm2VarArr) {
                nm2Var.setShowSoftInputOnFocusCompat(!p0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        A0();
        if (this.y == 0) {
            ru7.e().b(this, ru7.p0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            ru7.e().n(this, ru7.p0);
        }
        am.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        am.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.b;
        if (t82Var != null) {
            t82Var.f();
        }
        if (this.y != 0 && !p0()) {
            am.g3(new v58(this, (byte) 6), 200L);
        }
        am.Y2(getParentActivity(), this.classGuid);
        if (p0()) {
            am.w1(this.fragmentView);
            am.Z2(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                hxb.l(editTextBoldCursor, 30, jwb.l6, null);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.y != 0) {
            y0();
        }
    }

    public final boolean p0() {
        if (r0() && this.y != 0 && !am.R1()) {
            Point point = am.q;
            if (point.x < point.y && !am.D1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean q0() {
        byte b = this.y;
        if ((b == 1 && this.E) || ((b == 2 || b == 3) && uma.q == 1)) {
            return true;
        }
        return false;
    }

    public final boolean r0() {
        byte b = this.y;
        if ((b == 1 && !this.E) || ((b == 2 || b == 3) && uma.q == 0)) {
            return true;
        }
        return false;
    }

    public final void s0(ox7 ox7Var, int i) {
        int value = ox7Var.getValue();
        if (value == 0) {
            uma.x = 0;
        } else if (value == 1) {
            uma.x = 60;
        } else if (value == 2) {
            uma.x = 300;
        } else if (value == 3) {
            uma.x = 3600;
        } else if (value == 4) {
            uma.x = 18000;
        }
        this.b.g(i);
        djc.h(this.currentAccount).u(false);
    }

    public final void t0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = jh6.M0(2131751392, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131751391, null);
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.j(jh6.M0(2131751390, null), new cp6(this, (byte) 29));
                ceVar.show();
                hxb.X((TextView) ceVar.d(-1), jwb.q7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = jh6.M0(2131753786, null);
                    ce ceVar2 = alertDialog$Builder2.a;
                    ceVar2.S = M02;
                    ox7 ox7Var = new ox7(getParentActivity(), null);
                    ox7Var.setMinValue(0);
                    ox7Var.setMaxValue(4);
                    int i2 = uma.x;
                    if (i2 == 0) {
                        ox7Var.setValue(0);
                    } else if (i2 == 60) {
                        ox7Var.setValue(1);
                    } else if (i2 == 300) {
                        ox7Var.setValue(2);
                    } else if (i2 == 3600) {
                        ox7Var.setValue(3);
                    } else if (i2 == 18000) {
                        ox7Var.setValue(4);
                    }
                    ox7Var.setFormatter(new mt7((byte) 23));
                    alertDialog$Builder2.n(ox7Var);
                    alertDialog$Builder2.g(jh6.M0(2131751313, null), new vf(this, ox7Var, i, (byte) 12));
                    showDialog(ceVar2);
                }
            } else if (i == this.fingerprintRow) {
                uma.C = !uma.C;
                djc.h(this.currentAccount).u(false);
                ((ftb) view).setChecked(uma.C);
            } else if (i == this.O) {
                uma.z = !uma.z;
                djc.h(this.currentAccount).u(false);
                ((ftb) view).setChecked(uma.z);
                ru7.e().k(ru7.p0, Boolean.FALSE);
                if (!uma.z) {
                    ck.r0(this, null, jh6.M0(2131745500, null), null);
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
                djc.h(this.currentAccount).u(false);
                ((ftb) view).setChecked(D.V());
            } else if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                ua uaVar = new ua((byte) 3, view, U);
                w85 w85Var = D2.c;
                if (w85Var == null) {
                    uaVar.a(Boolean.FALSE);
                    return;
                }
                w85.i.execute(new s71(w85Var, w85Var.l(), z2, new fm3(uaVar, (byte) 13), (byte) 1));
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
            for (nm2 nm2Var : this.n.f) {
                nm2Var.B(1.0f);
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
        am.D3(f, view, new v58(this, (byte) 3));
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
        nm2[] nm2VarArr;
        nm2[] nm2VarArr2;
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
                am.U3(this.r, true);
                for (nm2 nm2Var : this.n.f) {
                    nm2Var.setText("");
                }
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                u0();
                this.n.removeCallbacks(this.T);
                this.n.post(new v58(this, (byte) 0));
                return;
            }
            boolean isEmpty = uma.r.isEmpty();
            try {
                uma.v = new byte[16];
                Utilities.b.nextBytes(uma.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(uma.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(uma.v, 0, bArr, bytes.length + 16, 16);
                uma.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                lf4.g(e, true);
            }
            uma.z = true;
            uma.q = this.E ? 1 : 0;
            uma.x();
            this.h.clearFocus();
            am.w1(this.h);
            for (nm2 nm2Var2 : this.n.f) {
                nm2Var2.clearFocus();
                am.w1(nm2Var2);
            }
            this.w.setEditText(null);
            n0(new w58(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = uma.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), jh6.a0("TooManyTries", null, 2131743609, jh6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (nm2 nm2Var3 : this.n.f) {
                    nm2Var3.setText("");
                }
                this.h.setText("");
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                u0();
            } else if (!uma.g(obj)) {
                uma.r();
                this.h.setText("");
                for (nm2 nm2Var4 : this.n.f) {
                    nm2Var4.setText("");
                }
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                u0();
            } else {
                uma.u = 0;
                uma.x();
                this.h.clearFocus();
                am.w1(this.h);
                for (nm2 nm2Var5 : this.n.f) {
                    nm2Var5.clearFocus();
                    am.w1(nm2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    n0(new v58(this, (byte) 1));
                } else {
                    n0(new v58(this, (byte) 2));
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
        this.d.setText(jh6.M0(2131751774, null));
        this.e.setText(am.V2(jh6.M0(2131747314, null)));
        if (r0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.G = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (nm2 nm2Var : this.n.f) {
            nm2Var.setText("");
        }
        y0();
        this.F = true;
    }

    public final void x0(boolean z, boolean z2) {
        r63 r63Var;
        if (z) {
            am.w1(this.fragmentView);
            am.Z2(getParentActivity(), this.classGuid);
        } else {
            am.C2(getParentActivity(), this.classGuid);
        }
        int i = 0;
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            r73 r73Var = this.w;
            if (!z) {
                i = 8;
            }
            r73Var.setVisibility(i);
            r73 r73Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            r73Var2.setAlpha(f);
            r73 r73Var3 = this.w;
            if (!z) {
                f2 = am.M(230.0f);
            }
            r73Var3.setTranslationY(f2);
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(150L);
        if (z) {
            r63Var = r63.f;
        } else {
            r63Var = nv3.e;
        }
        duration.setInterpolator(r63Var);
        duration.addUpdateListener(new ue6(this, (byte) 9));
        duration.addListener(new ri4((byte) 18, this, z));
        duration.start();
    }

    public final void y0() {
        if (r0()) {
            this.n.f[0].requestFocus();
            if (!p0()) {
                am.H3(this.n.f[0]);
            }
        } else if (q0()) {
            this.h.requestFocus();
            am.H3(this.h);
        }
    }

    public final void z0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751665;
        byte b = this.y;
        if (b == 2) {
            charSequence = jh6.M0(2131751070, null);
        } else if (b == 3) {
            charSequence = jh6.M0(2131742763, null);
        } else if (!this.F) {
            if (!this.E) {
                i = 2131751666;
            } else {
                i = 2131751665;
            }
            charSequence = jh6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(jh6.M0(2131751070, null), z, false);
        } else if (b == 3) {
            this.e.setText(jh6.M0(2131742763, null));
        } else if (!this.F) {
            gvb gvbVar = this.e;
            if (!this.E) {
                i2 = 2131751666;
            }
            gvbVar.a(jh6.M0(i2, null), z, false);
        }
        if (r0()) {
            am.W3(this.n, true, 1.0f, true, z);
            am.W3(this.f, false, 1.0f, true, z);
        } else if (q0()) {
            am.W3(this.n, false, 1.0f, true, z);
            am.W3(this.f, true, 1.0f, true, z);
        }
        if (q0()) {
            w58 w58Var = new w58(this, z, (byte) 1);
            this.U = w58Var;
            am.g3(w58Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        x0(p0(), z);
        y0();
    }
}
