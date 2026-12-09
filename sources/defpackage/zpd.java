package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class zpd {
    public static Task a(BasePendingResult basePendingResult, me8 me8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new chd(basePendingResult, taskCompletionSource, me8Var));
        return taskCompletionSource.getTask();
    }
}
