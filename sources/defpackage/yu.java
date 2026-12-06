package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class yu extends oe9 {
    public final ev a;

    public yu(ev evVar) {
        this.a = evVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        c97 c97Var;
        float[] fArr;
        dv dvVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof uv) {
            c97Var = (c97) dvVar.b.get(((uv) view).O);
        } else if (view instanceof pw) {
            c97Var = (c97) dvVar.b.get(((pw) view).M);
        } else {
            c97Var = null;
        }
        if (c97Var != null && c97Var.m != null) {
            Point point = ul.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= c97Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (ul.N(11.0f) * (c97Var.d - c97Var.c)) + i3;
            int size = dvVar.a.size();
            while (true) {
                if (i < size) {
                    c97 c97Var2 = (c97) dvVar.a.get(i);
                    byte b = c97Var2.c;
                    byte b2 = c97Var.c;
                    if (b == b2 && ((c97Var2.a != c97Var.a || c97Var2.b != c97Var.b || b != b2 || c97Var2.d != c97Var.d) && b == b2)) {
                        N = to9.f(4.0f, (int) Math.ceil(max * c97Var2.f), N);
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
            rect.bottom = -N;
        }
    }
}
