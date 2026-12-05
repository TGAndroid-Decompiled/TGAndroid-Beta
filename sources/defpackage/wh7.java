package defpackage;

import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wh7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public wh7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh7.b():void");
    }

    private final void c() {
        int i;
        a78 a78Var = (a78) this.b;
        byte[] bArr = (byte[]) this.c;
        String str = (String) this.d;
        SecureRandom secureRandom = Utilities.b;
        k78 k78Var = a78Var.e;
        secureRandom.setSeed(k78Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = k78Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = vy9.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] j1 = k78.j1();
        k78Var.d1 = j1;
        k78Var.c1 = Utilities.g(Utilities.o(32L, j1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = k78Var.K.new_secure_algo;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(pl.i1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            k78Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(k78Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = k78Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = k78Var.d1;
            tL_secureSecretSettings.secure_secret_id = k78Var.c1;
            passwordinputsettings.flags |= 4;
        }
        i = ((e) k78Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(updatepasswordsettings, new x68(a78Var, (byte) 0));
    }

    private final void d() {
        int i;
        int i2;
        int i3;
        g78 g78Var = (g78) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i4 = g78Var.M;
        k78 k78Var = g78Var.R;
        k78Var.A1();
        g78Var.K = false;
        if (tL_error == null) {
            g78Var.r();
            g78Var.q();
            k78Var.C1.c(k78Var.F, (String) k78Var.t1.get("phone"), null, null, null, null, null, null, null, null, new b68(k78Var, (byte) 6), null);
            return;
        }
        g78Var.L = tL_error.text;
        if ((i4 == 3 && ((i3 = g78Var.N) == 4 || i3 == 2)) || ((i4 == 2 && ((i = g78Var.N) == 4 || i == 3)) || (i4 == 4 && g78Var.N == 2))) {
            g78Var.p();
        }
        if (i4 == 2) {
            pl.A3(true);
            rt7.e().a(g78Var, rt7.l4);
        } else if (i4 == 3) {
            pl.z3(true);
            rt7.e().a(g78Var, rt7.m4);
        }
        g78Var.J = true;
        if (i4 != 3) {
            i2 = ((e) k78Var).currentAccount;
            rj.c0(i2, tL_error, k78Var, verifyphone, new Object[0]);
        }
        k78Var.Q1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                g78Var.c(true);
                k78Var.N1(null, 0, true);
                return;
            }
            return;
        }
        int i5 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = g78Var.d;
            if (i5 < editTextBoldCursorArr.length) {
                editTextBoldCursorArr[i5].setText("");
                i5++;
            } else {
                editTextBoldCursorArr[0].requestFocus();
                return;
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh7.run():void");
    }

    public wh7(Object obj, Object obj2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = arrayList;
    }
}
