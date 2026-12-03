package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class wz implements View.OnClickListener {
    public final byte a;
    public final yx0 b;

    public wz(yx0 yx0Var, byte b) {
        this.a = b;
        this.b = yx0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yx0 yx0Var = this.b;
        switch (b) {
            case 0:
                yx0Var.run();
                return;
            default:
                RectF rectF = ProfileActivity.a7;
                yx0Var.run();
                return;
        }
    }
}
