package org.telegram.messenger;

import android.accounts.AbstractAccountAuthenticator;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class AuthenticatorService extends Service {
    public static c60 a;

    @Override
    public final IBinder onBind(Intent intent) {
        if (intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            c60 c60Var = a;
            c60 c60Var2 = c60Var;
            if (c60Var == null) {
                ?? abstractAccountAuthenticator = new AbstractAccountAuthenticator(this);
                a = abstractAccountAuthenticator;
                c60Var2 = abstractAccountAuthenticator;
            }
            return c60Var2.getIBinder();
        }
        return null;
    }
}
