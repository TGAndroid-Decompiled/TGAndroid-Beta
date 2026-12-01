package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class w8c implements View.OnClickListener {
    public final byte a;
    public final e9c b;

    public w8c(e9c e9cVar, byte b) {
        this.a = b;
        this.b = e9cVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        e9c e9cVar = this.b;
        switch (b) {
            case 0:
                e9cVar.dismiss();
                return;
            case 1:
                e9cVar.dismiss();
                return;
            case 2:
                e9cVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = e9cVar.T1;
                if (charSequence != null) {
                    e9cVar.U1.a(charSequence);
                }
                e9cVar.dismiss();
                return;
            default:
                final e9c e9cVar2 = this.b;
                ix5 I = ix5.I(e9cVar2.c, e9cVar2.H0, view);
                I.i0 = gl.M(450.0f);
                int i = 0;
                I.t = false;
                I.j0 = true;
                ScrollView scrollView = new ScrollView(e9cVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(e9cVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < e9cVar2.Y1.length; i2++) {
                    if (e9cVar2.X1 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    e9cVar2.T0(I, linearLayout, z, e9cVar2.Z1[i2], new zh7(e9cVar2, i2, (byte) 23));
                }
                View j8Var = new j8(e9cVar2.getContext(), e9cVar2.H0);
                j8Var.setTag(2131296439, 1);
                linearLayout.addView(j8Var, uxe.o(-1, 8));
                ArrayList n = dac.n(null);
                ArrayList m = dac.m();
                if (!TextUtils.isEmpty(e9cVar2.W1)) {
                    e9cVar2.T0(I, linearLayout, true, u8c.z0(u8c.E0(e9cVar2.W1, null, null)), null);
                }
                int size = n.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final w9c w9cVar = (w9c) n.get(i3);
                    if (!TextUtils.equals(w9cVar.a, e9cVar2.W1)) {
                        e9cVar2.T0(I, linearLayout, false, w9cVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                w9c w9cVar2 = w9cVar;
                                e9c e9cVar3 = e9cVar2;
                                switch (b2) {
                                    case 0:
                                        e9cVar3.U0();
                                        String str = w9cVar2.a;
                                        e9cVar3.W1 = str;
                                        u8c.J0(str);
                                        e9cVar3.V0();
                                        return;
                                    default:
                                        e9cVar3.U0();
                                        String str2 = w9cVar2.a;
                                        e9cVar3.W1 = str2;
                                        u8c.J0(str2);
                                        e9cVar3.V0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(e9cVar2.getContext(), e9cVar2.H0);
                j8Var2.setTag(2131296439, 1);
                linearLayout.addView(j8Var2, uxe.o(-1, 8));
                int size2 = m.size();
                while (i < size2) {
                    Object obj = m.get(i);
                    i++;
                    final w9c w9cVar2 = (w9c) obj;
                    e9cVar2.T0(I, linearLayout, TextUtils.equals(w9cVar2.a, e9cVar2.W1), w9cVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            w9c w9cVar22 = w9cVar2;
                            e9c e9cVar3 = e9cVar2;
                            switch (b2) {
                                case 0:
                                    e9cVar3.U0();
                                    String str = w9cVar22.a;
                                    e9cVar3.W1 = str;
                                    u8c.J0(str);
                                    e9cVar3.V0();
                                    return;
                                default:
                                    e9cVar3.U0();
                                    String str2 = w9cVar22.a;
                                    e9cVar3.W1 = str2;
                                    u8c.J0(str2);
                                    e9cVar3.V0();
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
