package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class xoc implements View.OnClickListener {
    public final byte a;
    public final gpc b;

    public xoc(gpc gpcVar, byte b) {
        this.a = b;
        this.b = gpcVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        gpc gpcVar = this.b;
        switch (b) {
            case 0:
                gpcVar.dismiss();
                return;
            case 1:
                gpcVar.dismiss();
                return;
            case 2:
                gpcVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = gpcVar.W1;
                if (charSequence != null) {
                    gpcVar.X1.a(charSequence);
                }
                gpcVar.dismiss();
                return;
            default:
                final gpc gpcVar2 = this.b;
                g76 I = g76.I(gpcVar2.c, gpcVar2.K0, view);
                I.p0 = cn.M(450.0f);
                int i = 0;
                I.t = false;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(gpcVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(gpcVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < gpcVar2.b2.length; i2++) {
                    if (gpcVar2.a2 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    gpcVar2.U0(I, linearLayout, z, gpcVar2.c2[i2], new ds7(gpcVar2, i2, (byte) 29));
                }
                View l8Var = new l8(gpcVar2.getContext(), gpcVar2.K0);
                l8Var.setTag(2131296439, 1);
                linearLayout.addView(l8Var, mgf.o(-1, 8));
                ArrayList o = hqc.o(null);
                ArrayList n = hqc.n();
                if (!TextUtils.isEmpty(gpcVar2.Z1)) {
                    gpcVar2.U0(I, linearLayout, true, voc.B0(voc.G0(gpcVar2.Z1, null, null)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final zpc zpcVar = (zpc) o.get(i3);
                    if (!TextUtils.equals(zpcVar.a, gpcVar2.Z1)) {
                        gpcVar2.U0(I, linearLayout, false, zpcVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                zpc zpcVar2 = zpcVar;
                                gpc gpcVar3 = gpcVar2;
                                switch (b2) {
                                    case 0:
                                        gpcVar3.V0();
                                        String str = zpcVar2.a;
                                        gpcVar3.Z1 = str;
                                        voc.L0(str);
                                        gpcVar3.W0();
                                        return;
                                    default:
                                        gpcVar3.V0();
                                        String str2 = zpcVar2.a;
                                        gpcVar3.Z1 = str2;
                                        voc.L0(str2);
                                        gpcVar3.W0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(gpcVar2.getContext(), gpcVar2.K0);
                l8Var2.setTag(2131296439, 1);
                linearLayout.addView(l8Var2, mgf.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final zpc zpcVar2 = (zpc) obj;
                    gpcVar2.U0(I, linearLayout, TextUtils.equals(zpcVar2.a, gpcVar2.Z1), zpcVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            zpc zpcVar22 = zpcVar2;
                            gpc gpcVar3 = gpcVar2;
                            switch (b2) {
                                case 0:
                                    gpcVar3.V0();
                                    String str = zpcVar22.a;
                                    gpcVar3.Z1 = str;
                                    voc.L0(str);
                                    gpcVar3.W0();
                                    return;
                                default:
                                    gpcVar3.V0();
                                    String str2 = zpcVar22.a;
                                    gpcVar3.Z1 = str2;
                                    voc.L0(str2);
                                    gpcVar3.W0();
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
