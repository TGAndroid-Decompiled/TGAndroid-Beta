package defpackage;

import android.accounts.Account;
import android.accounts.OperationCanceledException;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.SyncResult;
import android.os.Bundle;
import org.telegram.messenger.ContactsSyncAdapterService;
public final class wx2 extends AbstractThreadedSyncAdapter {
    @Override
    public final void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        try {
            wx2 wx2Var = ContactsSyncAdapterService.a;
            if (o21.a) {
                mf4.b("performSync: " + account.toString());
            }
        } catch (OperationCanceledException e) {
            mf4.g(e, true);
        }
    }
}
