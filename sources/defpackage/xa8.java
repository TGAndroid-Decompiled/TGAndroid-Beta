package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class xa8 implements Runnable {
    public final byte a;
    public final za8 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public xa8(za8 za8Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = za8Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                za8 za8Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                jb8 jb8Var = za8Var.e;
                if (tLObject instanceof Vector) {
                    jb8Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        jb8Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    za8Var.a();
                    return;
                }
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    dk.u0(jb8Var.getParentActivity(), wi6.M0(2131743297, null), true);
                } else {
                    jb8Var.Q1(wi6.M0(2131689472, null), tL_error.text);
                }
                jb8Var.R1(true, false);
                return;
            case 1:
                za8 za8Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    za8Var2.e.K = password;
                    TwoStepVerificationActivity.f0(password);
                    za8Var2.b();
                    return;
                }
                return;
            default:
                za8 za8Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    za8Var3.e.K = password2;
                    TwoStepVerificationActivity.f0(password2);
                    Utilities.e.b(new w38(za8Var3, za8Var3.b, za8Var3.d, (byte) 3));
                    return;
                }
                return;
        }
    }

    public xa8(za8 za8Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = za8Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
