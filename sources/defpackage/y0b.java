package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class y0b implements hna {
    public final byte a;
    public final i25 b;

    public y0b(i25 i25Var, byte b) {
        this.a = b;
        this.b = i25Var;
    }

    @Override
    public final void b(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        i25 i25Var = this.b;
        switch (b) {
            case 0:
                l99 l99Var = (l99) recyclerView;
                uk0.a(l99Var, canvas, rectF, l99Var, i25Var);
                return;
            default:
                l99 l99Var2 = (l99) recyclerView;
                uk0.a(l99Var2, canvas, rectF, l99Var2, i25Var);
                return;
        }
    }
}
