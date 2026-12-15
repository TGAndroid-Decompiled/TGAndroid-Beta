package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class y1a implements pf9, rf9, hm3 {
    public final SaveToGallerySettingsActivity a;

    public y1a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            d2a d0 = saveToGallerySettingsActivity.d0();
            d0.a = !d0.a;
            saveToGallerySettingsActivity.e0();
            saveToGallerySettingsActivity.f0();
        } else if (i == saveToGallerySettingsActivity.f) {
            d2a d02 = saveToGallerySettingsActivity.d0();
            d02.b = !d02.b;
            saveToGallerySettingsActivity.e0();
            saveToGallerySettingsActivity.f0();
        } else if (((a2a) arrayList.get(i)).a == 1) {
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
            nm3 nm3Var = new nm3(bundle);
            nm3Var.E2 = new y1a(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(nm3Var);
        } else if (((a2a) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((a2a) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((a2a) arrayList.get(i)).a == 4) {
            de deVar = dk.L(saveToGallerySettingsActivity.getParentActivity(), fi6.M0(2131747555, null), fi6.M0(2131747556, null), fi6.M0(2131751557, null), new fv9(saveToGallerySettingsActivity, (byte) 9), null).a;
            deVar.show();
            deVar.i();
        }
    }

    @Override
    public final boolean r(nm3 nm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, s9c s9cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((vl7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean u(nm3 nm3Var) {
        return false;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void l(View view, float f, float f2) {
    }

    @Override
    public final boolean mo23g(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((a2a) arrayList.get(i)).a == 2) {
            c2a c2aVar = ((a2a) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232116, fi6.M0(2131751239, null), false, null);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232118, fi6.M0(2131751501, null), false, null);
            int i2 = vxb.j7;
            c2.d(vxb.v0(null, i2, false), vxb.v0(null, i2, false));
            o8 N = dk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new ue(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new rx4(saveToGallerySettingsActivity, N, c2aVar, (byte) 20));
            return true;
        }
        return false;
    }
}
