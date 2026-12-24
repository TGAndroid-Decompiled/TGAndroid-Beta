package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class x3a implements qh9, sh9, im3 {
    public final SaveToGallerySettingsActivity a;

    public x3a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            c4a c0 = saveToGallerySettingsActivity.c0();
            c0.a = !c0.a;
            saveToGallerySettingsActivity.d0();
            saveToGallerySettingsActivity.e0();
        } else if (i == saveToGallerySettingsActivity.f) {
            c4a c02 = saveToGallerySettingsActivity.c0();
            c02.b = !c02.b;
            saveToGallerySettingsActivity.d0();
            saveToGallerySettingsActivity.e0();
        } else if (((z3a) arrayList.get(i)).a == 1) {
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
            om3 om3Var = new om3(bundle);
            om3Var.E2 = new x3a(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(om3Var);
        } else if (((z3a) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((z3a) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((z3a) arrayList.get(i)).a == 4) {
            de deVar = dk.L(saveToGallerySettingsActivity.getParentActivity(), wi6.M0(2131747506, null), wi6.M0(2131747507, null), wi6.M0(2131751554, null), new gx9(saveToGallerySettingsActivity, (byte) 9), null).a;
            deVar.show();
            deVar.i();
        }
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((dn7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean t(om3 om3Var) {
        return false;
    }

    @Override
    public final boolean v(View view) {
        return false;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void m(float f) {
    }

    @Override
    public final void s(View view, float f, float f2) {
    }

    @Override
    public final boolean mo14f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((z3a) arrayList.get(i)).a == 2) {
            b4a b4aVar = ((z3a) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232120, wi6.M0(2131751236, null), false, null);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232122, wi6.M0(2131751498, null), false, null);
            int i2 = p0c.j7;
            c2.d(p0c.v0(null, i2, false), p0c.v0(null, i2, false));
            o8 N = dk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new ue(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new p25(saveToGallerySettingsActivity, N, b4aVar, (byte) 19));
            return true;
        }
        return false;
    }
}
