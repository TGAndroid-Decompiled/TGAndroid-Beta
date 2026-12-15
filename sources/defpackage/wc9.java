package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class wc9 implements zmc {
    public final byte a;
    public final kd9 b;

    public wc9(kd9 kd9Var, byte b) {
        this.a = b;
        this.b = kd9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        kd9 kd9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = kd9Var.d;
                kd9Var.b.getClass();
                int T = RecyclerView.T(view);
                if (T >= 0 && T < arrayList.size() && (view instanceof id9)) {
                    ((id9) view).f(((bd9) arrayList.get(T)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof id9) {
                    id9 id9Var = (id9) view;
                    hd9 hd9Var = id9Var.b;
                    id9Var.O = false;
                    float f2 = 1.0f;
                    hd9Var.setAlpha(1.0f);
                    if (kd9Var.O0) {
                        float f3 = id9Var.J;
                        if (id9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        hd9Var.setScaleX(f3 * f);
                        float f4 = id9Var.J;
                        if (id9Var.x) {
                            f2 = 0.76f;
                        }
                        hd9Var.setScaleY(f4 * f2);
                        return;
                    }
                    id9Var.c();
                    return;
                }
                return;
        }
    }
}
