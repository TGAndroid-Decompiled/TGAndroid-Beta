package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class w98 implements View.OnClickListener {
    public final byte a;
    public final z98 b;

    public w98(z98 z98Var, byte b) {
        this.a = b;
        this.b = z98Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        z98 z98Var = this.b;
        switch (b) {
            case 0:
                TextView textView = z98Var.t1;
                y66 I = y66.I(z98Var.c, z98Var.K0, textView);
                int[] iArr = z98.y1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == z98Var.w1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new xr7(z98Var, i2, (byte) 7), qo6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                z98Var.x0(textView, I, true);
                return;
            case 1:
                z98 z98Var2 = this.b;
                z71 z71Var = z98Var2.u1;
                if (z71Var.h0 && !z71Var.U) {
                    if (kq7.w1(z98Var2.a).B2()) {
                        i5.b(z98Var2.a);
                        return;
                    }
                    an.x1(z98Var2.q1);
                    long j = z98Var2.v1;
                    int i3 = z98Var2.w1;
                    z71Var.setLoading(true);
                    int i4 = z98Var2.a;
                    String str = z98Var2.k1.slug;
                    c18 c18Var = new c18(z98Var2, j, i3, (byte) 1);
                    HashMap hashMap = b98.a;
                    wpa.B(i4);
                    long D = wpa.D();
                    at7 b0 = at7.b0(i4);
                    b0.a.b(new jg2(b0, D, str, j, i3, c18Var));
                    return;
                }
                return;
            default:
                pxe.Y0(z98Var.a, z98Var.K0, z98Var.getContext());
                return;
        }
    }
}
