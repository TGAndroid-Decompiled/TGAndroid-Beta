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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements zr7 {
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
    public final j38 T;
    public k38 U;
    public t96 V;
    public ii4 W;
    public n79 a;
    private int autoLockRow;
    public p30 b;
    public lc9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public tsb e;
    public hz7 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public cj6 n;
    public TextView r;
    public ImageView s;
    public j73 w;
    public qs4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new j38(this, (byte) 5);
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
        if (!lka.q.isEmpty()) {
            return new PasscodeActivity(2);
        }
        return new u8(6);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override
    public final android.view.View createView(android.content.Context r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.n0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                z0();
                p30 p30Var = this.b;
                if (p30Var != null) {
                    p30Var.f();
                }
            }
        }
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.a7));
        if (this.y != 0) {
            arrayList.add(new wub(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.s8));
        }
        arrayList.add(new wub(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G8));
        arrayList.add(new wub(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.E8));
        arrayList.add(new wub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.F8));
        arrayList.add(new wub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.D6));
        arrayList.add(new wub(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.k6));
        arrayList.add(new wub(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l6));
        arrayList.add(new wub(this.c, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.c, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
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
            cj6 cj6Var = this.n;
            em2[] em2VarArr = cj6Var.f;
            if (i < em2VarArr.length) {
                em2 em2Var = em2VarArr[i];
                em2Var.postDelayed(new l38(em2Var, (byte) 0), i * 75);
                i++;
            } else {
                cj6Var.postDelayed(new rp7(this, runnable, (byte) 21), (em2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean o0() {
        if (q0() && this.y != 0 && !ol.P1()) {
            Point point = ol.q;
            if (point.x < point.y && !ol.B1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        em2[] em2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        w0(o0(), false);
        n79 n79Var = this.a;
        if (n79Var != null) {
            if (!ol.N1()) {
                Point point = ol.q;
                if (point.x < point.y) {
                    i = 0;
                    n79Var.setVisibility(i);
                }
            }
            i = 8;
            n79Var.setVisibility(i);
        }
        cj6 cj6Var = this.n;
        if (cj6Var != null && (em2VarArr = cj6Var.f) != null) {
            for (em2 em2Var : em2VarArr) {
                em2Var.setShowSoftInputOnFocusCompat(!o0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        if (this.y == 0) {
            ds7.e().b(this, ds7.n0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            ds7.e().n(this, ds7.n0);
        }
        ol.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        ol.A2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        p30 p30Var = this.b;
        if (p30Var != null) {
            p30Var.f();
        }
        if (this.y != 0 && !o0()) {
            ol.e3(new j38(this, (byte) 6), 200L);
        }
        ol.W2(getParentActivity(), this.classGuid);
        if (o0()) {
            ol.u1(this.fragmentView);
            ol.X2(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                uub.l(editTextBoldCursor, 30, wtb.l6, null);
            }
        } catch (Exception e) {
            ue4.g(e, true);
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
        if ((b == 1 && this.E) || ((b == 2 || b == 3) && lka.p == 1)) {
            return true;
        }
        return false;
    }

    public final boolean q0() {
        byte b = this.y;
        if ((b == 1 && !this.E) || ((b == 2 || b == 3) && lka.p == 0)) {
            return true;
        }
        return false;
    }

    public final void r0(ev7 ev7Var, int i) {
        int value = ev7Var.getValue();
        if (value == 0) {
            lka.w = 0;
        } else if (value == 1) {
            lka.w = 60;
        } else if (value == 2) {
            lka.w = 300;
        } else if (value == 3) {
            lka.w = 3600;
        } else if (value == 4) {
            lka.w = 18000;
        }
        this.b.g(i);
        xgc.h(this.currentAccount).u(false);
    }

    public final void s0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = of6.M0(2131751390, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.M0(2131751389, null);
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                alertDialog$Builder.j(of6.M0(2131751388, null), new zp6(this, (byte) 28));
                pdVar.show();
                uub.X((TextView) pdVar.c(-1), wtb.q7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = of6.M0(2131753785, null);
                    pd pdVar2 = alertDialog$Builder2.a;
                    pdVar2.S = M02;
                    ev7 ev7Var = new ev7(getParentActivity(), null);
                    ev7Var.setMinValue(0);
                    ev7Var.setMaxValue(4);
                    int i2 = lka.w;
                    if (i2 == 0) {
                        ev7Var.setValue(0);
                    } else if (i2 == 60) {
                        ev7Var.setValue(1);
                    } else if (i2 == 300) {
                        ev7Var.setValue(2);
                    } else if (i2 == 3600) {
                        ev7Var.setValue(3);
                    } else if (i2 == 18000) {
                        ev7Var.setValue(4);
                    }
                    ev7Var.setFormatter(new qt7((byte) 18));
                    alertDialog$Builder2.n(ev7Var);
                    alertDialog$Builder2.g(of6.M0(2131751311, null), new jf(this, ev7Var, i, (byte) 12));
                    showDialog(pdVar2);
                }
            } else if (i == this.fingerprintRow) {
                lka.B = !lka.B;
                xgc.h(this.currentAccount).u(false);
                ((tqb) view).setChecked(lka.B);
            } else if (i == this.O) {
                lka.y = !lka.y;
                xgc.h(this.currentAccount).u(false);
                ((tqb) view).setChecked(lka.y);
                ds7.e().k(ds7.n0, Boolean.FALSE);
                if (!lka.y) {
                    qj.r0(this, null, of6.M0(2131745559, null), null);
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
                xgc.h(this.currentAccount).u(false);
                ((tqb) view).setChecked(D.V());
            } else if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                sa saVar = new sa((byte) 3, view, U);
                c75 c75Var = D2.c;
                if (c75Var == null) {
                    saVar.a(Boolean.FALSE);
                    return;
                }
                c75.i.execute(new h71(c75Var, c75Var.l(), z2, new wl3(saVar, (byte) 13), (byte) 1));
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
            for (em2 em2Var : this.n.f) {
                em2Var.B(1.0f);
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
        ol.B3(f, view, new j38(this, (byte) 3));
    }

    public final void u0() {
        String obj;
        em2[] em2VarArr;
        em2[] em2VarArr2;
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
                ol.S3(this.r, true);
                for (em2 em2Var : this.n.f) {
                    em2Var.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                t0();
                this.n.removeCallbacks(this.T);
                this.n.post(new j38(this, (byte) 0));
                return;
            }
            boolean isEmpty = lka.q.isEmpty();
            try {
                lka.u = new byte[16];
                Utilities.b.nextBytes(lka.u);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(lka.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(lka.u, 0, bArr, bytes.length + 16, 16);
                lka.q = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                ue4.g(e, true);
            }
            lka.y = true;
            lka.p = this.E ? 1 : 0;
            lka.x();
            this.h.clearFocus();
            ol.u1(this.h);
            for (em2 em2Var2 : this.n.f) {
                em2Var2.clearFocus();
                ol.u1(em2Var2);
            }
            this.w.setEditText(null);
            m0(new k38(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = lka.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), of6.a0("TooManyTries", null, 2131743676, of6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (em2 em2Var3 : this.n.f) {
                    em2Var3.setText("");
                }
                this.h.setText("");
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
            } else if (!lka.g(obj)) {
                lka.r();
                this.h.setText("");
                for (em2 em2Var4 : this.n.f) {
                    em2Var4.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
            } else {
                lka.t = 0;
                lka.x();
                this.h.clearFocus();
                ol.u1(this.h);
                for (em2 em2Var5 : this.n.f) {
                    em2Var5.clearFocus();
                    ol.u1(em2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    m0(new j38(this, (byte) 1));
                } else {
                    m0(new j38(this, (byte) 2));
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
        this.d.setText(of6.M0(2131751772, null));
        this.e.setText(ol.T2(of6.M0(2131747370, null)));
        if (q0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.G = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (em2 em2Var : this.n.f) {
            em2Var.setText("");
        }
        x0();
        this.F = true;
    }

    public final void w0(boolean z, boolean z2) {
        j63 j63Var;
        if (z) {
            ol.u1(this.fragmentView);
            ol.X2(getParentActivity(), this.classGuid);
        } else {
            ol.A2(getParentActivity(), this.classGuid);
        }
        int i = 0;
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            j73 j73Var = this.w;
            if (!z) {
                i = 8;
            }
            j73Var.setVisibility(i);
            j73 j73Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            j73Var2.setAlpha(f);
            j73 j73Var3 = this.w;
            if (!z) {
                f2 = ol.M(230.0f);
            }
            j73Var3.setTranslationY(f2);
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(150L);
        if (z) {
            j63Var = j63.f;
        } else {
            j63Var = fv3.e;
        }
        duration.setInterpolator(j63Var);
        duration.addUpdateListener(new lt7(this, (byte) 3));
        duration.addListener(new zh4((byte) 18, this, z));
        duration.start();
    }

    public final void x0() {
        if (q0()) {
            this.n.f[0].requestFocus();
            if (!o0()) {
                ol.F3(this.n.f[0]);
            }
        } else if (p0()) {
            this.h.requestFocus();
            ol.F3(this.h);
        }
    }

    public final void y0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751663;
        byte b = this.y;
        if (b == 2) {
            charSequence = of6.M0(2131751068, null);
        } else if (b == 3) {
            charSequence = of6.M0(2131742830, null);
        } else if (!this.F) {
            if (!this.E) {
                i = 2131751664;
            } else {
                i = 2131751663;
            }
            charSequence = of6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(of6.M0(2131751068, null), z, false);
        } else if (b == 3) {
            this.e.setText(of6.M0(2131742830, null));
        } else if (!this.F) {
            tsb tsbVar = this.e;
            if (!this.E) {
                i2 = 2131751664;
            }
            tsbVar.a(of6.M0(i2, null), z, false);
        }
        if (q0()) {
            ol.U3(this.n, true, 1.0f, true, z);
            ol.U3(this.f, false, 1.0f, true, z);
        } else if (p0()) {
            ol.U3(this.n, false, 1.0f, true, z);
            ol.U3(this.f, true, 1.0f, true, z);
        }
        if (p0()) {
            k38 k38Var = new k38(this, z, (byte) 1);
            this.U = k38Var;
            ol.e3(k38Var, 3000L);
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
            if (new dk0(new ck0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = ol.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            ue4.g(th, true);
        }
        int i2 = this.Q;
        this.autoLockRow = i2;
        this.Q = i2 + 2;
        this.I = i2 + 1;
        if (getMessagesController().l4.w0.f) {
            int i3 = this.Q;
            this.J = i3;
            this.Q = i3 + 2;
            this.K = i3 + 1;
            if (c75.i(org.telegram.messenger.a.b)) {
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
