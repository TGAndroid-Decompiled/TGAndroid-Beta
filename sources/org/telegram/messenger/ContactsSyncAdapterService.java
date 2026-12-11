package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static tx2 a;

    @Override
    public final IBinder onBind(Intent intent) {
        tx2 tx2Var = a;
        tx2 tx2Var2 = tx2Var;
        if (tx2Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            tx2Var2 = abstractThreadedSyncAdapter;
        }
        return tx2Var2.getSyncAdapterBinder();
    }
}
