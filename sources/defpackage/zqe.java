package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class zqe implements Continuation, b7e, sqh {
    public static final zqe a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((o0h) obj).a();
    }

    @Override
    public final Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new eo2(intent);
        }
        return null;
    }
}
