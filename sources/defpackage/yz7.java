package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class yz7 implements View.OnClickListener {
    public final byte a;
    public final b08 b;

    public yz7(b08 b08Var, byte b) {
        this.a = b;
        this.b = b08Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        b08 b08Var = this.b;
        switch (b) {
            case 0:
                TextView textView = b08Var.q1;
                sy5 I = sy5.I(b08Var.c, b08Var.H0, textView);
                int[] iArr = b08.v1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == b08Var.t1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new ej7(b08Var, i2, (byte) 7), fg6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                b08Var.w0(textView, I, true);
                return;
            case 1:
                b08 b08Var2 = this.b;
                g61 g61Var = b08Var2.r1;
                if (g61Var.e0 && !g61Var.R) {
                    if (qh7.s1(b08Var2.a).x2()) {
                        i5.b(b08Var2.a);
                        return;
                    }
                    ul.v1(b08Var2.n1);
                    long j = b08Var2.s1;
                    int i3 = b08Var2.t1;
                    g61Var.setLoading(true);
                    int i4 = b08Var2.a;
                    String str = b08Var2.h1.slug;
                    vr7 vr7Var = new vr7(b08Var2, j, i3, (byte) 1);
                    HashMap hashMap = jz7.a;
                    vea.B(i4);
                    long D = vea.D();
                    gk7 a0 = gk7.a0(i4);
                    a0.a.b(new ce2(a0, D, str, j, i3, vr7Var));
                    return;
                }
                return;
            default:
                wyc.O0(b08Var.a, b08Var.H0, b08Var.getContext());
                return;
        }
    }
}
