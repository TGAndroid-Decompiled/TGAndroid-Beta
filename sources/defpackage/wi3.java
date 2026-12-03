package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class wi3 implements View.OnClickListener {
    public final byte a;
    public final sl3 b;

    public wi3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override
    public final void onClick(View view) {
        hk3 hk3Var;
        hk3 hk3Var2;
        ArrayList arrayList;
        CharSequence charSequence;
        int i = 0;
        switch (this.a) {
            case 0:
                sl3 sl3Var = this.b;
                sl3Var.k5(true, false, true, false);
                sl3Var.Z.b(true);
                pl.f3(new qi3(sl3Var, (byte) 24), 100L);
                return;
            case 1:
                sl3 sl3Var2 = this.b;
                if (sl3Var2.H0 && (hk3Var = sl3Var2.F0) != null && !hk3Var.g()) {
                    sl3Var2.R4(true, true);
                    return;
                } else {
                    sl3Var2.l5();
                    return;
                }
            case 2:
                sl3 sl3Var3 = this.b;
                if (sl3Var3.H0 && (hk3Var2 = sl3Var3.F0) != null && !hk3Var2.g()) {
                    sl3Var3.R4(true, true);
                    return;
                } else {
                    sl3Var3.l5();
                    return;
                }
            case 3:
                sl3 sl3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", sl3Var4.a3);
                sl3Var4.presentFragment(new zp2(bundle));
                return;
            case 4:
                sl3 sl3Var5 = this.b;
                ArrayList arrayList2 = sl3Var5.K2;
                if (sl3Var5.E2 != null && !arrayList2.isEmpty()) {
                    sl3Var5.O2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(oj7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    sl3Var5.E2.r(sl3Var5, arrayList3, sl3Var5.D1.getFieldText(), false, sl3Var5.L2, sl3Var5.M2, sl3Var5.N2, null);
                    return;
                }
                return;
            case 5:
                this.b.A3(true);
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                sl3 sl3Var6 = this.b;
                sl3Var6.A0.setIsEditing(false);
                sl3Var6.d5(false);
                return;
            case 8:
                sl3 sl3Var7 = this.b;
                sl3Var7.showDialog(new dq8((e) sl3Var7, 2, true));
                return;
            case 9:
                sl3 sl3Var8 = this.b;
                sl3Var8.getContactsController().B();
                sl3Var8.f5();
                return;
            case 10:
                this.b.E4(view);
                return;
            case 11:
                sl3 sl3Var9 = this.b;
                if (sl3Var9.z3() && (arrayList = sl3Var9.F2) != null && !arrayList.isEmpty() && sl3Var9.getParentActivity() != null) {
                    ms6 ms6Var = (ms6) sl3Var9.F2.get(0);
                    ak3 ak3Var = sl3Var9.D1;
                    if (ak3Var != null) {
                        charSequence = ak3Var.getFieldText();
                    } else {
                        charSequence = ms6Var.a;
                    }
                    ArrayList arrayList4 = sl3Var9.F2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((ms6) obj).a = charSequence;
                    }
                    PhotoViewer.r0().T1(null, sl3Var9, sl3Var9.getResourceProvider());
                    PhotoViewer.r0().v7 = true;
                    PhotoViewer.r0().w7 = charSequence;
                    ArrayList arrayList5 = new ArrayList(sl3Var9.F2);
                    boolean[] zArr = new boolean[sl3Var9.F2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.r0().o1(arrayList5, 0, 0, false, new vk3(sl3Var9, zArr), null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.f4 = true;
                    CheckBox checkBox = r0.O0;
                    if (checkBox != null) {
                        checkBox.setVisibility(8);
                    }
                    PhotoViewer.CounterView counterView = r0.P0;
                    if (counterView != null) {
                        counterView.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                this.b.h4();
                return;
            case 13:
                this.b.m4();
                return;
            case 14:
                this.b.o4();
                return;
            case 15:
                sl3 sl3Var10 = this.b;
                sl3Var10.showDialog((ly0) rj.l(sl3Var10.getParentActivity(), qf6.M0(2131751195, null), qf6.M0(2131751200, null), null, new ri3(sl3Var10, (byte) 1), new qi3(sl3Var10, (byte) 6), false, false, sl3Var10.getResourceProvider()).a);
                return;
            case 16:
                this.b.r4();
                return;
            case 17:
                this.b.s4();
                return;
            case 18:
                sl3 sl3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.k0 = true;
                sl3Var11.presentFragment(premiumPreviewFragment);
                pl.f3(new qi3(sl3Var11, (byte) 20), 250L);
                return;
            case 19:
                this.b.i4();
                return;
            case 20:
                this.b.G4();
                return;
            case 21:
                sl3 sl3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.k0 = true;
                sl3Var12.presentFragment(premiumPreviewFragment2);
                pl.f3(new qi3(sl3Var12, (byte) 3), 250L);
                return;
            case 22:
                sl3 sl3Var13 = this.b;
                sl3Var13.presentFragment(new y71());
                pl.f3(new qi3(sl3Var13, (byte) 1), 250L);
                return;
            case 23:
                this.b.F4();
                return;
            case 24:
                this.b.v4();
                return;
            case 25:
                this.b.j4();
                return;
            case 26:
                sl3 sl3Var14 = this.b;
                l11.u(sl3Var14.getParentActivity(), sl3Var14.getMessagesController().n4.y2.f);
                return;
            case 27:
                this.b.k4();
                return;
            default:
                this.b.P3();
                return;
        }
    }
}
