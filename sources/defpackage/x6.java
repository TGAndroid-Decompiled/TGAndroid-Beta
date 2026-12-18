package defpackage;

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class x6 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public x6(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        ui7 ui7Var;
        boolean z;
        int i;
        int i2;
        byte b = this.a;
        boolean z2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (t7Var.y() && z2) {
                    if (!t7Var.a0) {
                        t7Var.a0 = true;
                        t7Var.r();
                    } else {
                        return;
                    }
                }
                s6 s6Var = t7Var.c;
                if (s6Var != null) {
                    s6Var.n(((Integer) view.getTag()).intValue());
                    return;
                }
                o7 o7Var = t7Var.T;
                if (o7Var != null) {
                    o7Var.g(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.j9;
                ox1 ox1Var = chatActivityEnterView.r6;
                chatActivityEnterView.Q0 = System.currentTimeMillis();
                boolean G1 = chatActivityEnterView.G1();
                if (!z2 && (ui7Var = chatActivityEnterView.P0) != null) {
                    ui7Var.f(!G1);
                    chatActivityEnterView.P0 = null;
                    return;
                }
                chatActivityEnterView.q6 = !G1;
                cm.r(ox1Var);
                cm.g3(ox1Var, 500L);
                return;
            case 2:
                d42 d42Var = (d42) obj;
                e eVar = d42Var.n1;
                if (d42Var.c2 != 0) {
                    d42Var.g3.n0();
                    d42Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                ap8 ap8Var = new ap8(hashMap, arrayList, 0, true, (zw1) eVar);
                p32 p32Var = new p32(d42Var, hashMap, arrayList);
                so8 so8Var = ap8Var.a;
                so8Var.w0 = p32Var;
                so8 so8Var2 = ap8Var.b;
                so8Var2.w0 = p32Var;
                so8Var.x0 = new kn4(ap8Var);
                so8Var2.x0 = new kf8(ap8Var, (byte) 3);
                int i3 = d42Var.Z2;
                boolean z3 = d42Var.a3;
                so8Var.r0(i3, z3);
                so8Var2.r0(i3, z3);
                if (z2) {
                    eVar.showAsSheet(ap8Var);
                } else {
                    eVar.presentFragment(ap8Var);
                }
                d42Var.dismiss();
                return;
            case 3:
                y6c y6cVar = (y6c) obj;
                for (int i4 = 0; i4 < 2; i4++) {
                    ud2 ud2Var = ((ud2[]) y6cVar.b)[i4];
                    td2 td2Var = (td2) ud2Var.d;
                    if (ud2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    td2Var.a(z, true);
                }
                hwa.l1 = z2;
                SharedPreferences.Editor edit = ep7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", hwa.l1);
                edit.apply();
                v18.e().k(3, Boolean.TRUE);
                return;
            case 4:
                th6 th6Var = (th6) obj;
                if (!z2) {
                    f3c f3cVar = th6Var.n;
                    if (f3cVar != null && f3cVar.e.h) {
                        int i5 = -th6Var.Q;
                        th6Var.Q = i5;
                        cm.D3(i5, f3cVar, null);
                        return;
                    }
                    f3c f3cVar2 = (f3c) view;
                    boolean z4 = f3cVar2.e.h;
                    f3cVar2.setChecked(!z4);
                    th6Var.l0(z4);
                    f3c f3cVar3 = th6Var.n;
                    if (f3cVar3 != null) {
                        if (f3cVar2.e.h) {
                            f3cVar3.setChecked(false);
                            th6Var.n.setCheckBoxIcon(2131232543);
                            th6Var.r.setVisibility(8);
                            return;
                        } else if (th6Var.e == null) {
                            f3cVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                xl8 xl8Var = (xl8) obj;
                boolean z5 = !z2;
                ep7 s1 = ep7.s1(xl8Var.g2);
                if (s1.W3 != z5) {
                    SharedPreferences.Editor edit2 = s1.d4.edit();
                    s1.W3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(213, new Object[0]);
                }
                d51 d51Var = new d51(xl8Var.G0, xl8Var.f0);
                if (!z2) {
                    i = 2131744028;
                } else {
                    i = 2131744031;
                }
                String M0 = on6.M0(i, null);
                if (!z2) {
                    i2 = 2131744029;
                } else {
                    i2 = 2131744032;
                }
                d51Var.I(2131623982, M0, on6.M0(i2, null)).j();
                sl8 sl8Var = xl8Var.X0;
                if (sl8Var != null) {
                    sl8Var.a();
                    return;
                }
                return;
            default:
                sl8 sl8Var2 = (sl8) obj;
                wl6 wl6Var = wl6.Q;
                if (wl6Var != null) {
                    wl6Var.D(!z2);
                }
                sl8 sl8Var3 = sl8Var2.x.X0;
                if (sl8Var3 != null) {
                    sl8Var3.a();
                    return;
                }
                return;
        }
    }
}
