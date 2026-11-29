package defpackage;

import android.accounts.Account;
import android.accounts.OperationCanceledException;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.SyncResult;
import android.os.Bundle;
import org.telegram.messenger.ContactsSyncAdapterService;
public final class vw2 extends AbstractThreadedSyncAdapter {
    @Override
    public final void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        try {
            vw2 vw2Var = ContactsSyncAdapterService.a;
            if (f21.a) {
                fd4.b("performSync: " + account.toString());
            }
        } catch (OperationCanceledException e) {
            fd4.g(e, true);
        }
    }
}
