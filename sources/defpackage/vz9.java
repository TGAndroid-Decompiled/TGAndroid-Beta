package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class vz9 implements id9, kd9, ll3 {
    public final SaveToGallerySettingsActivity a;

    public vz9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            a0a c0 = saveToGallerySettingsActivity.c0();
            c0.a = !c0.a;
            saveToGallerySettingsActivity.d0();
            saveToGallerySettingsActivity.e0();
        } else if (i == saveToGallerySettingsActivity.f) {
            a0a c02 = saveToGallerySettingsActivity.c0();
            c02.b = !c02.b;
            saveToGallerySettingsActivity.d0();
            saveToGallerySettingsActivity.e0();
        } else if (((xz9) arrayList.get(i)).a == 1) {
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
            rl3 rl3Var = new rl3(bundle);
            rl3Var.E2 = new vz9(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(rl3Var);
        } else if (((xz9) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((xz9) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((xz9) arrayList.get(i)).a == 4) {
            qd qdVar = rj.L(saveToGallerySettingsActivity.getParentActivity(), ag6.M0(2131747587, null), ag6.M0(2131747588, null), ag6.M0(2131751555, null), new ax9(saveToGallerySettingsActivity, (byte) 2), null).a;
            qdVar.show();
            qdVar.h();
        }
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((zj7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    @Override
    public final void k() {
    }

    @Override
    public final void l(float f) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }

    @Override
    public final boolean mo11f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((xz9) arrayList.get(i)).a == 2) {
            zz9 zz9Var = ((xz9) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            b8 c = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232114, ag6.M0(2131751237, null), false, null);
            b8 c2 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232116, ag6.M0(2131751499, null), false, null);
            int i2 = lvb.p7;
            c2.d(lvb.w0(null, i2, false), lvb.w0(null, i2, false));
            n8 N = rj.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new ie(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new d05(saveToGallerySettingsActivity, N, zz9Var, (byte) 19));
            return true;
        }
        return false;
    }
}
