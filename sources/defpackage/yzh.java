package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class yzh {
    public static final Object a(Task task, ex5 ex5Var) {
        if (task.isComplete()) {
            Exception exception = task.getException();
            if (exception == null) {
                if (!task.isCanceled()) {
                    return task.getResult();
                }
                throw new CancellationException("Task " + task + " was cancelled normally.");
            }
            throw exception;
        }
        lc1 lc1Var = new lc1(1, dph.a(ex5Var));
        lc1Var.s();
        task.addOnCompleteListener(cs3.b, new afe(lc1Var, (byte) 0));
        return lc1Var.q();
    }
}
