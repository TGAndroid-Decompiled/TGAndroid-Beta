package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class xx9 implements ib9, kb9, sk3 {
    public final SaveToGallerySettingsActivity a;

    public xx9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            cy9 b0 = saveToGallerySettingsActivity.b0();
            b0.a = !b0.a;
            saveToGallerySettingsActivity.c0();
            saveToGallerySettingsActivity.d0();
        } else if (i == saveToGallerySettingsActivity.f) {
            cy9 b02 = saveToGallerySettingsActivity.b0();
            b02.b = !b02.b;
            saveToGallerySettingsActivity.c0();
            saveToGallerySettingsActivity.d0();
        } else if (((zx9) arrayList.get(i)).a == 1) {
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
            yk3 yk3Var = new yk3(bundle);
            yk3Var.E2 = new xx9(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(yk3Var);
        } else if (((zx9) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((zx9) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((zx9) arrayList.get(i)).a == 4) {
            hd hdVar = ij.L(saveToGallerySettingsActivity.getParentActivity(), ve6.M0(2131747632, null), ve6.M0(2131747633, null), ve6.M0(2131751555, null), new ba9(saveToGallerySettingsActivity, (byte) 26), null).a;
            hdVar.show();
            hdVar.h();
        }
    }

    @Override
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, w4c w4cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((ui7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean s(yk3 yk3Var) {
        return false;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l(float f) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }

    @Override
    public final boolean mo23h(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((zx9) arrayList.get(i)).a == 2) {
            by9 by9Var = ((zx9) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232114, ve6.M0(2131751237, null), false, null);
            a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232116, ve6.M0(2131751499, null), false, null);
            int i2 = ctb.p7;
            c2.d(ctb.w0(null, i2, false), ctb.w0(null, i2, false));
            m8 N = ij.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new zd(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new az4(saveToGallerySettingsActivity, N, by9Var, (byte) 19));
            return true;
        }
        return false;
    }
}
