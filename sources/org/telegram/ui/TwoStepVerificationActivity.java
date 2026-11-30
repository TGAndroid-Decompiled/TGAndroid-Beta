package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ScrollView;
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
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements ap7 {
    public ScrollView E;
    public wq4 F;
    public n5c G;
    public boolean H;
    public boolean I;
    public TL_account.Password J;
    public boolean K;
    public byte[] L;
    public long M;
    public byte[] N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final k9c W;
    public boolean X;
    public int Y;
    public p9c Z;
    public r9c a;
    public byte a0;
    public l99 b;
    public String b0;
    public m49 c;
    public s9c c0;
    private int changePasswordRow;
    public TextView d;
    public final k9c d0;
    public TextView e;
    public TextView f;
    public TextView h;
    public qoa n;
    public TextView r;
    public EditTextBoldCursor s;
    private int turnPasswordOffRow;
    public hw7 w;
    public hd x;
    public k34 y;

    public TwoStepVerificationActivity() {
        super(null);
        this.K = true;
        this.L = new byte[0];
        this.W = new k9c(this, (byte) 2);
        this.Y = -1;
        this.d0 = new k9c(this, (byte) 3);
    }

    public static boolean Z(TL_account.Password password, boolean z) {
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

    public static void d0(TL_account.Password password) {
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

    public final void A0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = str2;
        showDialog(hdVar);
    }

    public final void B0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = sc6.M0(2131742571, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.G(this.Y, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(sc6.M0(2131743580, null), null);
        alertDialog$Builder.g(sc6.M0(2131750546, null), new q25(this, (byte) 1));
        nrb.X((TextView) alertDialog$Builder.o().c(-2), pqb.q7, null);
    }

    public final void C0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.TwoStepVerificationActivity.C0():void");
    }

    public final void D0() {
        TL_account.Password password;
        StringBuilder sb = new StringBuilder();
        sb.append(this.P);
        sb.append(this.Q);
        sb.append(this.changePasswordRow);
        sb.append(this.turnPasswordOffRow);
        sb.append(this.R);
        sb.append(this.S);
        sb.append(this.T);
        sb.append(this.U);
        this.U = 0;
        this.P = -1;
        this.Q = -1;
        this.changePasswordRow = -1;
        this.turnPasswordOffRow = -1;
        this.R = -1;
        this.S = -1;
        this.T = -1;
        if (!this.H && (password = this.J) != null && this.K) {
            if (password.has_password) {
                this.changePasswordRow = 0;
                this.U = 2;
                this.turnPasswordOffRow = 1;
                if (password.has_recovery) {
                    this.U = 3;
                    this.S = 2;
                } else {
                    this.U = 3;
                    this.R = 2;
                }
                this.U = 4;
                this.T = 3;
            } else {
                this.P = 0;
                this.U = 2;
                this.Q = 1;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.P);
        sb2.append(this.Q);
        sb2.append(this.changePasswordRow);
        sb2.append(this.turnPasswordOffRow);
        sb2.append(this.R);
        sb2.append(this.S);
        sb2.append(this.T);
        sb2.append(this.U);
        if (this.a != null && !sb.toString().equals(sb2.toString())) {
            this.a.f();
        }
        if (this.fragmentView != null) {
            if (!this.H && !this.K) {
                l99 l99Var = this.b;
                if (l99Var != null) {
                    l99Var.setEmptyView(null);
                    this.b.setVisibility(4);
                    this.E.setVisibility(0);
                    this.y.setVisibility(4);
                }
                if (this.s != null) {
                    this.F.e(true, false);
                    this.s.setVisibility(0);
                    View view = this.fragmentView;
                    int i = pqb.d6;
                    nrb.h(i, null, view);
                    this.fragmentView.setTag(Integer.valueOf(i));
                    this.d.setVisibility(0);
                    this.n.setVisibility(0);
                    C0();
                    this.f.setVisibility(8);
                    boolean isEmpty = TextUtils.isEmpty(this.J.hint);
                    EditTextBoldCursor editTextBoldCursor = this.s;
                    if (!isEmpty) {
                        editTextBoldCursor.setHint(this.J.hint);
                    } else {
                        editTextBoldCursor.setHint((CharSequence) null);
                    }
                    gl.e3(new k9c(this, (byte) 0), 200L);
                    return;
                }
                return;
            }
            l99 l99Var2 = this.b;
            if (l99Var2 != null) {
                l99Var2.setVisibility(0);
                this.E.setVisibility(4);
                this.b.setEmptyView(this.y);
            }
            if (this.s != null) {
                this.F.e(false, false);
                this.s.setVisibility(4);
                this.d.setVisibility(4);
                this.f.setVisibility(8);
                this.n.setVisibility(4);
                C0();
            }
            View view2 = this.fragmentView;
            int i2 = pqb.a7;
            nrb.h(i2, null, view2);
            this.fragmentView.setTag(Integer.valueOf(i2));
        }
    }

    public final void a0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(sc6.M0(2131752548, null), new q25(this, (byte) 2));
        alertDialog$Builder.g(sc6.M0(2131752549, null), null);
        String M0 = sc6.M0(2131752544, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131752550, null);
        showDialog(hdVar);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.p7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    public final void b0() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        byte[] bArr = this.L;
        if (bArr == null || bArr.length == 0) {
            updatepasswordsettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        pdc.h(this.currentAccount).t();
        this.N = null;
        TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
        passwordinputsettings.flags = 3;
        passwordinputsettings.hint = "";
        passwordinputsettings.new_password_hash = new byte[0];
        passwordinputsettings.new_algo = new TLRPC.TL_passwordKdfAlgoUnknown();
        updatepasswordsettings.new_settings.email = "";
        s0(false);
        Utilities.e.c(new n9c(this, updatepasswordsettings, (byte) 1));
    }

    public final TLRPC.TL_inputCheckPasswordSRP c0() {
        TL_account.Password password = this.J;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            return nu9.d(this.L, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        return null;
    }

    @Override
    public final android.view.View createView(android.content.Context r33) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.TwoStepVerificationActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == ep7.p0) {
            if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null) {
                this.L = (byte[]) obj;
            }
            q0(null, false, false);
            D0();
        }
    }

    public final void e0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            d0(password);
            ep7.f(this.currentAccount).k(ep7.q0, this.J);
            b0();
        }
    }

    public final void f0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            d0(password);
            ep7.f(this.currentAccount).k(ep7.q0, this.J);
            b0();
        }
    }

    @Override
    public final void finishFragment() {
        if (this.Y >= 0) {
            Bundle l = ks2.l("afterSignup", true);
            kk6 kk6Var = new kk6();
            kk6Var.r0(l);
            presentFragment(kk6Var, true);
            return;
        }
        super.finishFragment();
    }

    public final void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new j9c(this, (byte) 6), 8);
            return;
        }
        r0();
        if (tL_error == null) {
            if (tLObject instanceof TLRPC.TL_boolTrue) {
                this.J = null;
                this.L = new byte[0];
                ep7.f(this.currentAccount).k(ep7.r0, new Object[0]);
                ep7.f(this.currentAccount).k(ep7.q0, new Object[0]);
                finishFragment();
            }
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = sc6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = sc6.G(intValue / 60, "Minutes", new Object[0]);
            }
            A0(sc6.M0(2131689472, null), sc6.a0("FloodWaitTime", null, 2131750638, G));
        } else {
            A0(sc6.M0(2131689472, null), tL_error.text);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.y, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h6));
        arrayList.add(new prb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.D6));
        arrayList.add(new prb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.k6));
        arrayList.add(new prb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l6));
        return arrayList;
    }

    public final void h0(TL_account.updatePasswordSettings updatepasswordsettings) {
        if (updatepasswordsettings.password == null) {
            if (this.J.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new j9c(this, (byte) 3), 8);
                return;
            }
            updatepasswordsettings.password = c0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new j9c(this, (byte) 4), 10);
    }

    public final void i0(int i) {
        if (i != this.P && i != this.changePasswordRow) {
            if (i != this.R && i != this.S) {
                if (i == this.turnPasswordOffRow) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = sc6.M0(2131743587, null);
                    if (this.J.has_secure_values) {
                        StringBuilder l = b00.l(M0, "\n\n");
                        l.append(sc6.M0(2131743588, null));
                        M0 = l.toString();
                    }
                    String M02 = sc6.M0(2131743586, null);
                    String M03 = sc6.M0(2131751392, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.U = M0;
                    hdVar.S = M02;
                    alertDialog$Builder.j(M03, new q25(this, (byte) 3));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    showDialog(hdVar);
                    TextView textView = (TextView) hdVar.c(-1);
                    if (textView != null) {
                        nrb.X(textView, pqb.q7, null);
                        return;
                    }
                    return;
                }
                return;
            }
            gac gacVar = new gac(this.currentAccount, 3, this.J);
            gacVar.K.add(this);
            gacVar.H0(this.L, this.M, this.N, true);
            presentFragment(gacVar);
            return;
        }
        gac gacVar2 = new gac(this.currentAccount, 0, this.J);
        gacVar2.K.add(this);
        gacVar2.H0(this.L, this.M, this.N, false);
        presentFragment(gacVar2);
    }

    @Override
    public final boolean isLightStatusBar() {
        if (en2.h(pqb.w0(null, pqb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0(TLRPC.TL_error tL_error, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        boolean z3;
        if (tL_error == null) {
            this.H = false;
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            if (!Z(password, false)) {
                ij.u0(getParentActivity(), sc6.M0(2131743467, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.L;
                if ((bArr != null && bArr.length > 0) || !this.J.has_password) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.K = z3;
            }
            d0(this.J);
            ep7.f(this.currentAccount).k(ep7.q0, this.J);
        }
        if (runnable != null) {
            runnable.run();
        }
        D0();
    }

    public final void k0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        r0();
        if (tL_error == null) {
            TL_account.Password password = this.J;
            password.email_unconfirmed_pattern = ((TLRPC.TL_auth_passwordRecovery) tLObject).email_pattern;
            q9c q9cVar = new q9c(this, this.currentAccount, password);
            q9cVar.K.add(this);
            q9cVar.H0(this.L, this.M, this.N, false);
            presentFragment(q9cVar);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = sc6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = sc6.G(intValue / 60, "Minutes", new Object[0]);
            }
            A0(sc6.M0(2131689472, null), sc6.a0("FloodWaitTime", null, 2131750638, G));
        } else {
            A0(sc6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void l0(byte[] bArr, boolean z) {
        if (this.c0 == null || !z) {
            r0();
        }
        if (z) {
            this.L = bArr;
            this.K = true;
            if (this.c0 != null) {
                gl.u1(this.s);
                this.c0.h(c0());
                return;
            } else if (!TextUtils.isEmpty(this.J.email_unconfirmed_pattern)) {
                gac gacVar = new gac(this.currentAccount, 5, this.J);
                gacVar.H0(this.L, this.M, this.N, true);
                presentFragment(gacVar, true);
                return;
            } else {
                gl.u1(this.s);
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                twoStepVerificationActivity.K = true;
                twoStepVerificationActivity.L = this.L;
                twoStepVerificationActivity.J = this.J;
                twoStepVerificationActivity.N = this.N;
                twoStepVerificationActivity.M = this.M;
                presentFragment(twoStepVerificationActivity, true);
                return;
            }
        }
        ij.u0(getParentActivity(), sc6.M0(2131743467, null), true);
    }

    public final void m0(byte[] bArr, TLObject tLObject, byte[] bArr2) {
        boolean z;
        byte[] s;
        TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) tLObject;
        TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
        if (tL_secureSecretSettings != null) {
            this.N = tL_secureSecretSettings.secure_secret;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
            z = false;
            if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                s = Utilities.m(bArr, ((TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo).salt);
            } else {
                if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                    byte[] bArr3 = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                    s = Utilities.s(bArr3, bArr, bArr3);
                }
                gl.d3(new zs6(this, z, bArr2, (byte) 26));
            }
            this.M = passwordsettings.secure_settings.secure_secret_id;
            byte[] bArr4 = new byte[32];
            System.arraycopy(s, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(s, 32, bArr5, 0, 16);
            byte[] bArr6 = this.N;
            Utilities.b(bArr6, bArr4, bArr5, 0, bArr6.length, 0, 0);
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings2 = passwordsettings.secure_settings;
            if (!z28.R0(tL_secureSecretSettings2.secure_secret, Long.valueOf(tL_secureSecretSettings2.secure_secret_id))) {
                TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
                updatepasswordsettings.password = c0();
                TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
                updatepasswordsettings.new_settings = passwordinputsettings;
                passwordinputsettings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings3 = updatepasswordsettings.new_settings.new_secure_settings;
                tL_secureSecretSettings3.secure_secret = new byte[0];
                tL_secureSecretSettings3.secure_algo = new TLRPC.TL_securePasswordKdfAlgoUnknown();
                TL_account.passwordInputSettings passwordinputsettings2 = updatepasswordsettings.new_settings;
                passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
                passwordinputsettings2.flags |= 4;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new gf2((byte) 0));
                this.N = null;
                this.M = 0L;
            }
        } else {
            this.N = null;
            this.M = 0L;
        }
        z = true;
        gl.d3(new zs6(this, z, bArr2, (byte) 26));
    }

    public final void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            d0(password);
            ep7.f(this.currentAccount).k(ep7.q0, this.J);
            x0();
        }
    }

    public final void o0(TLRPC.TL_error tL_error) {
        String G;
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new j9c(this, (byte) 5), 8);
            return;
        }
        r0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            t0(this.w, this.s, true);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = sc6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = sc6.G(intValue / 60, "Minutes", new Object[0]);
            }
            A0(sc6.M0(2131689472, null), sc6.a0("FloodWaitTime", null, 2131750638, G));
        } else {
            A0(sc6.M0(2131689472, null), tL_error.text);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.Y >= 0) {
            if (z) {
                B0();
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
        m49 m49Var = this.c;
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                m49Var.setVisibility(i);
            }
        }
        i = 8;
        m49Var.setVisibility(i);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        w0(null);
        D0();
        ep7.f(this.currentAccount).b(this, ep7.p0);
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        gl.r(this.d0);
        ep7.f(this.currentAccount).n(this, ep7.p0);
        this.I = true;
        hd hdVar = this.x;
        if (hdVar != null) {
            try {
                hdVar.dismiss();
            } catch (Exception e) {
                yc4.g(e, true);
            }
            this.x = null;
        }
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        gl.W2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            k34 k34Var = this.y;
            if (k34Var != null) {
                k34Var.setProgressBarColor(pqb.w0(null, pqb.h6, false));
            }
            n5c n5cVar = this.G;
            if (n5cVar != null) {
                n5cVar.setColor(pqb.w0(null, pqb.O9, false));
            }
            p9c p9cVar = this.Z;
            if (p9cVar != null) {
                p9cVar.setProgressColor(pqb.w0(null, pqb.l6, false));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            if (this.X) {
                u0();
                this.X = false;
            } else if (this.O) {
                y0();
                this.O = false;
            }
        }
    }

    public final void p0(byte[] bArr) {
        byte[] bArr2;
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.J.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            bArr2 = nu9.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        } else {
            bArr2 = null;
        }
        qp8 qp8Var = new qp8(this, bArr, bArr2, (byte) 27);
        TL_account.Password password = this.J;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_inputCheckPasswordSRP d = nu9.d(bArr2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            getpasswordsettings.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                qp8Var.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, qp8Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        qp8Var.run(null, tL_error2);
    }

    public final void q0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.H = true;
            r9c r9cVar = this.a;
            if (r9cVar != null) {
                r9cVar.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new b8b(this, z2, z, runnable), 10);
    }

    public final void r0() {
        if (!this.K) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.Z, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(this.Z, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.Z, View.SCALE_Y, 0.1f));
            animatorSet.setInterpolator(t43.f);
            animatorSet.start();
            return;
        }
        hd hdVar = this.x;
        if (hdVar == null) {
            return;
        }
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        this.x = null;
    }

    public final void s0(boolean z) {
        if (getParentActivity() != null && !getParentActivity().isFinishing() && this.x == null) {
            if (!this.K) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.Z, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(this.Z, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.Z, View.SCALE_Y, 1.0f));
                animatorSet.setInterpolator(t43.f);
                animatorSet.start();
                return;
            }
            hd hdVar = new hd(3, null, getParentActivity());
            this.x = hdVar;
            hdVar.j0 = false;
            if (z) {
                hdVar.q(300L);
            } else {
                hdVar.show();
            }
        }
    }

    public final void t0(hw7 hw7Var, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            editTextBoldCursor.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            editTextBoldCursor.setText("");
        }
        hw7Var.a(1.0f);
        gl.B3(5.0f, hw7Var, new k9c(this, (byte) 1));
    }

    public final void u0() {
        TL_account.Password password = this.J;
        if (password.pending_reset_date == 0 && password.has_recovery) {
            s0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new j9c(this, (byte) 1), 10);
        } else if (getParentActivity() != null) {
            if (this.J.pending_reset_date != 0) {
                if (getConnectionsManager().getCurrentTime() > this.J.pending_reset_date) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder.j(sc6.M0(2131745837, null), new q25(this, (byte) 4));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    String M0 = sc6.M0(2131745812, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = sc6.M0(2131745785, null);
                    showDialog(hdVar);
                    TextView textView = (TextView) hdVar.c(-1);
                    if (textView != null) {
                        nrb.X(textView, pqb.q7, null);
                        return;
                    }
                    return;
                }
                a0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(sc6.M0(2131745837, null), new q25(this, (byte) 5));
            alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
            String M02 = sc6.M0(2131745812, null);
            hd hdVar2 = alertDialog$Builder2.a;
            hdVar2.S = M02;
            hdVar2.U = sc6.M0(2131745791, null);
            showDialog(hdVar2);
        }
    }

    public final void w0(Runnable runnable) {
        boolean z;
        byte[] bArr;
        TL_account.Password password = this.J;
        if (password != null && password.current_algo != null && (bArr = this.L) != null && bArr.length > 0) {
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
        q0(runnable, true, z);
    }

    public final void x0() {
        if (!this.K) {
            String obj = this.s.getText().toString();
            if (obj.length() == 0) {
                t0(this.w, this.s, false);
                return;
            }
            byte[] h1 = gl.h1(obj);
            s0(false);
            Utilities.e.c(new pbb(this, h1, (byte) 29));
        }
    }

    public final void y0() {
        s0(true);
        getConnectionsManager().sendRequest(new TL_account.resetPassword(), new j9c(this, (byte) 0));
    }

    public final void z0(TL_account.Password password, byte[] bArr, long j, byte[] bArr2) {
        boolean z;
        this.J = password;
        this.L = bArr;
        this.N = bArr2;
        this.M = j;
        if ((bArr != null && bArr.length > 0) || !password.has_password) {
            z = true;
        } else {
            z = false;
        }
        this.K = z;
    }
}
