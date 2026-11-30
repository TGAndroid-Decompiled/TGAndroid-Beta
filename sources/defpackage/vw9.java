package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class vw9 implements ga9, ia9, ak3 {
    public final SaveToGallerySettingsActivity a;

    public vw9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            ax9 b0 = saveToGallerySettingsActivity.b0();
            b0.a = !b0.a;
            saveToGallerySettingsActivity.c0();
            saveToGallerySettingsActivity.d0();
        } else if (i == saveToGallerySettingsActivity.f) {
            ax9 b02 = saveToGallerySettingsActivity.b0();
            b02.b = !b02.b;
            saveToGallerySettingsActivity.c0();
            saveToGallerySettingsActivity.d0();
        } else if (((xw9) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("onlySelect", true);
            bundle.putBoolean("checkCanWrite", false);
            int i2 = saveToGallerySettingsActivity.a;
            if (i2 == 2) {
                bundle.putInt("dialogsType", 6);
            } else if (i2 == 4) {
                bundle.putInt("dialogsType", 5);
            } else {
                bundle.putInt("dialogsType", 4);
            }
            bundle.putBoolean("allowGlobalSearch", false);
            gk3 gk3Var = new gk3(bundle);
            gk3Var.E2 = new vw9(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(gk3Var);
        } else if (((xw9) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((xw9) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((xw9) arrayList.get(i)).a == 4) {
            id idVar = jj.L(saveToGallerySettingsActivity.getParentActivity(), xd6.M0(2131747632, null), xd6.M0(2131747633, null), xd6.M0(2131751555, null), new j99(saveToGallerySettingsActivity, (byte) 24), null).a;
            idVar.show();
            idVar.h();
        }
    }

    @Override
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((th7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final boolean s(gk3 gk3Var) {
        return false;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void m(View view, float f, float f2) {
    }

    @Override
    public final boolean mo20h(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((xw9) arrayList.get(i)).a == 2) {
            zw9 zw9Var = ((xw9) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232114, xd6.M0(2131751237, null), false, null);
            a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232116, xd6.M0(2131751499, null), false, null);
            int i2 = xrb.p7;
            c2.d(xrb.w0(null, i2, false), xrb.w0(null, i2, false));
            m8 N = jj.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new ae(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new dy4(saveToGallerySettingsActivity, N, zw9Var, (byte) 19));
            return true;
        }
        return false;
    }
}
