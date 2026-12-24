package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_payments_validateRequestedInfo;
import org.telegram.ui.p;
public final class zc8 implements hd8 {
    public final p a;

    public zc8(p pVar) {
        this.a = pVar;
    }

    @Override
    public final void a(TL_account.Password password) {
        this.a.b0 = password;
    }

    @Override
    public final void b() {
        this.a.g0 = null;
    }

    @Override
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        p pVar = this.a;
        hd8 hd8Var = pVar.U;
        if (hd8Var != null) {
            hd8Var.c(str, str2, z, tL_inputPaymentCredentialsGooglePay, tL_paymentSavedCredentialsCard);
        }
        if (pVar.T0) {
            pVar.removeSelfFromStack();
        }
        if (pVar.U != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo) {
    }
}
