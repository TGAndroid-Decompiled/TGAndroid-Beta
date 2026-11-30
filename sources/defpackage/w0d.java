package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class w0d implements OnFailureListener {
    public final byte a;
    public final d51 b;

    public w0d(d51 d51Var, byte b) {
        this.a = b;
        this.b = d51Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        d51 d51Var = this.b;
        switch (b) {
            case 0:
                ed4.d("wear-auth: /answer send failed: " + exc.getMessage());
                d51Var.setLoading(false);
                return;
            default:
                ed4.d("wear-auth: /token send failed: " + exc.getMessage());
                d51Var.setLoading(false);
                return;
        }
    }
}
