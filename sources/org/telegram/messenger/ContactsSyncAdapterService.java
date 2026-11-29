package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static vw2 a;

    @Override
    public final IBinder onBind(Intent intent) {
        vw2 vw2Var = a;
        vw2 vw2Var2 = vw2Var;
        if (vw2Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            vw2Var2 = abstractThreadedSyncAdapter;
        }
        return vw2Var2.getSyncAdapterBinder();
    }
}
