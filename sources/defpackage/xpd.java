package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
public final class xpd extends Binder {
    public final ci3 a;

    public xpd(ci3 ci3Var) {
        this.a = ci3Var;
    }

    public final void a(ypd ypdVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = ypdVar.a;
            FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.a;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingService.a.execute(new v33(firebaseMessagingService, intent, taskCompletionSource, (byte) 20));
            taskCompletionSource.getTask().addOnCompleteListener(new oc((byte) 1), new bfd(ypdVar, (byte) 8));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
