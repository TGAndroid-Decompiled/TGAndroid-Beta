package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static fy2 a;

    @Override
    public final IBinder onBind(Intent intent) {
        fy2 fy2Var = a;
        fy2 fy2Var2 = fy2Var;
        if (fy2Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            fy2Var2 = abstractThreadedSyncAdapter;
        }
        return fy2Var2.getSyncAdapterBinder();
    }
}
