package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static f03 a;

    @Override
    public final IBinder onBind(Intent intent) {
        f03 f03Var = a;
        f03 f03Var2 = f03Var;
        if (f03Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            f03Var2 = abstractThreadedSyncAdapter;
        }
        return f03Var2.getSyncAdapterBinder();
    }
}
