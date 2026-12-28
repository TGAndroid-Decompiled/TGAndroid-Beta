package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class w00 implements View.OnClickListener {
    public final byte a;
    public final qy0 b;

    public w00(qy0 qy0Var, byte b) {
        this.a = b;
        this.b = qy0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                qy0Var.run();
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                qy0Var.run();
                return;
        }
    }
}
