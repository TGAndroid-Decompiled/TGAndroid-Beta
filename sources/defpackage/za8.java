package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_account_getPasswordSettings;
import org.telegram.tlgen.TLMethod_account_updatePasswordSettings;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class za8 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TLMethod_account_getPasswordSettings c;
    public final String d;
    public final jb8 e;

    public za8(jb8 jb8Var, boolean z, byte[] bArr, TLMethod_account_getPasswordSettings tLMethod_account_getPasswordSettings, String str) {
        this.e = jb8Var;
        this.a = z;
        this.b = bArr;
        this.c = tLMethod_account_getPasswordSettings;
        this.d = str;
    }

    public final void a() {
        int i;
        tr5 tr5Var;
        tr5 tr5Var2;
        int i2;
        jb8 jb8Var = this.e;
        if (jb8Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) jb8Var).currentAccount;
            znc h = znc.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i3 = 0;
        bm.x1(this.e.Z[0]);
        jb8 jb8Var2 = this.e;
        jb8Var2.g1 = true;
        long j = jb8Var2.c;
        if (j == 0) {
            i3 = 8;
        }
        jb8 jb8Var3 = new jb8(i3, j, jb8Var2.h, jb8Var2.r, jb8Var2.d, jb8Var2.e, jb8Var2.n, jb8Var2.E, jb8Var2.K);
        jb8 jb8Var4 = this.e;
        jb8Var3.e1 = jb8Var4.e1;
        i = ((e) jb8Var4).currentAccount;
        ((e) jb8Var3).currentAccount = i;
        jb8 jb8Var5 = this.e;
        jb8Var3.f1 = jb8Var5.f1;
        jb8Var3.d1 = jb8Var5.d1;
        jb8Var3.c1 = jb8Var5.c1;
        jb8Var3.D1 = jb8Var5.D1;
        tr5Var = ((e) jb8Var5).parentLayout;
        if (tr5Var != null) {
            tr5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) tr5Var2).h()) {
                this.e.i1 = jb8Var3;
                return;
            }
        }
        this.e.presentFragment(jb8Var3, true);
    }

    public final void b() {
        int i;
        TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings = new TLMethod_account_updatePasswordSettings();
        jb8 jb8Var = this.e;
        TL_account.Password password = jb8Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            tLMethod_account_updatePasswordSettings.password = x2a.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        tLMethod_account_updatePasswordSettings.new_settings = passwordinputsettings;
        passwordinputsettings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
        TLRPC.TL_secureSecretSettings tL_secureSecretSettings = tLMethod_account_updatePasswordSettings.new_settings.new_secure_settings;
        tL_secureSecretSettings.secure_secret = new byte[0];
        tL_secureSecretSettings.secure_algo = new TLRPC.TL_securePasswordKdfAlgoUnknown();
        TL_account.passwordInputSettings passwordinputsettings2 = tLMethod_account_updatePasswordSettings.new_settings;
        passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
        passwordinputsettings2.flags |= 4;
        i = ((e) jb8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new wa8(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                i = ((e) this.e).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new ca1((byte) 7, this, this.a), 8);
                return;
            }
            bm.g3(new kz6(this, this.a, tL_error, (byte) 9));
            return;
        }
        Utilities.e.b(new sj7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
    }
}
