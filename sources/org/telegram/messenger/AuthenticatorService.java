package org.telegram.messenger;

import android.accounts.AbstractAccountAuthenticator;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class AuthenticatorService extends Service {
    public static f60 a;

    @Override
    public final IBinder onBind(Intent intent) {
        if (intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            f60 f60Var = a;
            f60 f60Var2 = f60Var;
            if (f60Var == null) {
                ?? abstractAccountAuthenticator = new AbstractAccountAuthenticator(this);
                a = abstractAccountAuthenticator;
                f60Var2 = abstractAccountAuthenticator;
            }
            return f60Var2.getIBinder();
        }
        return null;
    }
}
