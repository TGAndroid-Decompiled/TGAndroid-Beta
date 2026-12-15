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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements qv7 {
    public TL_account.Password E;
    public boolean F;
    public byte[] G;
    public long H;
    public byte[] I;
    public boolean J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public byte Z;
    public mhc a;
    public String a0;
    public gg9 b;
    public nhc b0;
    public hva c;
    public final khc c0;
    private int changePasswordRow;
    public LinearLayout d;
    public jb9 e;
    public TextView f;
    public TextView h;
    public FrameLayout n;
    public EditTextBoldCursor r;
    public de s;
    private int turnPasswordOffRow;
    public c64 w;
    public boolean x;
    public boolean y;

    public TwoStepVerificationActivity() {
        super(null);
        this.F = true;
        this.G = new byte[0];
        this.Y = -1;
        this.c0 = new khc(this, (byte) 0);
    }

    public static boolean c0(TL_account.Password password, boolean z) {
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

    public static void g0(TL_account.Password password) {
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

    public final void A0() {
        v0(true);
        getConnectionsManager().sendRequest(new TL_account.resetPassword(), new jhc(this, (byte) 6));
    }

    public final void B0(TL_account.Password password, byte[] bArr, long j, byte[] bArr2) {
        boolean z;
        this.E = password;
        this.G = bArr;
        this.I = bArr2;
        this.H = j;
        if ((bArr != null && bArr.length > 0) || !password.has_password) {
            z = true;
        } else {
            z = false;
        }
        this.F = z;
    }

    public final void C0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ki6.M0(2131747473, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        showDialog(deVar);
    }

    public final void D0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131742405, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.G(this.Y, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(ki6.M0(2131743491, null), null);
        alertDialog$Builder.g(ki6.M0(2131750548, null), new r75(this, (byte) 1));
        izb.X((TextView) alertDialog$Builder.o().d(-2), gyb.k7, null);
    }

    public final void E0() {
        boolean z;
        TL_account.Password password;
        int i;
        String str;
        int i2;
        int i3;
        int i4 = this.W;
        int i5 = this.P;
        int i6 = this.T;
        int i7 = this.U;
        int i8 = this.V;
        int i9 = this.changePasswordRow;
        int i10 = this.K;
        int i11 = this.M;
        int i12 = this.N;
        this.W = 0;
        this.K = -1;
        this.L = -1;
        this.changePasswordRow = -1;
        this.turnPasswordOffRow = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        boolean z2 = this.x;
        if (!z2 && this.E != null && !this.F) {
            z = true;
        } else {
            z = false;
        }
        int i13 = 2;
        if (z) {
            this.P = 0;
            this.R = 1;
            this.W = 3;
            this.S = 2;
            TL_account.Password password2 = this.E;
            if (password2 != null && password2.pending_reset_date != 0 && getConnectionsManager().getCurrentTime() <= this.E.pending_reset_date) {
                int i14 = this.W;
                int i15 = i14 + 1;
                this.U = i14;
                int i16 = i14 + 2;
                this.W = i16;
                this.V = i15;
                i13 = i16;
            } else {
                int i17 = this.W;
                int i18 = i17 + 1;
                this.W = i18;
                this.T = i17;
                i13 = i18;
            }
        } else if (!z2 && (password = this.E) != null) {
            if (password.has_password) {
                this.changePasswordRow = 0;
                this.W = 2;
                this.turnPasswordOffRow = 1;
                if (password.has_recovery) {
                    i = 3;
                    this.W = 3;
                    this.N = 2;
                } else {
                    i = 3;
                    this.W = 3;
                    this.M = 2;
                }
                i13 = 4;
                this.W = 4;
                this.O = i;
            } else {
                this.K = 0;
                this.W = 2;
                this.L = 1;
            }
        } else {
            i13 = 0;
        }
        mhc mhcVar = this.a;
        if (mhcVar != null) {
            if (i4 == i13 && i5 == this.P && i6 == (i2 = this.T) && i7 == this.U && i8 == (i3 = this.V) && i9 == this.changePasswordRow && i10 == this.K && i11 == this.M && i12 == this.N) {
                if (i3 >= 0) {
                    mhcVar.g(i3);
                } else if (i2 >= 0) {
                    mhcVar.g(i2);
                }
            } else {
                mhcVar.f();
            }
        }
        khc khcVar = this.c0;
        bm.r(khcVar);
        if (this.V >= 0) {
            bm.g3(khcVar, 1000L);
        }
        if (this.fragmentView != null) {
            eva evaVar = this.simpleActionBar;
            if (evaVar != null) {
                if (this.F && this.b0 == null) {
                    str = ki6.M0(2131743489, null);
                } else {
                    str = null;
                }
                evaVar.setTitle(str);
            }
            this.c.c(z, this.fragmentBeginToShow);
            if (!z) {
                this.Q = false;
            } else if (!this.Q) {
                this.Q = true;
                boolean isEmpty = TextUtils.isEmpty(this.E.hint);
                EditTextBoldCursor editTextBoldCursor = this.r;
                if (!isEmpty) {
                    editTextBoldCursor.setHint(this.E.hint);
                } else {
                    editTextBoldCursor.setHint(ki6.M0(2131748444, null));
                }
                bm.g3(new khc(this, (byte) 1), 200L);
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.j7));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
    }

    @Override
    public final android.view.View createView(android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.TwoStepVerificationActivity.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ki6.M0(2131752550, null), new r75(this, (byte) 2));
        alertDialog$Builder.g(ki6.M0(2131752551, null), null);
        String M0 = ki6.M0(2131752546, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131752552, null);
        showDialog(deVar);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == uv7.r0) {
            if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null) {
                this.G = (byte[]) obj;
            }
            t0(null, false, false);
            E0();
        }
    }

    public final void e0() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        byte[] bArr = this.G;
        if (bArr == null || bArr.length == 0) {
            updatepasswordsettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        ilc.h(this.currentAccount).t();
        this.I = null;
        TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
        passwordinputsettings.flags = 3;
        passwordinputsettings.hint = "";
        passwordinputsettings.new_password_hash = new byte[0];
        passwordinputsettings.new_algo = new TLRPC.TL_passwordKdfAlgoUnknown();
        updatepasswordsettings.new_settings.email = "";
        v0(false);
        Utilities.e.b(new cpb(this, updatepasswordsettings, (byte) 23));
    }

    public final TLRPC.TL_inputCheckPasswordSRP f0() {
        TL_account.Password password = this.E;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            return e1a.d(this.G, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        return null;
    }

    @Override
    public final void finishFragment() {
        if (this.Y >= 0) {
            Bundle j = zu2.j("afterSignup", true);
            bq6 bq6Var = new bq6();
            bq6Var.u0(j);
            presentFragment(bq6Var, true);
            return;
        }
        super.finishFragment();
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.w, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b6));
        return arrayList;
    }

    public final void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.E = password;
            g0(password);
            uv7.f(this.currentAccount).k(uv7.s0, this.E);
            e0();
        }
    }

    public final void i0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.E = password;
            g0(password);
            uv7.f(this.currentAccount).k(uv7.s0, this.E);
            e0();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new jhc(this, (byte) 5), 8);
            return;
        }
        u0();
        if (tL_error == null) {
            if (tLObject instanceof TLRPC.TL_boolTrue) {
                this.E = null;
                this.G = new byte[0];
                uv7.f(this.currentAccount).k(uv7.t0, new Object[0]);
                uv7.f(this.currentAccount).k(uv7.s0, new Object[0]);
                finishFragment();
            }
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = ki6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = ki6.G(intValue / 60, "Minutes", new Object[0]);
            }
            C0(ki6.M0(2131689472, null), ki6.a0("FloodWaitTime", null, 2131750640, G));
        } else {
            C0(ki6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void k0(TL_account.updatePasswordSettings updatepasswordsettings) {
        if (updatepasswordsettings.password == null) {
            if (this.E.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new jhc(this, (byte) 3), 8);
                return;
            }
            updatepasswordsettings.password = f0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new jhc(this, (byte) 4), 10);
    }

    public final void l0(int i) {
        if (i == this.T) {
            x0();
        } else if (i == this.U) {
            d0();
        } else if (i != this.K && i != this.changePasswordRow) {
            if (i != this.M && i != this.N) {
                if (i == this.turnPasswordOffRow) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131743498, null);
                    if (this.E.has_secure_values) {
                        StringBuilder m = o40.m(M0, "\n\n");
                        m.append(ki6.M0(2131743499, null));
                        M0 = m.toString();
                    }
                    String M02 = ki6.M0(2131743497, null);
                    String M03 = ki6.M0(2131751394, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    deVar.S = M02;
                    alertDialog$Builder.j(M03, new r75(this, (byte) 3));
                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                    showDialog(deVar);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        izb.X(textView, gyb.k7, null);
                        return;
                    }
                    return;
                }
                return;
            }
            xhc xhcVar = new xhc(this.currentAccount, 3, this.E);
            xhcVar.L.add(this);
            xhcVar.E0(this.G, this.H, this.I, true);
            presentFragment(xhcVar);
        } else {
            xhc xhcVar2 = new xhc(this.currentAccount, 0, this.E);
            xhcVar2.L.add(this);
            xhcVar2.E0(this.G, this.H, this.I, false);
            presentFragment(xhcVar2);
        }
    }

    public final void m0(TLRPC.TL_error tL_error, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        boolean z3;
        if (tL_error == null) {
            this.x = false;
            TL_account.Password password = (TL_account.Password) tLObject;
            this.E = password;
            if (!c0(password, false)) {
                dk.u0(getParentActivity(), ki6.M0(2131743378, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.G;
                if ((bArr != null && bArr.length > 0) || !this.E.has_password) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.F = z3;
            }
            g0(this.E);
            uv7.f(this.currentAccount).k(uv7.s0, this.E);
        }
        if (runnable != null) {
            runnable.run();
        }
        E0();
    }

    public final void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        u0();
        if (tL_error == null) {
            TL_account.Password password = this.E;
            password.email_unconfirmed_pattern = ((TLRPC.TL_auth_passwordRecovery) tLObject).email_pattern;
            lhc lhcVar = new lhc(this, this.currentAccount, password);
            lhcVar.L.add(this);
            lhcVar.E0(this.G, this.H, this.I, false);
            presentFragment(lhcVar);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = ki6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = ki6.G(intValue / 60, "Minutes", new Object[0]);
            }
            C0(ki6.M0(2131689472, null), ki6.a0("FloodWaitTime", null, 2131750640, G));
        } else {
            C0(ki6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void o0(byte[] bArr, boolean z) {
        if (this.b0 == null || !z) {
            u0();
        }
        if (z) {
            this.G = bArr;
            this.F = true;
            if (this.b0 != null) {
                bm.w1(this.r);
                this.b0.h(f0());
                return;
            } else if (!TextUtils.isEmpty(this.E.email_unconfirmed_pattern)) {
                xhc xhcVar = new xhc(this.currentAccount, 5, this.E);
                xhcVar.E0(this.G, this.H, this.I, true);
                presentFragment(xhcVar, true);
                return;
            } else {
                bm.w1(this.r);
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                twoStepVerificationActivity.F = true;
                twoStepVerificationActivity.G = this.G;
                twoStepVerificationActivity.E = this.E;
                twoStepVerificationActivity.I = this.I;
                twoStepVerificationActivity.H = this.H;
                presentFragment(twoStepVerificationActivity, true);
                return;
            }
        }
        dk.u0(getParentActivity(), ki6.M0(2131743378, null), true);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.Y >= 0) {
            if (z) {
                D0();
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
        jb9 jb9Var = this.e;
        if (jb9Var == null) {
            return;
        }
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                jb9Var.setVisibility(i);
            }
        }
        i = 8;
        jb9Var.setVisibility(i);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        y0(null);
        E0();
        uv7.f(this.currentAccount).b(this, uv7.r0);
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        bm.r(this.c0);
        uv7.f(this.currentAccount).n(this, uv7.r0);
        this.y = true;
        de deVar = this.s;
        if (deVar != null) {
            try {
                deVar.dismiss();
            } catch (Exception e) {
                cg4.g(e, true);
            }
            this.s = null;
        }
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            c64 c64Var = this.w;
            if (c64Var != null) {
                c64Var.setProgressBarColor(gyb.v0(null, gyb.b6, false));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            if (this.X) {
                x0();
                this.X = false;
            } else if (this.J) {
                A0();
                this.J = false;
            }
        }
    }

    public final void p0(byte[] bArr, TLObject tLObject, byte[] bArr2) {
        boolean z;
        byte[] s;
        TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) tLObject;
        TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
        if (tL_secureSecretSettings != null) {
            this.I = tL_secureSecretSettings.secure_secret;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
            z = false;
            if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                s = Utilities.m(bArr, ((TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo).salt);
            } else {
                if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                    byte[] bArr3 = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                    s = Utilities.s(bArr3, bArr, bArr3);
                }
                bm.f3(new ky6(this, z, bArr2, (byte) 28));
            }
            this.H = passwordsettings.secure_settings.secure_secret_id;
            byte[] bArr4 = new byte[32];
            System.arraycopy(s, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(s, 32, bArr5, 0, 16);
            byte[] bArr6 = this.I;
            Utilities.b(bArr6, bArr4, bArr5, 0, bArr6.length, 0, 0);
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings2 = passwordsettings.secure_settings;
            if (!u98.T0(tL_secureSecretSettings2.secure_secret, Long.valueOf(tL_secureSecretSettings2.secure_secret_id))) {
                TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
                updatepasswordsettings.password = f0();
                TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
                updatepasswordsettings.new_settings = passwordinputsettings;
                passwordinputsettings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings3 = updatepasswordsettings.new_settings.new_secure_settings;
                tL_secureSecretSettings3.secure_secret = new byte[0];
                tL_secureSecretSettings3.secure_algo = new TLRPC.TL_securePasswordKdfAlgoUnknown();
                TL_account.passwordInputSettings passwordinputsettings2 = updatepasswordsettings.new_settings;
                passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
                passwordinputsettings2.flags |= 4;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new eh2((byte) 0));
                this.I = null;
                this.H = 0L;
            }
        } else {
            this.I = null;
            this.H = 0L;
        }
        z = true;
        bm.f3(new ky6(this, z, bArr2, (byte) 28));
    }

    public final void q0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.E = password;
            g0(password);
            uv7.f(this.currentAccount).k(uv7.s0, this.E);
            z0();
        }
    }

    public final void r0(TLRPC.TL_error tL_error) {
        String G;
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new jhc(this, (byte) 2), 8);
            return;
        }
        u0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            w0(true);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = ki6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = ki6.G(intValue / 60, "Minutes", new Object[0]);
            }
            C0(ki6.M0(2131689472, null), ki6.a0("FloodWaitTime", null, 2131750640, G));
        } else {
            C0(ki6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void s0(byte[] bArr) {
        byte[] bArr2;
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.E.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            bArr2 = e1a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        } else {
            bArr2 = null;
        }
        kw8 kw8Var = new kw8(this, bArr, bArr2, (byte) 29);
        TL_account.Password password = this.E;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_inputCheckPasswordSRP d = e1a.d(bArr2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            getpasswordsettings.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                kw8Var.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, kw8Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        kw8Var.run(null, tL_error2);
    }

    public final void t0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.x = true;
            mhc mhcVar = this.a;
            if (mhcVar != null) {
                mhcVar.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new nfb(this, z2, z, runnable), 10);
    }

    public final void u0() {
        de deVar;
        hva hvaVar = this.c;
        if (hvaVar != null) {
            hvaVar.b(false);
        }
        if (!this.F || (deVar = this.s) == null) {
            return;
        }
        try {
            deVar.dismiss();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        this.s = null;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        if (getParentActivity() != null && !getParentActivity().isFinishing() && this.s == null) {
            if (!this.F) {
                hva hvaVar = this.c;
                if (hvaVar != null) {
                    hvaVar.b(true);
                    return;
                }
                return;
            }
            de deVar = new de(3, null, getParentActivity());
            this.s = deVar;
            deVar.j0 = false;
            if (z) {
                deVar.r(300L);
            } else {
                deVar.show();
            }
        }
    }

    public final void w0(boolean z) {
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
        bm.D3(5.0f, this.n, null);
    }

    public final void x0() {
        TL_account.Password password = this.E;
        if (password.pending_reset_date == 0 && password.has_recovery) {
            v0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new jhc(this, (byte) 1), 10);
        } else if (getParentActivity() != null) {
            if (this.E.pending_reset_date != 0) {
                if (getConnectionsManager().getCurrentTime() > this.E.pending_reset_date) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder.j(ki6.M0(2131745757, null), new r75(this, (byte) 4));
                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                    String M0 = ki6.M0(2131745732, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = ki6.M0(2131745705, null);
                    showDialog(deVar);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        izb.X(textView, gyb.k7, null);
                        return;
                    }
                    return;
                }
                d0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(ki6.M0(2131745757, null), new r75(this, (byte) 5));
            alertDialog$Builder2.g(ki6.M0(2131752564, null), null);
            String M02 = ki6.M0(2131745732, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M02;
            deVar2.U = ki6.M0(2131745711, null);
            showDialog(deVar2);
        }
    }

    public final void y0(Runnable runnable) {
        boolean z;
        byte[] bArr;
        TL_account.Password password = this.E;
        if (password != null && password.current_algo != null && (bArr = this.G) != null && bArr.length > 0) {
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
        t0(runnable, true, z);
    }

    public final void z0() {
        if (!this.F) {
            String obj = this.r.getText().toString();
            if (obj.length() == 0) {
                w0(false);
                return;
            }
            byte[] j1 = bm.j1(obj);
            v0(false);
            Utilities.e.b(new cpb(this, j1, (byte) 25));
        }
    }
}
