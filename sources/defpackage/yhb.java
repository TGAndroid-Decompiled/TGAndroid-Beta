package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class yhb implements r3b {
    public final byte a;
    public final gd5 b;

    public yhb(gd5 gd5Var, byte b) {
        this.a = b;
        this.b = gd5Var;
    }

    @Override
    public final void c(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        gd5 gd5Var = this.b;
        switch (b) {
            case 0:
                uo9 uo9Var = (uo9) recyclerView;
                vn0.a(uo9Var, canvas, rectF, uo9Var, gd5Var);
                return;
            default:
                uo9 uo9Var2 = (uo9) recyclerView;
                vn0.a(uo9Var2, canvas, rectF, uo9Var2, gd5Var);
                return;
        }
    }
}
