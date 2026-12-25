package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static l03 a;

    @Override
    public final IBinder onBind(Intent intent) {
        l03 l03Var = a;
        l03 l03Var2 = l03Var;
        if (l03Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            l03Var2 = abstractThreadedSyncAdapter;
        }
        return l03Var2.getSyncAdapterBinder();
    }
}
