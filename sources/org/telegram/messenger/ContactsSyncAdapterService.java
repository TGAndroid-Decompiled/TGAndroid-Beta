package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static aw2 a;

    @Override
    public final IBinder onBind(Intent intent) {
        aw2 aw2Var = a;
        aw2 aw2Var2 = aw2Var;
        if (aw2Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            aw2Var2 = abstractThreadedSyncAdapter;
        }
        return aw2Var2.getSyncAdapterBinder();
    }
}
