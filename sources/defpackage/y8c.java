package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class y8c implements View.OnClickListener {
    public final byte a;
    public final g9c b;

    public y8c(g9c g9cVar, byte b) {
        this.a = b;
        this.b = g9cVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        g9c g9cVar = this.b;
        switch (b) {
            case 0:
                g9cVar.dismiss();
                return;
            case 1:
                g9cVar.dismiss();
                return;
            case 2:
                g9cVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = g9cVar.T1;
                if (charSequence != null) {
                    g9cVar.U1.a(charSequence);
                }
                g9cVar.dismiss();
                return;
            default:
                final g9c g9cVar2 = this.b;
                hx5 I = hx5.I(g9cVar2.c, g9cVar2.H0, view);
                I.i0 = gl.M(450.0f);
                int i = 0;
                I.t = false;
                I.j0 = true;
                ScrollView scrollView = new ScrollView(g9cVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(g9cVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < g9cVar2.Y1.length; i2++) {
                    if (g9cVar2.X1 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    g9cVar2.T0(I, linearLayout, z, g9cVar2.Z1[i2], new xh7(g9cVar2, i2, (byte) 23));
                }
                View j8Var = new j8(g9cVar2.getContext(), g9cVar2.H0);
                j8Var.setTag(2131296439, 1);
                linearLayout.addView(j8Var, vxe.o(-1, 8));
                ArrayList n = gac.n(null);
                ArrayList m = gac.m();
                if (!TextUtils.isEmpty(g9cVar2.W1)) {
                    g9cVar2.T0(I, linearLayout, true, w8c.z0(w8c.E0(g9cVar2.W1, null, null)), null);
                }
                int size = n.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final z9c z9cVar = (z9c) n.get(i3);
                    if (!TextUtils.equals(z9cVar.a, g9cVar2.W1)) {
                        g9cVar2.T0(I, linearLayout, false, z9cVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                z9c z9cVar2 = z9cVar;
                                g9c g9cVar3 = g9cVar2;
                                switch (b2) {
                                    case 0:
                                        g9cVar3.U0();
                                        String str = z9cVar2.a;
                                        g9cVar3.W1 = str;
                                        w8c.J0(str);
                                        g9cVar3.V0();
                                        return;
                                    default:
                                        g9cVar3.U0();
                                        String str2 = z9cVar2.a;
                                        g9cVar3.W1 = str2;
                                        w8c.J0(str2);
                                        g9cVar3.V0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(g9cVar2.getContext(), g9cVar2.H0);
                j8Var2.setTag(2131296439, 1);
                linearLayout.addView(j8Var2, vxe.o(-1, 8));
                int size2 = m.size();
                while (i < size2) {
                    Object obj = m.get(i);
                    i++;
                    final z9c z9cVar2 = (z9c) obj;
                    g9cVar2.T0(I, linearLayout, TextUtils.equals(z9cVar2.a, g9cVar2.W1), z9cVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            z9c z9cVar22 = z9cVar2;
                            g9c g9cVar3 = g9cVar2;
                            switch (b2) {
                                case 0:
                                    g9cVar3.U0();
                                    String str = z9cVar22.a;
                                    g9cVar3.W1 = str;
                                    w8c.J0(str);
                                    g9cVar3.V0();
                                    return;
                                default:
                                    g9cVar3.U0();
                                    String str2 = z9cVar22.a;
                                    g9cVar3.W1 = str2;
                                    w8c.J0(str2);
                                    g9cVar3.V0();
                                    return;
                            }
                        }
                    });
                }
                I.c0();
                return;
        }
    }
}
