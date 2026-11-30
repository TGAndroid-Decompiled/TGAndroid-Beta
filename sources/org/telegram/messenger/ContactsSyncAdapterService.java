package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static yv2 a;

    @Override
    public final IBinder onBind(Intent intent) {
        yv2 yv2Var = a;
        yv2 yv2Var2 = yv2Var;
        if (yv2Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            yv2Var2 = abstractThreadedSyncAdapter;
        }
        return yv2Var2.getSyncAdapterBinder();
    }
}
