package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static n03 a;

    @Override
    public final IBinder onBind(Intent intent) {
        n03 n03Var = a;
        n03 n03Var2 = n03Var;
        if (n03Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            n03Var2 = abstractThreadedSyncAdapter;
        }
        return n03Var2.getSyncAdapterBinder();
    }
}
