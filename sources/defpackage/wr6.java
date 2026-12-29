package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
public abstract class wr6 {
    public static volatile ks3 a;
    public static volatile ks3 b;
    public static final lc c = new lc((byte) 1);

    public static ks3 a() {
        if (b == null) {
            synchronized (wr6.class) {
                if (b == null) {
                    b = new ks3("mapIO", true);
                }
            }
        }
        return b;
    }

    public static ks3 b() {
        if (a == null) {
            synchronized (wr6.class) {
                if (a == null) {
                    a = new ks3("mapNetwork", true);
                }
            }
        }
        return a;
    }

    public static Task c(Task task, Task task2) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        fw2 fw2Var = new fw2(taskCompletionSource, new AtomicBoolean(false), cancellationTokenSource, (byte) 1);
        lc lcVar = c;
        task.continueWithTask(lcVar, fw2Var);
        task2.continueWithTask(lcVar, fw2Var);
        return taskCompletionSource.getTask();
    }
}
