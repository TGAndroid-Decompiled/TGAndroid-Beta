package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class w28 implements RequestDelegate {
    public final byte a;
    public final z28 b;

    public w28(z28 z28Var, byte b) {
        this.a = b;
        this.b = z28Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final z28 z28Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                z28 z28Var2 = z28Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) z28Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new w28(z28Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.c(new kf7(z28Var2, z28Var2.b, z28Var2.d, (byte) 19));
                                return;
                            default:
                                z28 z28Var3 = z28Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                j38 j38Var = z28Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) j38Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new w28(z28Var3, (byte) 4), 8);
                                    return;
                                }
                                if (j38Var.E == null) {
                                    j38Var.E = new TL_account.authorizationForm();
                                }
                                z28Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                hm.c3(new x28(z28Var, tLObject, tL_error));
                return;
            case 2:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                z28 z28Var2 = z28Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) z28Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new w28(z28Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.c(new kf7(z28Var2, z28Var2.b, z28Var2.d, (byte) 19));
                                return;
                            default:
                                z28 z28Var3 = z28Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                j38 j38Var = z28Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) j38Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new w28(z28Var3, (byte) 4), 8);
                                    return;
                                }
                                if (j38Var.E == null) {
                                    j38Var.E = new TL_account.authorizationForm();
                                }
                                z28Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                hm.c3(new x28(z28Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                hm.c3(new x28(z28Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
