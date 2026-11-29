package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class zjd {
    public static Task a(BasePendingResult basePendingResult, b98 b98Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new gbd(basePendingResult, taskCompletionSource, b98Var));
        return taskCompletionSource.getTask();
    }
}
