package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static cy2 a;

    @Override
    public final IBinder onBind(Intent intent) {
        cy2 cy2Var = a;
        cy2 cy2Var2 = cy2Var;
        if (cy2Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            cy2Var2 = abstractThreadedSyncAdapter;
        }
        return cy2Var2.getSyncAdapterBinder();
    }
}
