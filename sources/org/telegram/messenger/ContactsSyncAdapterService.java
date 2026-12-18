package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static kz2 a;

    @Override
    public final IBinder onBind(Intent intent) {
        kz2 kz2Var = a;
        kz2 kz2Var2 = kz2Var;
        if (kz2Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            kz2Var2 = abstractThreadedSyncAdapter;
        }
        return kz2Var2.getSyncAdapterBinder();
    }
}
