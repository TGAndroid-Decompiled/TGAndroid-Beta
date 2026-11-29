package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class z28 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final j38 e;

    public z28(j38 j38Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = j38Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        qm5 qm5Var;
        qm5 qm5Var2;
        int i2;
        j38 j38Var = this.e;
        if (j38Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) j38Var).currentAccount;
            aec h = aec.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i3 = 0;
        hm.t1(this.e.Z[0]);
        j38 j38Var2 = this.e;
        j38Var2.g1 = true;
        long j = j38Var2.c;
        if (j == 0) {
            i3 = 8;
        }
        j38 j38Var3 = new j38(i3, j, j38Var2.h, j38Var2.r, j38Var2.d, j38Var2.e, j38Var2.n, j38Var2.E, j38Var2.K);
        j38 j38Var4 = this.e;
        j38Var3.e1 = j38Var4.e1;
        i = ((e) j38Var4).currentAccount;
        ((e) j38Var3).currentAccount = i;
        j38 j38Var5 = this.e;
        j38Var3.f1 = j38Var5.f1;
        j38Var3.d1 = j38Var5.d1;
        j38Var3.c1 = j38Var5.c1;
        j38Var3.D1 = j38Var5.D1;
        qm5Var = ((e) j38Var5).parentLayout;
        if (qm5Var != null) {
            qm5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) qm5Var2).h()) {
                this.e.i1 = j38Var3;
                return;
            }
        }
        this.e.presentFragment(j38Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        j38 j38Var = this.e;
        TL_account.Password password = j38Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = xu9.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        updatepasswordsettings.new_settings = passwordinputsettings;
        passwordinputsettings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
        TLRPC.TL_secureSecretSettings tL_secureSecretSettings = updatepasswordsettings.new_settings.new_secure_settings;
        tL_secureSecretSettings.secure_secret = new byte[0];
        tL_secureSecretSettings.secure_algo = new TLRPC.TL_securePasswordKdfAlgoUnknown();
        TL_account.passwordInputSettings passwordinputsettings2 = updatepasswordsettings.new_settings;
        passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
        passwordinputsettings2.flags |= 4;
        i = ((e) j38Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new w28(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                TL_account.getPassword getpassword = new TL_account.getPassword();
                i = ((e) this.e).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(getpassword, new t91((byte) 7, this, this.a), 8);
                return;
            }
            hm.c3(new tt6(this, this.a, tL_error, (byte) 9));
            return;
        }
        Utilities.e.c(new pd7(this, tLObject, this.d, this.a, (byte) 7));
    }
}
