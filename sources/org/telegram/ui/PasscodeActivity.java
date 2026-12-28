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
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements uv7 {
    public boolean H;
    public boolean I;
    public String J;
    public boolean K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public r7 U;
    public boolean V;
    public final g78 W;
    public h78 X;
    public tc6 Y;
    public mj4 Z;
    public sa9 a;
    private int autoLockRow;
    public m82 b;
    public kf9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public xhe e;
    public f38 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public zl6 n;
    public TextView r;
    public ImageView s;
    public h73 w;
    public qu4 x;
    public final byte y;

    public PasscodeActivity(int i) {
        super(null);
        this.H = false;
        this.I = false;
        this.W = new g78(this, (byte) 5);
        this.y = i;
    }

    public static int h0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.autoLockRow;
    }

    public static int i0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.changePasscodeRow;
    }

    public static int j0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.disablePasscodeRow;
    }

    public static int k0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.fingerprintRow;
    }

    public static int r0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static int s0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static int t0(PasscodeActivity passcodeActivity) {
        return passcodeActivity.currentAccount;
    }

    public static org.telegram.ui.ActionBar.e v0() {
        if (!fna.q.isEmpty()) {
            return new PasscodeActivity(2);
        }
        return new v8(6);
    }

    public final void A0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ki6.M0(2131751356, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131751355, null);
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.j(ki6.M0(2131751354, null), new e58(this, (byte) 2));
                zeVar.show();
                cke.X((TextView) zeVar.d(-1), aje.k7, null);
            } else if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
            } else if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = ki6.M0(2131753754, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    wy7 wy7Var = new wy7(getParentActivity(), null);
                    wy7Var.setMinValue(0);
                    wy7Var.setMaxValue(4);
                    int i2 = fna.w;
                    if (i2 == 0) {
                        wy7Var.setValue(0);
                    } else if (i2 == 60) {
                        wy7Var.setValue(1);
                    } else if (i2 == 300) {
                        wy7Var.setValue(2);
                    } else if (i2 == 3600) {
                        wy7Var.setValue(3);
                    } else if (i2 == 18000) {
                        wy7Var.setValue(4);
                    }
                    wy7Var.setFormatter(new yl7((byte) 29));
                    alertDialog$Builder2.n(wy7Var);
                    alertDialog$Builder2.g(ki6.M0(2131751277, null), new tg(this, wy7Var, i, (byte) 12));
                    showDialog(zeVar2);
                }
            } else if (i == this.fingerprintRow) {
                fna.B = !fna.B;
                b6f.h(this.currentAccount).u(false);
                ((xfe) view).setChecked(fna.B);
            } else if (i == this.R) {
                fna.y = !fna.y;
                b6f.h(this.currentAccount).u(false);
                ((xfe) view).setChecked(fna.y);
                yv7.e().k(yv7.p0, Boolean.FALSE);
                if (!fna.y) {
                    qk.r0(this, null, ki6.M0(2131745406, null), null);
                }
            } else if (i == this.N) {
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
                b6f.h(this.currentAccount).u(false);
                ((xfe) view).setChecked(F.Y());
            } else if (i == this.O) {
                org.telegram.ui.Wallet.c F2 = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean X = F2.X();
                boolean z2 = !X;
                ta taVar = new ta(view, X, (byte) 3);
                db5 db5Var = F2.c;
                if (db5Var == null) {
                    taVar.a(Boolean.FALSE);
                    return;
                }
                db5.i.execute(new b81(db5Var, db5Var.l(), z2, new en3(taVar, (byte) 14), (byte) 1));
            }
        }
    }

    public final void B0() {
        View view;
        float f;
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (y0()) {
            for (hm2 hm2Var : this.n.f) {
                hm2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        if (y0()) {
            view = this.n;
        } else {
            view = this.f;
        }
        if (y0()) {
            f = 10.0f;
        } else {
            f = 4.0f;
        }
        nm.F3(f, view, new g78(this, (byte) 3));
    }

    public final void C0() {
        String obj;
        hm2[] hm2VarArr;
        hm2[] hm2VarArr2;
        if (x0() && this.h.getText().length() == 0) {
            B0();
            return;
        }
        if (y0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        byte b = this.y;
        if (b == 1) {
            if (!this.J.equals(obj)) {
                nm.W3(this.r, true);
                for (hm2 hm2Var : this.n.f) {
                    hm2Var.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                B0();
                this.n.removeCallbacks(this.W);
                this.n.post(new g78(this, (byte) 0));
                return;
            }
            boolean isEmpty = fna.q.isEmpty();
            try {
                fna.u = new byte[16];
                Utilities.b.nextBytes(fna.u);
                byte[] bytes = this.J.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(fna.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(fna.u, 0, bArr, bytes.length + 16, 16);
                fna.q = Utilities.f(Utilities.o(length, bArr, 0));
            } catch (Exception e) {
                tg4.g(e, true);
            }
            fna.y = true;
            fna.p = this.H ? 1 : 0;
            fna.z();
            this.h.clearFocus();
            nm.x1(this.h);
            for (hm2 hm2Var2 : this.n.f) {
                hm2Var2.clearFocus();
                nm.x1(hm2Var2);
            }
            this.w.setEditText(null);
            u0(new h78(this, isEmpty, (byte) 0));
        } else if (b == 2 || b == 3) {
            long j = fna.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), ki6.a0("TooManyTries", null, 2131743484, ki6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (hm2 hm2Var3 : this.n.f) {
                    hm2Var3.setText("");
                }
                this.h.setText("");
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
            } else if (!fna.g(obj)) {
                fna.r();
                this.h.setText("");
                for (hm2 hm2Var4 : this.n.f) {
                    hm2Var4.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
            } else {
                fna.t = 0;
                fna.z();
                this.h.clearFocus();
                nm.x1(this.h);
                for (hm2 hm2Var5 : this.n.f) {
                    hm2Var5.clearFocus();
                    nm.x1(hm2Var5);
                }
                this.w.setEditText(null);
                if (b == 3) {
                    u0(new g78(this, (byte) 1));
                } else {
                    u0(new g78(this, (byte) 2));
                }
            }
        }
    }

    public final void D0() {
        String obj;
        if ((this.H && this.h.getText().length() == 0) || (!this.H && this.n.getCode().length() != 4)) {
            B0();
            return;
        }
        r7 r7Var = this.U;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        this.d.setText(ki6.M0(2131751738, null));
        this.e.setText(nm.X2(ki6.M0(2131747221, null)));
        if (y0()) {
            obj = this.n.getCode();
        } else {
            obj = this.h.getText().toString();
        }
        this.J = obj;
        this.h.setText("");
        this.h.setInputType(524417);
        for (hm2 hm2Var : this.n.f) {
            hm2Var.setText("");
        }
        F0();
        this.I = true;
    }

    public final void E0(boolean z, boolean z2) {
        h63 h63Var;
        if (z) {
            nm.x1(this.fragmentView);
            nm.b3(getParentActivity(), this.classGuid);
        } else {
            nm.D2(getParentActivity(), this.classGuid);
        }
        int i = 0;
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            h73 h73Var = this.w;
            if (!z) {
                i = 8;
            }
            h73Var.setVisibility(i);
            h73 h73Var2 = this.w;
            if (!z) {
                f = 0.0f;
            }
            h73Var2.setAlpha(f);
            h73 h73Var3 = this.w;
            if (!z) {
                f2 = nm.M(230.0f);
            }
            h73Var3.setTranslationY(f2);
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(150L);
        if (z) {
            h63Var = h63.f;
        } else {
            h63Var = sw3.e;
        }
        duration.setInterpolator(h63Var);
        duration.addUpdateListener(new ja6(this, (byte) 13));
        duration.addListener(new vl4(this, z, (byte) 17));
        duration.start();
    }

    public final void F0() {
        if (y0()) {
            this.n.f[0].requestFocus();
            if (!w0()) {
                nm.J3(this.n.f[0]);
            }
        } else if (x0()) {
            this.h.requestFocus();
            nm.J3(this.h);
        }
    }

    public final void G0() {
        String charSequence;
        int i;
        boolean z;
        int i2 = 2131751629;
        byte b = this.y;
        if (b == 2) {
            charSequence = ki6.M0(2131751034, null);
        } else if (b == 3) {
            charSequence = ki6.M0(2131742637, null);
        } else if (!this.I) {
            if (!this.H) {
                i = 2131751630;
            } else {
                i = 2131751629;
            }
            charSequence = ki6.M0(i, null);
        } else {
            charSequence = this.e.getCurrentView().getText().toString();
        }
        if (!this.e.getCurrentView().getText().equals(charSequence) && !TextUtils.isEmpty(this.e.getCurrentView().getText())) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            this.e.a(ki6.M0(2131751034, null), z, false);
        } else if (b == 3) {
            this.e.setText(ki6.M0(2131742637, null));
        } else if (!this.I) {
            xhe xheVar = this.e;
            if (!this.H) {
                i2 = 2131751630;
            }
            xheVar.a(ki6.M0(i2, null), z, false);
        }
        if (y0()) {
            nm.Y3(this.n, true, 1.0f, true, z);
            nm.Y3(this.f, false, 1.0f, true, z);
        } else if (x0()) {
            nm.Y3(this.n, false, 1.0f, true, z);
            nm.Y3(this.f, true, 1.0f, true, z);
        }
        if (x0()) {
            h78 h78Var = new h78(this, z, (byte) 1);
            this.X = h78Var;
            nm.i3(h78Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        E0(w0(), z);
        F0();
    }

    public final void H0() {
        this.M = -1;
        this.N = -1;
        this.fingerprintRow = -1;
        this.O = -1;
        this.P = -1;
        this.K = true;
        this.T = 3;
        this.changePasscodeRow = 2;
        try {
            if (new dl0(new cl0(org.telegram.messenger.a.b)).a(15) == 0) {
                Typeface typeface = nm.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.T;
                    this.T = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            tg4.g(th, true);
        }
        int i2 = this.T;
        this.autoLockRow = i2;
        this.T = i2 + 2;
        this.L = i2 + 1;
        if (getMessagesController().r4.C0.f) {
            int i3 = this.T;
            this.M = i3;
            this.T = i3 + 2;
            this.N = i3 + 1;
            if (db5.i(org.telegram.messenger.a.b)) {
                int i4 = this.T;
                this.T = i4 + 1;
                this.O = i4;
            }
            int i5 = this.T;
            this.T = i5 + 1;
            this.P = i5;
        }
        int i6 = this.T;
        this.Q = i6;
        this.R = i6 + 1;
        this.S = i6 + 2;
        this.T = i6 + 4;
        this.disablePasscodeRow = i6 + 3;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final android.view.View createView(android.content.Context r33) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PasscodeActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                H0();
                m82 m82Var = this.b;
                if (m82Var != null) {
                    m82Var.f();
                }
            }
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.U6));
        if (this.y != 0) {
            arrayList.add(new eke(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
        }
        arrayList.add(new eke(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A8));
        arrayList.add(new eke(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.y8));
        arrayList.add(new eke(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.z8));
        arrayList.add(new eke(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.x6));
        arrayList.add(new eke(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
        arrayList.add(new eke(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
        arrayList.add(new eke(this.c, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        arrayList.add(new eke(this.c, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.H6));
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

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        hm2[] hm2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        E0(w0(), false);
        sa9 sa9Var = this.a;
        if (sa9Var != null) {
            if (!nm.Q1()) {
                Point point = nm.q;
                if (point.x < point.y) {
                    i = 0;
                    sa9Var.setVisibility(i);
                }
            }
            i = 8;
            sa9Var.setVisibility(i);
        }
        zl6 zl6Var = this.n;
        if (zl6Var != null && (hm2VarArr = zl6Var.f) != null) {
            for (hm2 hm2Var : hm2VarArr) {
                hm2Var.setShowSoftInputOnFocusCompat(!w0());
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        H0();
        if (this.y == 0) {
            yv7.e().b(this, yv7.p0);
            return true;
        }
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            yv7.e().n(this, yv7.p0);
        }
        nm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        nm.D2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.b;
        if (m82Var != null) {
            m82Var.f();
        }
        if (this.y != 0 && !w0()) {
            nm.i3(new g78(this, (byte) 6), 200L);
        }
        nm.a3(getParentActivity(), this.classGuid);
        if (w0()) {
            nm.x1(this.fragmentView);
            nm.b3(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                cke.l(editTextBoldCursor, 30, aje.f6, null);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.y != 0) {
            F0();
        }
    }

    public final void u0(Runnable runnable) {
        if (!y0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            zl6 zl6Var = this.n;
            hm2[] hm2VarArr = zl6Var.f;
            if (i < hm2VarArr.length) {
                hm2 hm2Var = hm2VarArr[i];
                hm2Var.postDelayed(new i78(hm2Var, (byte) 0), i * 75);
                i++;
            } else {
                zl6Var.postDelayed(new wu7(this, runnable, (byte) 16), (hm2VarArr.length * 75) + 350);
                return;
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

    public final boolean w0() {
        if (y0() && this.y != 0 && !nm.S1()) {
            Point point = nm.q;
            if (point.x < point.y && !nm.E1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean x0() {
        byte b = this.y;
        if ((b == 1 && this.H) || ((b == 2 || b == 3) && fna.p == 1)) {
            return true;
        }
        return false;
    }

    public final boolean y0() {
        byte b = this.y;
        if ((b == 1 && !this.H) || ((b == 2 || b == 3) && fna.p == 0)) {
            return true;
        }
        return false;
    }

    public final void z0(wy7 wy7Var, int i) {
        int value = wy7Var.getValue();
        if (value == 0) {
            fna.w = 0;
        } else if (value == 1) {
            fna.w = 60;
        } else if (value == 2) {
            fna.w = 300;
        } else if (value == 3) {
            fna.w = 3600;
        } else if (value == 4) {
            fna.w = 18000;
        }
        this.b.g(i);
        b6f.h(this.currentAccount).u(false);
    }
}
