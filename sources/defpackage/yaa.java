package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class yaa implements do9, fo9, tp3 {
    public final SaveToGallerySettingsActivity a;

    public yaa(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            dba k0 = saveToGallerySettingsActivity.k0();
            k0.a = !k0.a;
            saveToGallerySettingsActivity.l0();
            saveToGallerySettingsActivity.m0();
        } else if (i == saveToGallerySettingsActivity.f) {
            dba k02 = saveToGallerySettingsActivity.k0();
            k02.b = !k02.b;
            saveToGallerySettingsActivity.l0();
            saveToGallerySettingsActivity.m0();
        } else if (((aba) arrayList.get(i)).a == 1) {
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
            zp3 zp3Var = new zp3(bundle);
            zp3Var.H2 = new yaa(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(zp3Var);
        } else if (((aba) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((aba) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((aba) arrayList.get(i)).a == 4) {
            df dfVar = dl.L(saveToGallerySettingsActivity.getParentActivity(), qo6.M0(2131747478, null), qo6.M0(2131747479, null), qo6.M0(2131751521, null), new ay9(saveToGallerySettingsActivity, (byte) 16), null).a;
            dfVar.show();
            dfVar.i();
        }
    }

    @Override
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((zs7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final boolean w(zp3 zp3Var) {
        return false;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }

    @Override
    public final boolean mo9d(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((aba) arrayList.get(i)).a == 2) {
            cba cbaVar = ((aba) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232121, qo6.M0(2131751203, null), false, null);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232123, qo6.M0(2131751465, null), false, null);
            int i2 = ord.j7;
            c2.d(ord.v0(null, i2, false), ord.v0(null, i2, false));
            o8 N = dl.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new vf(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new l75(saveToGallerySettingsActivity, N, cbaVar, (byte) 19));
            return true;
        }
        return false;
    }
}
