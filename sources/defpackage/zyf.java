package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class zyf extends ep7 {
    public final ViewGroup V1;
    public final View[] W1;
    public final Context X1;

    public zyf(Context context, ViewGroup viewGroup, wue wueVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, wueVar);
        this.V1 = viewGroup2;
        this.W1 = viewArr;
        this.X1 = context2;
    }

    @Override
    public final void K0(float f) {
        super.K0(f);
        if (this.V1 instanceof urf) {
            this.t0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override
    public final boolean Q0() {
        return !(this.V1 instanceof urf);
    }

    @Override
    public final int U0() {
        return ave.u0(ave.X5, this.K0);
    }

    @Override
    public final void show() {
        super.show();
        if (this.V1 instanceof urf) {
            View[] viewArr = this.W1;
            if (viewArr[0] == null) {
                i8a i8aVar = new i8a(this, this.X1);
                viewArr[0] = i8aVar;
                this.b.addView(i8aVar, 0, g2i.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.m1.setPadding(0, 0, 0, 0);
        }
    }
}
