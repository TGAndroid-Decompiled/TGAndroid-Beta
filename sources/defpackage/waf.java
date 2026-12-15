package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class waf {
    public static final Object a(Task task, tw5 tw5Var) {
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
        jc1 jc1Var = new jc1(1, t0f.a(tw5Var));
        jc1Var.s();
        task.addOnCompleteListener(kr3.b, new uz8(jc1Var, (byte) 18));
        return jc1Var.q();
    }
}
