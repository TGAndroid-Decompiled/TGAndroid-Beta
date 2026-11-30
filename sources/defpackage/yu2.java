package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class yu2 implements Runnable {
    public final byte a;
    public final uv2 b;

    public yu2(uv2 uv2Var, byte b) {
        this.a = b;
        this.b = uv2Var;
    }

    private final void a() {
        uv2 uv2Var = this.b;
        if (uv2Var.f0.isEmpty() && !uv2Var.h) {
            uv2Var.A(0L, true);
            return;
        }
        synchronized (uv2Var.c) {
            uv2Var.b = false;
        }
    }

    private final void b() {
        uv2 uv2Var = this.b;
        synchronized (uv2Var.c) {
            uv2Var.b = false;
        }
        uv2Var.getNotificationCenter().k(ep7.N, new Object[0]);
    }

    @Override
    public final void run() {
        TLRPC.User f;
        switch (this.a) {
            case 0:
                uv2 uv2Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                if (pdc.h(i2).f() != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == uv2Var.currentAccount) {
                                            uv2Var.a = account;
                                        }
                                    }
                                }
                                i2++;
                            } else {
                                try {
                                    accountManager.removeAccount(accountsByType[i], null, null);
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                if (uv2Var.getUserConfig().o()) {
                    synchronized (uv2Var.c) {
                        if (!uv2Var.b) {
                            uv2Var.b = true;
                            Utilities.d.c(new yu2(uv2Var, (byte) 5));
                        }
                    }
                    if (uv2Var.a == null) {
                        try {
                            Account account2 = new Account("" + uv2Var.getUserConfig().e(), "org.telegram.messenger");
                            uv2Var.a = account2;
                            accountManager.addAccountExplicitly(account2, "", null);
                            return;
                        } catch (Exception unused3) {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                uv2 uv2Var2 = this.b;
                if (g11.a) {
                    yc4.b("force import contacts");
                }
                uv2Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                uv2 uv2Var3 = this.b;
                if (uv2Var3.e()) {
                    if (g11.a) {
                        yc4.b("detected contacts change");
                    }
                    uv2Var3.F(uv2.q(uv2Var3.Z), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                uv2 uv2Var4 = this.b;
                uv2Var4.s = false;
                uv2Var4.n0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                uv2 uv2Var5 = this.b;
                try {
                    if (uv2.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new sv2(uv2Var5));
                        return;
                    }
                    return;
                } catch (Throwable unused4) {
                    return;
                }
            case 7:
                b();
                return;
            case 8:
                rg7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.c(new rf7(messagesStorage, true, (byte) 0));
                return;
            default:
                uv2 uv2Var6 = this.b;
                uv2Var6.n = true;
                uv2Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
