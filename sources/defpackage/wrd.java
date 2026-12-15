package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class wrd {
    public static Task a(BasePendingResult basePendingResult, jf8 jf8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new zid(basePendingResult, taskCompletionSource, jf8Var));
        return taskCompletionSource.getTask();
    }
}
