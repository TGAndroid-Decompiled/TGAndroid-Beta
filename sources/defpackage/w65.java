package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class w65 implements OnCompleteListener {
    public final byte a;
    public final dw2 b;

    public w65(dw2 dw2Var, byte b) {
        this.a = b;
        this.b = dw2Var;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        dw2 dw2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    dw2Var.accept((Location) task.getResult());
                    return;
                }
                return;
            default:
                try {
                    task.getResult(bp.class);
                    dw2Var.accept(0);
                    return;
                } catch (bp e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            dw2Var.accept(2);
                            return;
                        }
                        return;
                    }
                    dw2Var.accept(1);
                    return;
                }
        }
    }
}
