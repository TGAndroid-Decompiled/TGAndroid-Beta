package defpackage;

import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.p;
public final class zg7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public zg7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zg7.a():void");
    }

    private final void b() {
        z48 z48Var = (z48) this.b;
        byte[] bArr = (byte[]) this.c;
        String str = (String) this.d;
        SecureRandom secureRandom = Utilities.b;
        j58 j58Var = z48Var.e;
        secureRandom.setSeed(j58Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = j58Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = xw9.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] i1 = j58.i1();
        j58Var.d1 = i1;
        j58Var.c1 = Utilities.g(Utilities.o(32L, i1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = j58Var.K.new_secure_algo;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            j58Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(j58Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = j58Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = j58Var.d1;
            tL_secureSecretSettings.secure_secret_id = j58Var.c1;
            passwordinputsettings.flags |= 4;
        }
        ConnectionsManager.getInstance(j58.y0(j58Var)).sendRequest(updatepasswordsettings, new w48(z48Var, (byte) 0));
    }

    private final void c() {
        int i;
        int i2;
        f58 f58Var = (f58) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i3 = f58Var.M;
        j58 j58Var = f58Var.R;
        j58Var.z1();
        f58Var.K = false;
        if (tL_error == null) {
            f58Var.r();
            f58Var.q();
            j58Var.C1.c(j58Var.F, (String) j58Var.t1.get("phone"), null, null, null, null, null, null, null, null, new a48(j58Var, (byte) 6), null);
            return;
        }
        f58Var.L = tL_error.text;
        if ((i3 == 3 && ((i2 = f58Var.N) == 4 || i2 == 2)) || ((i3 == 2 && ((i = f58Var.N) == 4 || i == 3)) || (i3 == 4 && f58Var.N == 2))) {
            f58Var.p();
        }
        if (i3 == 2) {
            gl.z3(true);
            nr7.e().a(f58Var, nr7.j4);
        } else if (i3 == 3) {
            gl.y3(true);
            nr7.e().a(f58Var, nr7.k4);
        }
        f58Var.J = true;
        if (i3 != 3) {
            ij.c0(j58.l0(j58Var), tL_error, j58Var, verifyphone, new Object[0]);
        }
        j58Var.P1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                f58Var.c(true);
                j58Var.M1(null, 0, true);
                return;
            }
            return;
        }
        int i4 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = f58Var.d;
            if (i4 < editTextBoldCursorArr.length) {
                editTextBoldCursorArr[i4].setText("");
                i4++;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zg7.f():void");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zg7.run():void");
    }
}
