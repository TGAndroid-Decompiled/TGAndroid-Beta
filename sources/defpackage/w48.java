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
public final class w48 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final h58 e;

    public w48(h58 h58Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = h58Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        wn5 wn5Var;
        wn5 wn5Var2;
        int i2;
        h58 h58Var = this.e;
        if (h58Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) h58Var).currentAccount;
            yfc h = yfc.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i3 = 0;
        gl.u1(this.e.Z[0]);
        h58 h58Var2 = this.e;
        h58Var2.g1 = true;
        long j = h58Var2.c;
        if (j == 0) {
            i3 = 8;
        }
        h58 h58Var3 = new h58(i3, j, h58Var2.h, h58Var2.r, h58Var2.d, h58Var2.e, h58Var2.n, h58Var2.E, h58Var2.K);
        h58 h58Var4 = this.e;
        h58Var3.e1 = h58Var4.e1;
        i = ((e) h58Var4).currentAccount;
        ((e) h58Var3).currentAccount = i;
        h58 h58Var5 = this.e;
        h58Var3.f1 = h58Var5.f1;
        h58Var3.d1 = h58Var5.d1;
        h58Var3.c1 = h58Var5.c1;
        h58Var3.D1 = h58Var5.D1;
        wn5Var = ((e) h58Var5).parentLayout;
        if (wn5Var != null) {
            wn5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) wn5Var2).h()) {
                this.e.i1 = h58Var3;
                return;
            }
        }
        this.e.presentFragment(h58Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        h58 h58Var = this.e;
        TL_account.Password password = h58Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = uw9.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        i = ((e) h58Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new t48(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                TL_account.getPassword getpassword = new TL_account.getPassword();
                i = ((e) this.e).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(getpassword, new e91((byte) 7, this, this.a), 8);
                return;
            }
            gl.d3(new yu6(this, this.a, tL_error, (byte) 9));
            return;
        }
        Utilities.e.c(new we7(this, tLObject, this.d, this.a, (byte) 8));
    }
}
