package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class vz implements View.OnClickListener {
    public final byte a;
    public final xx0 b;

    public vz(xx0 xx0Var, byte b) {
        this.a = b;
        this.b = xx0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xx0 xx0Var = this.b;
        switch (b) {
            case 0:
                xx0Var.run();
                return;
            default:
                RectF rectF = ProfileActivity.Z6;
                xx0Var.run();
                return;
        }
    }
}
