package org.telegram.ui;

import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_account_getPasswordSettings;
import org.telegram.tlgen.TLMethod_account_resetPassword;
import org.telegram.tlgen.TLMethod_account_updatePasswordSettings;
import org.telegram.tlgen.TLMethod_auth_requestPasswordRecovery;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements r28 {
    public TL_account.Password H;
    public boolean I;
    public byte[] J;
    public long K;
    public byte[] L;
    public boolean M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public zqc a;
    public boolean a0;
    public un9 b;
    public int b0;
    public y3b c;
    public byte c0;
    private int changePasswordRow;
    public LinearLayout d;
    public String d0;
    public yi9 e;
    public arc e0;
    public TextView f;
    public final vqc f0;
    public TextView h;
    public FrameLayout n;
    public EditTextBoldCursor r;
    public ef s;
    private int turnPasswordOffRow;
    public aa4 w;
    public boolean x;
    public boolean y;

    public TwoStepVerificationActivity() {
        super(null);
        this.I = true;
        this.J = new byte[0];
        this.b0 = -1;
        this.f0 = new vqc(this, (byte) 0);
    }

    public static boolean i0(TL_account.Password password, boolean z) {
        if (z) {
            if (!(password.current_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown)) {
                return true;
            }
            return false;
        } else if (!(password.new_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown) && !(password.current_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown) && !(password.new_secure_algo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown)) {
            return true;
        } else {
            return false;
        }
    }

    public static void m0(TL_account.Password password) {
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.new_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow tL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow = (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo;
            byte[] bArr = new byte[tL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow.salt1.length + 32];
            Utilities.b.nextBytes(bArr);
            byte[] bArr2 = tL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow.salt1;
            System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
            tL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow.salt1 = bArr;
        }
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password.new_secure_algo;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] bArr3 = new byte[tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt.length + 32];
            Utilities.b.nextBytes(bArr3);
            byte[] bArr4 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
            System.arraycopy(bArr4, 0, bArr3, 0, bArr4.length);
            tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt = bArr3;
        }
    }

    public final void A0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.x = true;
            zqc zqcVar = this.a;
            if (zqcVar != null) {
                zqcVar.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new cob(this, z2, z, runnable), 10);
    }

    public final void B0() {
        ef efVar;
        y3b y3bVar = this.c;
        if (y3bVar != null) {
            y3bVar.b(false);
        }
        if (!this.I || (efVar = this.s) == null) {
            return;
        }
        try {
            efVar.dismiss();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        this.s = null;
    }

    public final void C0(boolean z) {
        if (getParentActivity() != null && !getParentActivity().isFinishing() && this.s == null) {
            if (!this.I) {
                y3b y3bVar = this.c;
                if (y3bVar != null) {
                    y3bVar.b(true);
                    return;
                }
                return;
            }
            ef efVar = new ef(3, null, getParentActivity());
            this.s = efVar;
            efVar.m0 = false;
            if (z) {
                efVar.r(300L);
            } else {
                efVar.show();
            }
        }
    }

    public final void D0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.r.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            this.r.setText("");
        }
        cn.E3(5.0f, this.n, null);
    }

    public final void E0() {
        TL_account.Password password = this.H;
        if (password.pending_reset_date == 0 && password.has_recovery) {
            C0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_auth_requestPasswordRecovery(), new uqc(this, (byte) 1), 10);
        } else if (getParentActivity() != null) {
            if (this.H.pending_reset_date != 0) {
                if (getConnectionsManager().getCurrentTime() > this.H.pending_reset_date) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder.j(uo6.M0(2131745679, null), new md5(this, (byte) 4));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    String M0 = uo6.M0(2131745654, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131745627, null);
                    showDialog(efVar);
                    TextView textView = (TextView) efVar.d(-1);
                    if (textView != null) {
                        f8c.X(textView, d7c.k7, null);
                        return;
                    }
                    return;
                }
                j0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(uo6.M0(2131745679, null), new md5(this, (byte) 5));
            alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
            String M02 = uo6.M0(2131745654, null);
            ef efVar2 = alertDialog$Builder2.a;
            efVar2.V = M02;
            efVar2.X = uo6.M0(2131745633, null);
            showDialog(efVar2);
        }
    }

    public final void F0(Runnable runnable) {
        boolean z;
        byte[] bArr;
        TL_account.Password password = this.H;
        if (password != null && password.current_algo != null && (bArr = this.J) != null && bArr.length > 0) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (password != null) {
            z = true;
        } else {
            z = false;
        }
        A0(runnable, true, z);
    }

    public final void G0() {
        if (!this.I) {
            String obj = this.r.getText().toString();
            if (obj.length() == 0) {
                D0(false);
                return;
            }
            byte[] k1 = cn.k1(obj);
            C0(false);
            Utilities.e.b(new wbc(this, k1, (byte) 17));
        }
    }

    public final void H0() {
        C0(true);
        getConnectionsManager().sendRequest(new TLMethod_account_resetPassword(), new uqc(this, (byte) 6));
    }

    public final void I0(TL_account.Password password, byte[] bArr, long j, byte[] bArr2) {
        boolean z;
        this.H = password;
        this.J = bArr;
        this.L = bArr2;
        this.K = j;
        if ((bArr != null && bArr.length > 0) || !password.has_password) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
    }

    public final void J0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = str2;
        showDialog(efVar);
    }

    public final void K0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(2131742294, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.G(this.b0, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(uo6.M0(2131743382, null), null);
        alertDialog$Builder.g(uo6.M0(2131750512, null), new md5(this, (byte) 1));
        f8c.X((TextView) alertDialog$Builder.o().d(-2), d7c.k7, null);
    }

    public final void L0() {
        boolean z;
        TL_account.Password password;
        int i;
        String str;
        int i2;
        int i3;
        int i4 = this.Z;
        int i5 = this.S;
        int i6 = this.W;
        int i7 = this.X;
        int i8 = this.Y;
        int i9 = this.changePasswordRow;
        int i10 = this.N;
        int i11 = this.P;
        int i12 = this.Q;
        this.Z = 0;
        this.N = -1;
        this.O = -1;
        this.changePasswordRow = -1;
        this.turnPasswordOffRow = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.X = -1;
        this.Y = -1;
        boolean z2 = this.x;
        if (!z2 && this.H != null && !this.I) {
            z = true;
        } else {
            z = false;
        }
        int i13 = 2;
        if (z) {
            this.S = 0;
            this.U = 1;
            this.Z = 3;
            this.V = 2;
            TL_account.Password password2 = this.H;
            if (password2 != null && password2.pending_reset_date != 0 && getConnectionsManager().getCurrentTime() <= this.H.pending_reset_date) {
                int i14 = this.Z;
                int i15 = i14 + 1;
                this.X = i14;
                int i16 = i14 + 2;
                this.Z = i16;
                this.Y = i15;
                i13 = i16;
            } else {
                int i17 = this.Z;
                int i18 = i17 + 1;
                this.Z = i18;
                this.W = i17;
                i13 = i18;
            }
        } else if (!z2 && (password = this.H) != null) {
            if (password.has_password) {
                this.changePasswordRow = 0;
                this.Z = 2;
                this.turnPasswordOffRow = 1;
                if (password.has_recovery) {
                    i = 3;
                    this.Z = 3;
                    this.Q = 2;
                } else {
                    i = 3;
                    this.Z = 3;
                    this.P = 2;
                }
                i13 = 4;
                this.Z = 4;
                this.R = i;
            } else {
                this.N = 0;
                this.Z = 2;
                this.O = 1;
            }
        } else {
            i13 = 0;
        }
        zqc zqcVar = this.a;
        if (zqcVar != null) {
            if (i4 == i13 && i5 == this.S && i6 == (i2 = this.W) && i7 == this.X && i8 == (i3 = this.Y) && i9 == this.changePasswordRow && i10 == this.N && i11 == this.P && i12 == this.Q) {
                if (i3 >= 0) {
                    zqcVar.g(i3);
                } else if (i2 >= 0) {
                    zqcVar.g(i2);
                }
            } else {
                zqcVar.f();
            }
        }
        vqc vqcVar = this.f0;
        cn.r(vqcVar);
        if (this.Y >= 0) {
            cn.h3(vqcVar, 1000L);
        }
        if (this.fragmentView != null) {
            v3b v3bVar = this.simpleActionBar;
            if (v3bVar != null) {
                if (this.I && this.e0 == null) {
                    str = uo6.M0(2131743380, null);
                } else {
                    str = null;
                }
                v3bVar.setTitle(str);
            }
            this.c.c(z, this.fragmentBeginToShow);
            if (!z) {
                this.T = false;
            } else if (!this.T) {
                this.T = true;
                boolean isEmpty = TextUtils.isEmpty(this.H.hint);
                EditTextBoldCursor editTextBoldCursor = this.r;
                if (!isEmpty) {
                    editTextBoldCursor.setHint(this.H.hint);
                } else {
                    editTextBoldCursor.setHint(uo6.M0(2131748365, null));
                }
                cn.h3(new vqc(this, (byte) 1), 200L);
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.j7));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final android.view.View createView(android.content.Context r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.TwoStepVerificationActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == v28.r0) {
            if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null) {
                this.J = (byte[]) obj;
            }
            A0(null, false, false);
            L0();
        }
    }

    @Override
    public final void finishFragment() {
        if (this.b0 >= 0) {
            Bundle m = yw2.m("afterSignup", true);
            pw6 pw6Var = new pw6();
            pw6Var.B0(m);
            presentFragment(pw6Var, true);
            return;
        }
        super.finishFragment();
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.w, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(uo6.M0(2131752518, null), new md5(this, (byte) 2));
        alertDialog$Builder.g(uo6.M0(2131752519, null), null);
        String M0 = uo6.M0(2131752514, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131752520, null);
        showDialog(efVar);
    }

    public final void k0() {
        TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings = new TLMethod_account_updatePasswordSettings();
        byte[] bArr = this.J;
        if (bArr == null || bArr.length == 0) {
            tLMethod_account_updatePasswordSettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
        }
        tLMethod_account_updatePasswordSettings.new_settings = new TL_account.passwordInputSettings();
        yuc.h(this.currentAccount).t();
        this.L = null;
        TL_account.passwordInputSettings passwordinputsettings = tLMethod_account_updatePasswordSettings.new_settings;
        passwordinputsettings.flags = 3;
        passwordinputsettings.hint = "";
        passwordinputsettings.new_password_hash = new byte[0];
        passwordinputsettings.new_algo = new TLRPC.TL_passwordKdfAlgoUnknown();
        tLMethod_account_updatePasswordSettings.new_settings.email = "";
        C0(false);
        Utilities.e.b(new wbc(this, tLMethod_account_updatePasswordSettings, (byte) 15));
    }

    public final TLRPC.TL_inputCheckPasswordSRP l0() {
        TL_account.Password password = this.H;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            return e9a.d(this.J, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        return null;
    }

    public final void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.H = password;
            m0(password);
            v28.f(this.currentAccount).k(v28.s0, this.H);
            k0();
        }
    }

    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.H = password;
            m0(password);
            v28.f(this.currentAccount).k(v28.s0, this.H);
            k0();
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.b0 >= 0) {
            if (z) {
                K0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        yi9 yi9Var = this.e;
        if (yi9Var == null) {
            return;
        }
        if (!cn.Q1()) {
            Point point = cn.q;
            if (point.x <= point.y || cn.S1()) {
                i = 0;
                yi9Var.setVisibility(i);
            }
        }
        i = 8;
        yi9Var.setVisibility(i);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        F0(null);
        L0();
        v28.f(this.currentAccount).b(this, v28.r0);
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        cn.r(this.f0);
        v28.f(this.currentAccount).n(this, v28.r0);
        this.y = true;
        ef efVar = this.s;
        if (efVar != null) {
            try {
                efVar.dismiss();
            } catch (Exception e) {
                rk4.g(e, true);
            }
            this.s = null;
        }
        cn.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        cn.Z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            aa4 aa4Var = this.w;
            if (aa4Var != null) {
                aa4Var.setProgressBarColor(d7c.v0(null, d7c.b6, false));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            if (this.a0) {
                E0();
                this.a0 = false;
            } else if (this.M) {
                H0();
                this.M = false;
            }
        }
    }

    public final void p0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new uqc(this, (byte) 5), 8);
            return;
        }
        B0();
        if (tL_error == null) {
            if (tLObject instanceof TLRPC.TL_boolTrue) {
                this.H = null;
                this.J = new byte[0];
                v28.f(this.currentAccount).k(v28.t0, new Object[0]);
                v28.f(this.currentAccount).k(v28.s0, new Object[0]);
                finishFragment();
            }
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = uo6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = uo6.G(intValue / 60, "Minutes", new Object[0]);
            }
            J0(uo6.M0(2131689472, null), uo6.a0("FloodWaitTime", null, 2131750604, G));
        } else {
            J0(uo6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void q0(TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings) {
        if (tLMethod_account_updatePasswordSettings.password == null) {
            if (this.H.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new uqc(this, (byte) 3), 8);
                return;
            }
            tLMethod_account_updatePasswordSettings.password = l0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updatePasswordSettings, new uqc(this, (byte) 4), 10);
    }

    public final void r0(int i) {
        if (i == this.W) {
            E0();
        } else if (i == this.X) {
            j0();
        } else if (i != this.N && i != this.changePasswordRow) {
            if (i != this.P && i != this.Q) {
                if (i == this.turnPasswordOffRow) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = uo6.M0(2131743389, null);
                    if (this.H.has_secure_values) {
                        StringBuilder l = y50.l(M0, "\n\n");
                        l.append(uo6.M0(2131743390, null));
                        M0 = l.toString();
                    }
                    String M02 = uo6.M0(2131743388, null);
                    String M03 = uo6.M0(2131751358, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.X = M0;
                    efVar.V = M02;
                    alertDialog$Builder.j(M03, new md5(this, (byte) 3));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    showDialog(efVar);
                    TextView textView = (TextView) efVar.d(-1);
                    if (textView != null) {
                        f8c.X(textView, d7c.k7, null);
                        return;
                    }
                    return;
                }
                return;
            }
            lrc lrcVar = new lrc(this.currentAccount, 3, this.H);
            lrcVar.O.add(this);
            lrcVar.L0(this.J, this.K, this.L, true);
            presentFragment(lrcVar);
        } else {
            lrc lrcVar2 = new lrc(this.currentAccount, 0, this.H);
            lrcVar2.O.add(this);
            lrcVar2.L0(this.J, this.K, this.L, false);
            presentFragment(lrcVar2);
        }
    }

    public final void s0(TLRPC.TL_error tL_error, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        boolean z3;
        if (tL_error == null) {
            this.x = false;
            TL_account.Password password = (TL_account.Password) tLObject;
            this.H = password;
            if (!i0(password, false)) {
                el.u0(getParentActivity(), uo6.M0(2131743269, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.J;
                if ((bArr != null && bArr.length > 0) || !this.H.has_password) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.I = z3;
            }
            m0(this.H);
            v28.f(this.currentAccount).k(v28.s0, this.H);
        }
        if (runnable != null) {
            runnable.run();
        }
        L0();
    }

    public final void t0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        B0();
        if (tL_error == null) {
            TL_account.Password password = this.H;
            password.email_unconfirmed_pattern = ((TLRPC.TL_auth_passwordRecovery) tLObject).email_pattern;
            yqc yqcVar = new yqc(this, this.currentAccount, password);
            yqcVar.O.add(this);
            yqcVar.L0(this.J, this.K, this.L, false);
            presentFragment(yqcVar);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = uo6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = uo6.G(intValue / 60, "Minutes", new Object[0]);
            }
            J0(uo6.M0(2131689472, null), uo6.a0("FloodWaitTime", null, 2131750604, G));
        } else {
            J0(uo6.M0(2131689472, null), tL_error.text);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(byte[] bArr, boolean z) {
        if (this.e0 == null || !z) {
            B0();
        }
        if (z) {
            this.J = bArr;
            this.I = true;
            if (this.e0 != null) {
                cn.x1(this.r);
                this.e0.h(l0());
                return;
            } else if (!TextUtils.isEmpty(this.H.email_unconfirmed_pattern)) {
                lrc lrcVar = new lrc(this.currentAccount, 5, this.H);
                lrcVar.L0(this.J, this.K, this.L, true);
                presentFragment(lrcVar, true);
                return;
            } else {
                cn.x1(this.r);
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                twoStepVerificationActivity.I = true;
                twoStepVerificationActivity.J = this.J;
                twoStepVerificationActivity.H = this.H;
                twoStepVerificationActivity.L = this.L;
                twoStepVerificationActivity.K = this.K;
                presentFragment(twoStepVerificationActivity, true);
                return;
            }
        }
        el.u0(getParentActivity(), uo6.M0(2131743269, null), true);
    }

    public final void w0(byte[] bArr, TLObject tLObject, byte[] bArr2) {
        boolean z;
        byte[] s;
        TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) tLObject;
        TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
        if (tL_secureSecretSettings != null) {
            this.L = tL_secureSecretSettings.secure_secret;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
            if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                s = Utilities.m(bArr, ((TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo).salt);
            } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                byte[] bArr3 = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                s = Utilities.s(bArr3, bArr, bArr3);
            } else {
                z = false;
                cn.g3(new wqc(this, z, bArr2, (byte) 0));
            }
            this.K = passwordsettings.secure_settings.secure_secret_id;
            byte[] bArr4 = new byte[32];
            System.arraycopy(s, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(s, 32, bArr5, 0, 16);
            byte[] bArr6 = this.L;
            Utilities.b(bArr6, bArr4, bArr5, 0, bArr6.length, 0, 0);
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings2 = passwordsettings.secure_settings;
            if (!wg8.a1(tL_secureSecretSettings2.secure_secret, Long.valueOf(tL_secureSecretSettings2.secure_secret_id))) {
                TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings = new TLMethod_account_updatePasswordSettings();
                tLMethod_account_updatePasswordSettings.password = l0();
                TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
                tLMethod_account_updatePasswordSettings.new_settings = passwordinputsettings;
                passwordinputsettings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings3 = tLMethod_account_updatePasswordSettings.new_settings.new_secure_settings;
                tL_secureSecretSettings3.secure_secret = new byte[0];
                tL_secureSecretSettings3.secure_algo = new TLRPC.TL_securePasswordKdfAlgoUnknown();
                TL_account.passwordInputSettings passwordinputsettings2 = tLMethod_account_updatePasswordSettings.new_settings;
                passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
                passwordinputsettings2.flags |= 4;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updatePasswordSettings, new jj2((byte) 0));
                this.L = null;
                this.K = 0L;
            }
        } else {
            this.L = null;
            this.K = 0L;
        }
        z = true;
        cn.g3(new wqc(this, z, bArr2, (byte) 0));
    }

    public final void x0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.H = password;
            m0(password);
            v28.f(this.currentAccount).k(v28.s0, this.H);
            G0();
        }
    }

    public final void y0(TLRPC.TL_error tL_error) {
        String G;
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new uqc(this, (byte) 2), 8);
            return;
        }
        B0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            D0(true);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = uo6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = uo6.G(intValue / 60, "Minutes", new Object[0]);
            }
            J0(uo6.M0(2131689472, null), uo6.a0("FloodWaitTime", null, 2131750604, G));
        } else {
            J0(uo6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void z0(byte[] bArr) {
        byte[] bArr2;
        TLMethod_account_getPasswordSettings tLMethod_account_getPasswordSettings = new TLMethod_account_getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.H.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            bArr2 = e9a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        } else {
            bArr2 = null;
        }
        q39 q39Var = new q39(this, bArr, bArr2, (byte) 29);
        TL_account.Password password = this.H;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_inputCheckPasswordSRP d = e9a.d(bArr2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            tLMethod_account_getPasswordSettings.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                q39Var.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_getPasswordSettings, q39Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        q39Var.run(null, tL_error2);
    }
}
