package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class z6d extends d6 {
    public final WallpapersListActivity a;

    public z6d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        cva cvaVar;
        cva cvaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            cvaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (cvaVar.M()) {
                longSparseArray.clear();
                cvaVar2 = ((e) wallpapersListActivity).simpleActionBar;
                cvaVar2.L();
                wallpapersListActivity.J0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = ii6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                de deVar = alertDialog$Builder.a;
                deVar.S = G;
                deVar.U = ii6.a0("DeleteChatBackgroundsAlert", null, 2131751513, new Object[0]);
                alertDialog$Builder.j(ii6.M0(2131751557, null), new y6d(this));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                wallpapersListActivity.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    gzb.X(textView, eyb.k7, null);
                }
            }
        } else if (i == 3) {
            om3 om3Var = new om3(jo4.j(3, "onlySelect", "dialogsType", true));
            om3Var.E2 = new y6d(this);
            wallpapersListActivity.presentFragment(om3Var);
        }
    }
}
