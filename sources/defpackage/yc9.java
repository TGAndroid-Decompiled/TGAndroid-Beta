package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class yc9 implements cnc {
    public final byte a;
    public final md9 b;

    public yc9(md9 md9Var, byte b) {
        this.a = b;
        this.b = md9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        md9 md9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = md9Var.d;
                md9Var.b.getClass();
                int T = RecyclerView.T(view);
                if (T >= 0 && T < arrayList.size() && (view instanceof kd9)) {
                    ((kd9) view).f(((dd9) arrayList.get(T)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof kd9) {
                    kd9 kd9Var = (kd9) view;
                    jd9 jd9Var = kd9Var.b;
                    kd9Var.O = false;
                    float f2 = 1.0f;
                    jd9Var.setAlpha(1.0f);
                    if (md9Var.O0) {
                        float f3 = kd9Var.J;
                        if (kd9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        jd9Var.setScaleX(f3 * f);
                        float f4 = kd9Var.J;
                        if (kd9Var.x) {
                            f2 = 0.76f;
                        }
                        jd9Var.setScaleY(f4 * f2);
                        return;
                    }
                    kd9Var.c();
                    return;
                }
                return;
        }
    }
}
