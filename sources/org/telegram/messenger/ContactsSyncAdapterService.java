package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static mx2 a;

    @Override
    public final IBinder onBind(Intent intent) {
        mx2 mx2Var = a;
        mx2 mx2Var2 = mx2Var;
        if (mx2Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            mx2Var2 = abstractThreadedSyncAdapter;
        }
        return mx2Var2.getSyncAdapterBinder();
    }
}
