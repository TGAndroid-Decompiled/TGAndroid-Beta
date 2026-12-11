package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class y6b extends pf9 {
    public final byte a;
    public final Object b;

    public y6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ie9 ie9Var;
        y1d y1dVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((zyb) obj).t0 = false;
                    return;
                }
                return;
            case 6:
                if (i == 1) {
                    am.w1(((e1c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 7:
                if (i == 1) {
                    am.w1(((j5c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
            case 12:
            case 14:
            case 15:
            default:
                return;
            case 9:
                if (i == 1) {
                    am.w1(((yjc) obj).Q1.getEditText());
                    return;
                }
                return;
            case 10:
                ekc ekcVar = (ekc) obj;
                k3a k3aVar = ekcVar.j1;
                if (i == 0 && ekcVar.w1) {
                    if (am.M(13.0f) + ekcVar.t1 + ekcVar.r0 < (am.m << 1) && k3aVar.canScrollVertically(1) && (ie9Var = (ie9) k3aVar.L(0)) != null) {
                        View view = ie9Var.a;
                        if (view.getTop() > 0) {
                            k3aVar.A0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 11:
                if (i == 1) {
                    am.w1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 13:
                if (i == 1 && (y1dVar = ((hzc) obj).o0) != null) {
                    y1dVar.a();
                    return;
                }
                return;
            case 16:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    am.w1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                wallpapersListActivity.g0 = z;
                return;
        }
    }

    @Override
    public final void b(androidx.recyclerview.widget.RecyclerView r5, int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y6b.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
