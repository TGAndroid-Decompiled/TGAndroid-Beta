package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class vv2 implements Runnable {
    public final byte a;
    public final rw2 b;

    public vv2(rw2 rw2Var, byte b) {
        this.a = b;
        this.b = rw2Var;
    }

    private final void a() {
        rw2 rw2Var = this.b;
        if (rw2Var.f0.isEmpty() && !rw2Var.h) {
            rw2Var.A(0L, true);
            return;
        }
        synchronized (rw2Var.c) {
            rw2Var.b = false;
        }
    }

    private final void b() {
        rw2 rw2Var = this.b;
        synchronized (rw2Var.c) {
            rw2Var.b = false;
        }
        rw2Var.getNotificationCenter().k(op7.N, new Object[0]);
    }

    @Override
    public final void run() {
        TLRPC.User f;
        switch (this.a) {
            case 0:
                rw2 rw2Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                if (aec.h(i2).f() != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == rw2Var.currentAccount) {
                                            rw2Var.a = account;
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
                if (rw2Var.getUserConfig().o()) {
                    synchronized (rw2Var.c) {
                        if (!rw2Var.b) {
                            rw2Var.b = true;
                            Utilities.d.c(new vv2(rw2Var, (byte) 5));
                        }
                    }
                    if (rw2Var.a == null) {
                        try {
                            Account account2 = new Account("" + rw2Var.getUserConfig().e(), "org.telegram.messenger");
                            rw2Var.a = account2;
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
                rw2 rw2Var2 = this.b;
                if (f21.a) {
                    fd4.b("force import contacts");
                }
                rw2Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                rw2 rw2Var3 = this.b;
                if (rw2Var3.e()) {
                    if (f21.a) {
                        fd4.b("detected contacts change");
                    }
                    rw2Var3.F(rw2.q(rw2Var3.Z), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                rw2 rw2Var4 = this.b;
                rw2Var4.s = false;
                rw2Var4.n0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                rw2 rw2Var5 = this.b;
                try {
                    if (rw2.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new pw2(rw2Var5));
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
                nh7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.c(new ng7(messagesStorage, true, (byte) 0));
                return;
            default:
                rw2 rw2Var6 = this.b;
                rw2Var6.n = true;
                rw2Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
