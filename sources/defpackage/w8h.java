package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class w8h {
    public static final Object a(Task task, u26 u26Var) {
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
        td1 td1Var = new td1(1, uxg.a(u26Var));
        td1Var.s();
        task.addOnCompleteListener(dv3.b, new zl8(td1Var, (byte) 26));
        return td1Var.q();
    }
}
