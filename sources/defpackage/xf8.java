package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class xf8 implements RequestDelegate {
    public final byte a;
    public final bg8 b;

    public xf8(bg8 bg8Var, byte b) {
        this.a = b;
        this.b = bg8Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bg8 bg8Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                bg8 bg8Var2 = bg8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) bg8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new xf8(bg8Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new yf8(bg8Var2, bg8Var2.b, bg8Var2.d, (byte) 0));
                                return;
                            default:
                                bg8 bg8Var3 = bg8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                lg8 lg8Var = bg8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) lg8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new xf8(bg8Var3, (byte) 4), 8);
                                    return;
                                }
                                if (lg8Var.H == null) {
                                    lg8Var.H = new TL_account.authorizationForm();
                                }
                                bg8Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                cm.f3(new zf8(bg8Var, tLObject, tL_error));
                return;
            case 2:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                bg8 bg8Var2 = bg8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) bg8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new xf8(bg8Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new yf8(bg8Var2, bg8Var2.b, bg8Var2.d, (byte) 0));
                                return;
                            default:
                                bg8 bg8Var3 = bg8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                lg8 lg8Var = bg8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) lg8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new xf8(bg8Var3, (byte) 4), 8);
                                    return;
                                }
                                if (lg8Var.H == null) {
                                    lg8Var.H = new TL_account.authorizationForm();
                                }
                                bg8Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                cm.f3(new zf8(bg8Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                cm.f3(new zf8(bg8Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
