package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class zgb implements r2b {
    public final byte a;
    public final dd5 b;

    public zgb(dd5 dd5Var, byte b) {
        this.a = b;
        this.b = dd5Var;
    }

    @Override
    public final void c(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        dd5 dd5Var = this.b;
        switch (b) {
            case 0:
                un9 un9Var = (un9) recyclerView;
                un0.a(un9Var, canvas, rectF, un9Var, dd5Var);
                return;
            default:
                un9 un9Var2 = (un9) recyclerView;
                un0.a(un9Var2, canvas, rectF, un9Var2, dd5Var);
                return;
        }
    }
}
