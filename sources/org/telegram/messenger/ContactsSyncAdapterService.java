package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static wx2 a;

    @Override
    public final IBinder onBind(Intent intent) {
        wx2 wx2Var = a;
        wx2 wx2Var2 = wx2Var;
        if (wx2Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            wx2Var2 = abstractThreadedSyncAdapter;
        }
        return wx2Var2.getSyncAdapterBinder();
    }
}
