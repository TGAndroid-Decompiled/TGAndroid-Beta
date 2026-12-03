package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class y2d implements OnFailureListener {
    public final byte a;
    public final a61 b;

    public y2d(a61 a61Var, byte b) {
        this.a = b;
        this.b = a61Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        a61 a61Var = this.b;
        switch (b) {
            case 0:
                ue4.d("wear-auth: /answer send failed: " + exc.getMessage());
                a61Var.setLoading(false);
                return;
            default:
                ue4.d("wear-auth: /token send failed: " + exc.getMessage());
                a61Var.setLoading(false);
                return;
        }
    }
}
