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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements as7 {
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
    public final k38 T;
    public l38 U;
    public v96 V;
    public ji4 W;
    public o79 a;
    private int autoLockRow;
    public q30 b;
    public mc9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public usb e;
    public iz7 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public ej6 n;
    public TextView r;
    public ImageView s;
    public k73 w;
    public ss4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new k38(this, (byte) 5);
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
        if (!mka.q.isEmpty()) {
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
        if (i == es7.n0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                z0();
                q30 q30Var = this.b;
                if (q30Var != null) {
                    q30Var.f();
                }
            }
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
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
        arrayList.add(new wub(this.c, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.c, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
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
            ej6 ej6Var = this.n;
            fm2[] fm2VarArr = ej6Var.f;
            if (i < fm2VarArr.length) {
                fm2 fm2Var = fm2VarArr[i];
                fm2Var.postDelayed(new m38(fm2Var, (byte) 0), i * 75);
                i++;
            } else {
                ej6Var.postDelayed(new sp7(this, runnable, (byte) 21), (fm2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean o0() {
        if (q0() && this.y != 0 && !pl.Q1()) {
            Point point = pl.q;
            if (point.x < point.y && !pl.C1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        fm2[] fm2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        w0(o0(), false);
        o79 o79Var = this.a;
        if (o79Var != null) {
            if (!pl.O1()) {
                Point point = pl.q;
                if (point.x < point.y) {
                    i = 0;
                    o79Var.setVisibility(i);
                }
            }
            i = 8;
            o79Var.setVisibility(i);
        }
        ej6 ej6Var = this.n;
        if (ej6Var != null && (fm2VarArr = ej6Var.f) != null) {
            for (fm2 fm2Var : fm2VarArr) {
                fm2Var.setShowSoftInputOnFocusCompat(!o0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        if (this.y == 0) {
            es7.e().b(this, es7.n0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            es7.e().n(this, es7.n0);
        }
        pl.A2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        pl.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        q30 q30Var = this.b;
        if (q30Var != null) {
            q30Var.f();
        }
        if (this.y != 0 && !o0()) {
            pl.f3(new k38(this, (byte) 6), 200L);
        }
        pl.X2(getParentActivity(), this.classGuid);
        if (o0()) {
            pl.v1(this.fragmentView);
            pl.Y2(getParentActivity(), this.classGuid);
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
            ve4.g(e, true);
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
        if ((b == 1 && this.E) || ((b == 2 || b == 3) && mka.p == 1)) {
            return true;
        }
        return false;
    }

    public final boolean q0() {
        byte b = this.y;
        if ((b == 1 && !this.E) || ((b == 2 || b == 3) && mka.p == 0)) {
            return true;
        }
        return false;
    }

    public final void r0(fv7 fv7Var, int i) {
        int value = fv7Var.getValue();
        if (value == 0) {
            mka.w = 0;
        } else if (value == 1) {
            mka.w = 60;
        } else if (value == 2) {
            mka.w = 300;
        } else if (value == 3) {
            mka.w = 3600;
        } else if (value == 4) {
            mka.w = 18000;
        }
        this.b.g(i);
        ygc.h(this.currentAccount).u(false);
    }

    public final void s0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = qf6.M0(2131751390, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131751389, null);
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.j(qf6.M0(2131751388, null), new bq6(this, (byte) 28));
                qdVar.show();
                uub.X((TextView) qdVar.c(-1), wtb.q7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = qf6.M0(2131753785, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.S = M02;
                    fv7 fv7Var = new fv7(getParentActivity(), null);
                    fv7Var.setMinValue(0);
                    fv7Var.setMaxValue(4);
                    int i2 = mka.w;
                    if (i2 == 0) {
                        fv7Var.setValue(0);
                    } else if (i2 == 60) {
                        fv7Var.setValue(1);
                    } else if (i2 == 300) {
                        fv7Var.setValue(2);
                    } else if (i2 == 3600) {
                        fv7Var.setValue(3);
                    } else if (i2 == 18000) {
                        fv7Var.setValue(4);
                    }
                    fv7Var.setFormatter(new rt7((byte) 18));
                    alertDialog$Builder2.n(fv7Var);
                    alertDialog$Builder2.g(qf6.M0(2131751311, null), new kf(this, fv7Var, i, (byte) 12));
                    showDialog(qdVar2);
                }
            } else if (i == this.fingerprintRow) {
                mka.B = !mka.B;
                ygc.h(this.currentAccount).u(false);
                ((uqb) view).setChecked(mka.B);
            } else if (i == this.O) {
                mka.y = !mka.y;
                ygc.h(this.currentAccount).u(false);
                ((uqb) view).setChecked(mka.y);
                es7.e().k(es7.n0, Boolean.FALSE);
                if (!mka.y) {
                    rj.r0(this, null, qf6.M0(2131745557, null), null);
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
                ygc.h(this.currentAccount).u(false);
                ((uqb) view).setChecked(D.V());
            } else if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                sa saVar = new sa((byte) 3, view, U);
                e75 e75Var = D2.c;
                if (e75Var == null) {
                    saVar.a(Boolean.FALSE);
                    return;
                }
                e75.i.execute(new i71(e75Var, e75Var.l(), z2, new xl3(saVar, (byte) 13), (byte) 1));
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
            for (fm2 fm2Var : this.n.f) {
                fm2Var.B(1.0f);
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
        pl.C3(f, view, new k38(this, (byte) 3));
    }

    public final void u0() {
        String obj;
        fm2[] fm2VarArr;
        fm2[] fm2VarArr2;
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
                pl.T3(this.r, true);
                for (fm2 fm2Var : this.n.f) {
                    fm2Var.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                t0();
                this.n.removeCallbacks(this.T);
                this.n.post(new k38(this, (byte) 0));
                return;
            }
            boolean isEmpty = mka.q.isEmpty();
            try {
                mka.u = new byte[16];
                Utilities.b.nextBytes(mka.u);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(mka.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(mka.u, 0, bArr, bytes.length + 16, 16);
                mka.q = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                ve4.g(e, true);
            }
            mka.y = true;
            mka.p = this.E ? 1 : 0;
            mka.x();
            this.h.clearFocus();
            pl.v1(this.h);
            for (fm2 fm2Var2 : this.n.f) {
                fm2Var2.clearFocus();
                pl.v1(fm2Var2);
            }
            this.w.setEditText(null);
            m0(new l38(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = mka.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), qf6.a0("TooManyTries", null, 2131743674, qf6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (fm2 fm2Var3 : this.n.f) {
                    fm2Var3.setText("");
                }
                this.h.setText("");
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
            } else if (!mka.g(obj)) {
                mka.r();
                this.h.setText("");
                for (fm2 fm2Var4 : this.n.f) {
                    fm2Var4.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
            } else {
                mka.t = 0;
                mka.x();
                this.h.clearFocus();
                pl.v1(this.h);
                for (fm2 fm2Var5 : this.n.f) {
                    fm2Var5.clearFocus();
                    pl.v1(fm2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    m0(new k38(this, (byte) 1));
                } else {
                    m0(new k38(this, (byte) 2));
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
        this.d.setText(qf6.M0(2131751772, null));
        this.e.setText(pl.U2(qf6.M0(2131747370, null)));
        if (q0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.G = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (fm2 fm2Var : this.n.f) {
            fm2Var.setText("");
        }
        x0();
        this.F = true;
    }

    public final void w0(boolean z, boolean z2) {
        k63 k63Var;
        if (z) {
            pl.v1(this.fragmentView);
            pl.Y2(getParentActivity(), this.classGuid);
        } else {
            pl.B2(getParentActivity(), this.classGuid);
        }
        int i = 0;
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            k73 k73Var = this.w;
            if (!z) {
                i = 8;
            }
            k73Var.setVisibility(i);
            k73 k73Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            k73Var2.setAlpha(f);
            k73 k73Var3 = this.w;
            if (!z) {
                f2 = pl.M(230.0f);
            }
            k73Var3.setTranslationY(f2);
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(150L);
        if (z) {
            k63Var = k63.f;
        } else {
            k63Var = gv3.e;
        }
        duration.setInterpolator(k63Var);
        duration.addUpdateListener(new mt7(this, (byte) 3));
        duration.addListener(new ai4((byte) 18, this, z));
        duration.start();
    }

    public final void x0() {
        if (q0()) {
            this.n.f[0].requestFocus();
            if (!o0()) {
                pl.G3(this.n.f[0]);
            }
        } else if (p0()) {
            this.h.requestFocus();
            pl.G3(this.h);
        }
    }

    public final void y0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751663;
        byte b = this.y;
        if (b == 2) {
            charSequence = qf6.M0(2131751068, null);
        } else if (b == 3) {
            charSequence = qf6.M0(2131742828, null);
        } else if (!this.F) {
            if (!this.E) {
                i = 2131751664;
            } else {
                i = 2131751663;
            }
            charSequence = qf6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(qf6.M0(2131751068, null), z, false);
        } else if (b == 3) {
            this.e.setText(qf6.M0(2131742828, null));
        } else if (!this.F) {
            usb usbVar = this.e;
            if (!this.E) {
                i2 = 2131751664;
            }
            usbVar.a(qf6.M0(i2, null), z, false);
        }
        if (q0()) {
            pl.V3(this.n, true, 1.0f, true, z);
            pl.V3(this.f, false, 1.0f, true, z);
        } else if (p0()) {
            pl.V3(this.n, false, 1.0f, true, z);
            pl.V3(this.f, true, 1.0f, true, z);
        }
        if (p0()) {
            l38 l38Var = new l38(this, z, (byte) 1);
            this.U = l38Var;
            pl.f3(l38Var, 3000L);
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
            if (new ek0(new dk0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = pl.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            ve4.g(th, true);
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
            if (e75.i(org.telegram.messenger.a.b)) {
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
