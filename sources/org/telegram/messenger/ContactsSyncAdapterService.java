package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static lx2 a;

    @Override
    public final IBinder onBind(Intent intent) {
        lx2 lx2Var = a;
        lx2 lx2Var2 = lx2Var;
        if (lx2Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            lx2Var2 = abstractThreadedSyncAdapter;
        }
        return lx2Var2.getSyncAdapterBinder();
    }
}
