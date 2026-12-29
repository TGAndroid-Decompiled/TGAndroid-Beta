package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class xxf implements OnFailureListener {
    public final byte a;
    public final w61 b;

    public xxf(w61 w61Var, byte b) {
        this.a = b;
        this.b = w61Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        w61 w61Var = this.b;
        switch (b) {
            case 0:
                ug4.d("wear-auth: /answer send failed: " + exc.getMessage());
                w61Var.setLoading(false);
                return;
            default:
                ug4.d("wear-auth: /token send failed: " + exc.getMessage());
                w61Var.setLoading(false);
                return;
        }
    }
}
