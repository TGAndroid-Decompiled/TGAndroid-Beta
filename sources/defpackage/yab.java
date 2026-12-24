package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getTmpPassword;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yab implements Runnable {
    public final byte a = 1;
    public final meb b;
    public final TLObject c;
    public final TwoStepVerificationActivity d;
    public final boolean e;
    public final TLRPC.TL_error f;

    public yab(meb mebVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, TLRPC.TL_error tL_error) {
        this.b = mebVar;
        this.c = tLObject;
        this.d = twoStepVerificationActivity;
        this.e = z;
        this.f = tL_error;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.f;
        boolean z = this.e;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        TLObject tLObject = this.c;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                if (tL_error == null && twoStepVerificationActivity != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    TLRPC.TL_inputCheckPasswordSRP l0 = twoStepVerificationActivity.l0();
                    TLMethod_account_getTmpPassword tLMethod_account_getTmpPassword = new TLMethod_account_getTmpPassword();
                    tLMethod_account_getTmpPassword.password = l0;
                    tLMethod_account_getTmpPassword.period = 600;
                    ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod_account_getTmpPassword, new rab(mebVar, twoStepVerificationActivity, z, (byte) 1));
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.B0();
                }
                if (tL_error != null) {
                    str = tL_error.text;
                } else {
                    str = "NULL_ERROR";
                }
                d61.c0(str);
                return;
            default:
                if (tLObject instanceof TL_account.tmpPassword) {
                    TL_account.tmpPassword tmppassword = (TL_account.tmpPassword) tLObject;
                    hwc.h(mebVar.a).y = tmppassword;
                    hwc.h(mebVar.a).u(false);
                    mebVar.C1(tmppassword.tmp_password, twoStepVerificationActivity, z, null);
                    return;
                }
                mebVar.P1(tL_error, twoStepVerificationActivity, z);
                return;
        }
    }

    public yab(meb mebVar, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, TLObject tLObject, boolean z) {
        this.b = mebVar;
        this.f = tL_error;
        this.d = twoStepVerificationActivity;
        this.c = tLObject;
        this.e = z;
    }
}
