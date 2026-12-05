package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class xid implements Continuation, kac, vrf {
    public static final xid a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((r1f) obj).a();
    }

    @Override
    public final Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new ll2(intent);
        }
        return null;
    }
}
