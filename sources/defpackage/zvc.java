package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class zvc extends lp7 {
    public final ViewGroup S1;
    public final View[] T1;
    public final Context U1;

    public zvc(Context context, ViewGroup viewGroup, rtb rtbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, rtbVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof voc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override
    public final boolean P0() {
        return !(this.S1 instanceof voc);
    }

    @Override
    public final int T0() {
        return wtb.v0(wtb.d6, this.H0);
    }

    @Override
    public final void show() {
        super.show();
        if (this.S1 instanceof voc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                x9a x9aVar = new x9a(this, this.U1);
                viewArr[0] = x9aVar;
                this.b.addView(x9aVar, 0, sye.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
