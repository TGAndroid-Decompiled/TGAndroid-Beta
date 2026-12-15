package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class yrd {
    public static Task a(BasePendingResult basePendingResult, lf8 lf8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new bjd(basePendingResult, taskCompletionSource, lf8Var));
        return taskCompletionSource.getTask();
    }
}
