package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class w48 implements RequestDelegate {
    public final byte a;
    public final z48 b;

    public w48(z48 z48Var, byte b) {
        this.a = b;
        this.b = z48Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final z48 z48Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                z48 z48Var2 = z48Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) z48Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new w48(z48Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.c(new zg7(z48Var2, z48Var2.b, z48Var2.d, (byte) 23));
                                return;
                            default:
                                z48 z48Var3 = z48Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                j58 j58Var = z48Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) j58Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new w48(z48Var3, (byte) 4), 8);
                                    return;
                                }
                                if (j58Var.E == null) {
                                    j58Var.E = new TL_account.authorizationForm();
                                }
                                z48Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                gl.d3(new x48(z48Var, tLObject, tL_error));
                return;
            case 2:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                z48 z48Var2 = z48Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) z48Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new w48(z48Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.c(new zg7(z48Var2, z48Var2.b, z48Var2.d, (byte) 23));
                                return;
                            default:
                                z48 z48Var3 = z48Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                j58 j58Var = z48Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) j58Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new w48(z48Var3, (byte) 4), 8);
                                    return;
                                }
                                if (j58Var.E == null) {
                                    j58Var.E = new TL_account.authorizationForm();
                                }
                                z48Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                gl.d3(new x48(z48Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                gl.d3(new x48(z48Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
