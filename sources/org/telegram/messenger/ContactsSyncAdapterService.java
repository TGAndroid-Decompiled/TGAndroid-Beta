package org.telegram.messenger;

import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.Intent;
import android.os.IBinder;
public class ContactsSyncAdapterService extends Service {
    public static tw2 a;

    @Override
    public final IBinder onBind(Intent intent) {
        tw2 tw2Var = a;
        tw2 tw2Var2 = tw2Var;
        if (tw2Var == null) {
            ?? abstractThreadedSyncAdapter = new AbstractThreadedSyncAdapter(this, true);
            a = abstractThreadedSyncAdapter;
            tw2Var2 = abstractThreadedSyncAdapter;
        }
        return tw2Var2.getSyncAdapterBinder();
    }
}
