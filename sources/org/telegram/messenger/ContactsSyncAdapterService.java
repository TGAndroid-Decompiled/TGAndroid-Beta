package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static rx2 a;

    @Override
    public final IBinder onBind(Intent intent) {
        rx2 rx2Var = a;
        rx2 rx2Var2 = rx2Var;
        if (rx2Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            rx2Var2 = abstractThreadedSyncAdapter;
        }
        return rx2Var2.getSyncAdapterBinder();
    }
}
