package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class zdc implements View.OnClickListener {
    public final byte a;
    public final hec b;

    public zdc(hec hecVar, byte b) {
        this.a = b;
        this.b = hecVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        hec hecVar = this.b;
        switch (b) {
            case 0:
                hecVar.dismiss();
                return;
            case 1:
                hecVar.dismiss();
                return;
            case 2:
                hecVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = hecVar.T1;
                if (charSequence != null) {
                    hecVar.U1.a(charSequence);
                }
                hecVar.dismiss();
                return;
            default:
                final hec hecVar2 = this.b;
                s06 I = s06.I(hecVar2.c, hecVar2.H0, view);
                I.p0 = bm.M(450.0f);
                int i = 0;
                I.t = false;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(hecVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(hecVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < hecVar2.Y1.length; i2++) {
                    if (hecVar2.X1 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hecVar2.T0(I, linearLayout, z, hecVar2.Z1[i2], new ji7(hecVar2, i2, (byte) 29));
                }
                View l8Var = new l8(hecVar2.getContext(), hecVar2.H0);
                l8Var.setTag(2131296439, 1);
                linearLayout.addView(l8Var, h3f.o(-1, 8));
                ArrayList o = hfc.o(null);
                ArrayList n = hfc.n();
                if (!TextUtils.isEmpty(hecVar2.W1)) {
                    hecVar2.T0(I, linearLayout, true, xdc.A0(xdc.F0(hecVar2.W1, null, null, false)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final zec zecVar = (zec) o.get(i3);
                    if (!TextUtils.equals(zecVar.a, hecVar2.W1)) {
                        hecVar2.T0(I, linearLayout, false, zecVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                zec zecVar2 = zecVar;
                                hec hecVar3 = hecVar2;
                                switch (b2) {
                                    case 0:
                                        hecVar3.U0();
                                        String str = zecVar2.a;
                                        hecVar3.W1 = str;
                                        xdc.K0(str);
                                        hecVar3.V0();
                                        return;
                                    default:
                                        hecVar3.U0();
                                        String str2 = zecVar2.a;
                                        hecVar3.W1 = str2;
                                        xdc.K0(str2);
                                        hecVar3.V0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(hecVar2.getContext(), hecVar2.H0);
                l8Var2.setTag(2131296439, 1);
                linearLayout.addView(l8Var2, h3f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final zec zecVar2 = (zec) obj;
                    hecVar2.T0(I, linearLayout, TextUtils.equals(zecVar2.a, hecVar2.W1), zecVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            zec zecVar22 = zecVar2;
                            hec hecVar3 = hecVar2;
                            switch (b2) {
                                case 0:
                                    hecVar3.U0();
                                    String str = zecVar22.a;
                                    hecVar3.W1 = str;
                                    xdc.K0(str);
                                    hecVar3.V0();
                                    return;
                                default:
                                    hecVar3.U0();
                                    String str2 = zecVar22.a;
                                    hecVar3.W1 = str2;
                                    xdc.K0(str2);
                                    hecVar3.V0();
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
