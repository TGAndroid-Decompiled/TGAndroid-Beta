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
public final class w38 implements RequestDelegate {
    public final boolean a;
    public final byte[] b;
    public final TL_account.getPasswordSettings c;
    public final String d;
    public final g48 e;

    public w38(g48 g48Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = g48Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        zm5 zm5Var;
        zm5 zm5Var2;
        int i2;
        g48 g48Var = this.e;
        if (g48Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) g48Var).currentAccount;
            wec h = wec.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        int i3 = 0;
        hl.u1(this.e.Z[0]);
        g48 g48Var2 = this.e;
        g48Var2.g1 = true;
        long j = g48Var2.c;
        if (j == 0) {
            i3 = 8;
        }
        g48 g48Var3 = new g48(i3, j, g48Var2.h, g48Var2.r, g48Var2.d, g48Var2.e, g48Var2.n, g48Var2.E, g48Var2.K);
        g48 g48Var4 = this.e;
        g48Var3.e1 = g48Var4.e1;
        i = ((e) g48Var4).currentAccount;
        ((e) g48Var3).currentAccount = i;
        g48 g48Var5 = this.e;
        g48Var3.f1 = g48Var5.f1;
        g48Var3.d1 = g48Var5.d1;
        g48Var3.c1 = g48Var5.c1;
        g48Var3.D1 = g48Var5.D1;
        zm5Var = ((e) g48Var5).parentLayout;
        if (zm5Var != null) {
            zm5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) zm5Var2).h()) {
                this.e.i1 = g48Var3;
                return;
            }
        }
        this.e.presentFragment(g48Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        g48 g48Var = this.e;
        TL_account.Password password = g48Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = vv9.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        i = ((e) g48Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new t38(this, (byte) 2));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error != null) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                TL_account.getPassword getpassword = new TL_account.getPassword();
                i = ((e) this.e).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(getpassword, new s81((byte) 7, this, this.a), 8);
                return;
            }
            hl.d3(new bu6(this, this.a, tL_error, (byte) 9));
            return;
        }
        Utilities.e.c(new vd7(this, tLObject, this.d, this.a, (byte) 8));
    }
}
