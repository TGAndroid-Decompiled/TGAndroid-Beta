package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class xv9 implements j99, l99, vk3 {
    public final SaveToGallerySettingsActivity a;

    public xv9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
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
            cw9 c0 = saveToGallerySettingsActivity.c0();
            c0.a = !c0.a;
            saveToGallerySettingsActivity.d0();
            saveToGallerySettingsActivity.e0();
        } else if (i == saveToGallerySettingsActivity.f) {
            cw9 c02 = saveToGallerySettingsActivity.c0();
            c02.b = !c02.b;
            saveToGallerySettingsActivity.d0();
            saveToGallerySettingsActivity.e0();
        } else if (((zv9) arrayList.get(i)).a == 1) {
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
            bl3 bl3Var = new bl3(bundle);
            bl3Var.E2 = new xv9(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(bl3Var);
        } else if (((zv9) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((zv9) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((zv9) arrayList.get(i)).a == 4) {
            ie ieVar = jk.L(saveToGallerySettingsActivity.getParentActivity(), nd6.M0(2131747608, null), nd6.M0(2131747609, null), nd6.M0(2131751531, null), new j89(saveToGallerySettingsActivity, (byte) 25), null).a;
            ieVar.show();
            ieVar.h();
        }
    }

    @Override
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((mh7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean s(bl3 bl3Var) {
        return false;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }

    @Override
    public final boolean mo22h(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((zv9) arrayList.get(i)).a == 2) {
            bw9 bw9Var = ((zv9) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232112, nd6.M0(2131751213, null), false, null);
            a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232114, nd6.M0(2131751475, null), false, null);
            int i2 = brb.p7;
            c2.d(brb.w0(null, i2, false), brb.w0(null, i2, false));
            m8 N = jk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new af(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new ey4(saveToGallerySettingsActivity, N, bw9Var, (byte) 19));
            return true;
        }
        return false;
    }
}
