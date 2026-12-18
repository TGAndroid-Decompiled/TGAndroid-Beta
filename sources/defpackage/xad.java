package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class xad extends dy7 {
    public final ViewGroup V1;
    public final View[] W1;
    public final Context X1;

    public xad(Context context, ViewGroup viewGroup, f6c f6cVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, f6cVar);
        this.V1 = viewGroup2;
        this.W1 = viewArr;
        this.X1 = context2;
    }

    @Override
    public final void J0(float f) {
        super.J0(f);
        if (this.V1 instanceof p3d) {
            this.t0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override
    public final boolean P0() {
        return !(this.V1 instanceof p3d);
    }

    @Override
    public final int T0() {
        return j6c.u0(j6c.X5, this.K0);
    }

    @Override
    public final void show() {
        super.show();
        if (this.V1 instanceof p3d) {
            View[] viewArr = this.W1;
            if (viewArr[0] == null) {
                jla jlaVar = new jla(this, this.X1);
                viewArr[0] = jlaVar;
                this.b.addView(jlaVar, 0, zdf.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.m1.setPadding(0, 0, 0, 0);
        }
    }
}
