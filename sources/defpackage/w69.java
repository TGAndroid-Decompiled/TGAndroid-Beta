package defpackage;

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;
public final class w69 implements IntSupplier {
    public final byte a;
    public final a38 b;

    public w69(a38 a38Var, byte b) {
        this.a = b;
        this.b = a38Var;
    }

    @Override
    public final int getAsInt() {
        byte b = this.a;
        a38 a38Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                p99 p99Var = ((ProfileActivity) a38Var).g1;
                if (p99Var != null && p99Var.c) {
                    return p99Var.f;
                }
                return 0;
            default:
                return gr2.f(((y8a) a38Var).X, -1290001879, 1375731712);
        }
    }
}
