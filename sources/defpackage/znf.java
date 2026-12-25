package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class znf {
    public static final Object a(Task task, y26 y26Var) {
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
        xd1 xd1Var = new xd1(1, fdf.a(y26Var));
        xd1Var.s();
        task.addOnCompleteListener(hv3.b, new r29(xd1Var, (byte) 19));
        return xd1Var.q();
    }
}
