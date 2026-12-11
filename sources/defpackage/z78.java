package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class z78 implements RequestDelegate {
    public final byte a;
    public final c88 b;

    public z78(c88 c88Var, byte b) {
        this.a = b;
        this.b = c88Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final c88 c88Var = this.b;
        switch (b) {
            case 0:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                c88 c88Var2 = c88Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) c88Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new z78(c88Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new fi7(c88Var2, c88Var2.b, c88Var2.d, (byte) 26));
                                return;
                            default:
                                c88 c88Var3 = c88Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                m88 m88Var = c88Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) m88Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new z78(c88Var3, (byte) 4), 8);
                                    return;
                                }
                                if (m88Var.E == null) {
                                    m88Var.E = new TL_account.authorizationForm();
                                }
                                c88Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                am.f3(new a88(c88Var, tLObject, tL_error));
                return;
            case 2:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                c88 c88Var2 = c88Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) c88Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new z78(c88Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new fi7(c88Var2, c88Var2.b, c88Var2.d, (byte) 26));
                                return;
                            default:
                                c88 c88Var3 = c88Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                m88 m88Var = c88Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) m88Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new z78(c88Var3, (byte) 4), 8);
                                    return;
                                }
                                if (m88Var.E == null) {
                                    m88Var.E = new TL_account.authorizationForm();
                                }
                                c88Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                am.f3(new a88(c88Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                am.f3(new a88(c88Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
