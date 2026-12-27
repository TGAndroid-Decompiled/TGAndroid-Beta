package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
public abstract class yvg {
    public static aj4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        g4h.h(googleSignInOptions);
        return new vb5(context, h70.a, googleSignInOptions, new ub5(new zn2((byte) 14), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        uc5 uc5Var;
        GoogleSignInAccount googleSignInAccount;
        ek0 ek0Var = lgf.a;
        Status status = Status.h;
        if (intent == null) {
            uc5Var = new uc5(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                uc5Var = new uc5(null, status);
            } else {
                uc5Var = new uc5(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = uc5Var.a;
        if (status3.b() && (googleSignInAccount = uc5Var.b) != null) {
            return Tasks.forResult(googleSignInAccount);
        }
        return Tasks.forException(pyf.a(status3));
    }
}
