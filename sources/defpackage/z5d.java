package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
public final class z5d extends Binder {
    public final e44 a;

    public z5d(e44 e44Var) {
        this.a = e44Var;
    }

    public final void a(a6d a6dVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = a6dVar.a;
            FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.b;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingService.a.execute(new lv2(firebaseMessagingService, intent, taskCompletionSource, (byte) 22));
            taskCompletionSource.getTask().addOnCompleteListener(new hc((byte) 1), new lvb(a6dVar, (byte) 26));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
