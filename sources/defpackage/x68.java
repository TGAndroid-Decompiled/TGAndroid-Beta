package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class x68 implements RequestDelegate {
    public final byte a;
    public final a78 b;

    public x68(a78 a78Var, byte b) {
        this.a = b;
        this.b = a78Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final a78 a78Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                a78 a78Var2 = a78Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) a78Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new x68(a78Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new wh7(a78Var2, a78Var2.b, a78Var2.d, (byte) 25));
                                return;
                            default:
                                a78 a78Var3 = a78Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                k78 k78Var = a78Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) k78Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new x68(a78Var3, (byte) 4), 8);
                                    return;
                                }
                                if (k78Var.E == null) {
                                    k78Var.E = new TL_account.authorizationForm();
                                }
                                a78Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                pl.e3(new y68(a78Var, tLObject, tL_error));
                return;
            case 2:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                a78 a78Var2 = a78Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) a78Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new x68(a78Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new wh7(a78Var2, a78Var2.b, a78Var2.d, (byte) 25));
                                return;
                            default:
                                a78 a78Var3 = a78Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                k78 k78Var = a78Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) k78Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new x68(a78Var3, (byte) 4), 8);
                                    return;
                                }
                                if (k78Var.E == null) {
                                    k78Var.E = new TL_account.authorizationForm();
                                }
                                a78Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                pl.e3(new y68(a78Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                pl.e3(new y68(a78Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
