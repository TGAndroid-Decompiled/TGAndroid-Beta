package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class y6b extends ue9 {
    public final byte a;
    public final Object b;

    public y6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        md9 md9Var;
        o1d o1dVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 4:
                if (i == 0) {
                    ((jyb) obj).t0 = false;
                    return;
                }
                return;
            case 5:
                if (i == 1) {
                    ul.v1(((p0c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 6:
                if (i == 1) {
                    ul.v1(((v4c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 7:
            case 11:
            case 13:
            case 14:
            default:
                return;
            case 8:
                if (i == 1) {
                    ul.v1(((pjc) obj).Q1.getEditText());
                    return;
                }
                return;
            case 9:
                ujc ujcVar = (ujc) obj;
                j3a j3aVar = ujcVar.j1;
                if (i == 0 && ujcVar.w1) {
                    if (ul.M(13.0f) + ujcVar.t1 + ujcVar.r0 < (ul.m << 1) && j3aVar.canScrollVertically(1) && (md9Var = (md9) j3aVar.L(0)) != null) {
                        View view = md9Var.a;
                        if (view.getTop() > 0) {
                            j3aVar.A0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                if (i == 1) {
                    ul.v1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 12:
                if (i == 1 && (o1dVar = ((wyc) obj).o0) != null) {
                    o1dVar.a();
                    return;
                }
                return;
            case 15:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    ul.v1(wallpapersListActivity.getParentActivity().getCurrentFocus());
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
