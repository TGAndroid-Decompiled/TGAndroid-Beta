package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class zpg {
    public static Task a(BasePendingResult basePendingResult, bc8 bc8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new bhg(basePendingResult, taskCompletionSource, bc8Var));
        return taskCompletionSource.getTask();
    }
}
