package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static nx2 a;

    @Override
    public final IBinder onBind(Intent intent) {
        nx2 nx2Var = a;
        nx2 nx2Var2 = nx2Var;
        if (nx2Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            nx2Var2 = abstractThreadedSyncAdapter;
        }
        return nx2Var2.getSyncAdapterBinder();
    }
}
