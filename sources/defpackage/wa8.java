package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.e;
public final class wa8 implements RequestDelegate {
    public final byte a;
    public final za8 b;

    public wa8(za8 za8Var, byte b) {
        this.a = b;
        this.b = za8Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final za8 za8Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                za8 za8Var2 = za8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) za8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new wa8(za8Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new w38(za8Var2, za8Var2.b, za8Var2.d, (byte) 3));
                                return;
                            default:
                                za8 za8Var3 = za8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                jb8 jb8Var = za8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword2 = new TLMethod_account_getPassword();
                                    i2 = ((e) jb8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_getPassword2, new wa8(za8Var3, (byte) 4), 8);
                                    return;
                                }
                                if (jb8Var.E == null) {
                                    jb8Var.E = new TL_account.authorizationForm();
                                }
                                za8Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.g3(new xa8(za8Var, tLObject, tL_error));
                return;
            case 2:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                za8 za8Var2 = za8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) za8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new wa8(za8Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new w38(za8Var2, za8Var2.b, za8Var2.d, (byte) 3));
                                return;
                            default:
                                za8 za8Var3 = za8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                jb8 jb8Var = za8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword2 = new TLMethod_account_getPassword();
                                    i2 = ((e) jb8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_getPassword2, new wa8(za8Var3, (byte) 4), 8);
                                    return;
                                }
                                if (jb8Var.E == null) {
                                    jb8Var.E = new TL_account.authorizationForm();
                                }
                                za8Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                bm.g3(new xa8(za8Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                bm.g3(new xa8(za8Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
