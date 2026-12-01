package defpackage;

import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.p;
public final class yg7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public yg7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg7.a():void");
    }

    private final void b() {
        int i;
        w48 w48Var = (w48) this.b;
        byte[] bArr = (byte[]) this.c;
        String str = (String) this.d;
        SecureRandom secureRandom = Utilities.b;
        h58 h58Var = w48Var.e;
        secureRandom.setSeed(h58Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = h58Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = uw9.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] i1 = h58.i1();
        h58Var.d1 = i1;
        h58Var.c1 = Utilities.g(Utilities.o(32L, i1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = h58Var.K.new_secure_algo;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            h58Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(h58Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = h58Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = h58Var.d1;
            tL_secureSecretSettings.secure_secret_id = h58Var.c1;
            passwordinputsettings.flags |= 4;
        }
        i = ((e) h58Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(updatepasswordsettings, new t48(w48Var, (byte) 0));
    }

    private final void c() {
        int i;
        int i2;
        int i3;
        d58 d58Var = (d58) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i4 = d58Var.M;
        h58 h58Var = d58Var.R;
        h58Var.z1();
        d58Var.K = false;
        if (tL_error == null) {
            d58Var.r();
            d58Var.q();
            h58Var.C1.c(h58Var.F, (String) h58Var.t1.get("phone"), null, null, null, null, null, null, null, null, new x38(h58Var, (byte) 6), null);
            return;
        }
        d58Var.L = tL_error.text;
        if ((i4 == 3 && ((i3 = d58Var.N) == 4 || i3 == 2)) || ((i4 == 2 && ((i = d58Var.N) == 4 || i == 3)) || (i4 == 4 && d58Var.N == 2))) {
            d58Var.p();
        }
        if (i4 == 2) {
            gl.z3(true);
            kr7.e().a(d58Var, kr7.j4);
        } else if (i4 == 3) {
            gl.y3(true);
            kr7.e().a(d58Var, kr7.k4);
        }
        d58Var.J = true;
        if (i4 != 3) {
            i2 = ((e) h58Var).currentAccount;
            ij.c0(i2, tL_error, h58Var, verifyphone, new Object[0]);
        }
        h58Var.P1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                d58Var.c(true);
                h58Var.M1(null, 0, true);
                return;
            }
            return;
        }
        int i5 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = d58Var.d;
            if (i5 < editTextBoldCursorArr.length) {
                editTextBoldCursorArr[i5].setText("");
                i5++;
            } else {
                editTextBoldCursorArr[0].requestFocus();
                return;
            }
        }
    }

    private final void d() {
        ((p) this.b).l0((TL_account.Password) this.c, (byte[]) this.d);
    }

    private final void e() {
        ((p) this.b).t0((TLRPC.TL_error) this.c, (TLRPC.TL_payments_sendPaymentForm) this.d);
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg7.f():void");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg7.run():void");
    }
}
