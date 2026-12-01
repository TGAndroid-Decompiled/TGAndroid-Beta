package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
public final class w8d extends Binder {
    public final xl6 a;

    public w8d(xl6 xl6Var) {
        this.a = xl6Var;
    }

    public final void a(x8d x8dVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = x8dVar.a;
            FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.b;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingService.a.execute(new kw2(firebaseMessagingService, intent, taskCompletionSource, (byte) 21));
            taskCompletionSource.getTask().addOnCompleteListener(new hc((byte) 1), new lyb(x8dVar, (byte) 25));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
