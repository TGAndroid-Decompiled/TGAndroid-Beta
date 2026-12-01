package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class w5b extends oc9 {
    public final byte a;
    public final Object b;

    public w5b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        db9 db9Var;
        wyc wycVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 3:
                if (i == 0) {
                    ((svb) obj).t0 = false;
                    return;
                }
                return;
            case 4:
                if (i == 1) {
                    gl.u1(((zxb) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 5:
                if (i == 1) {
                    gl.u1(((f2c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 6:
            case 10:
            case 12:
            case 13:
            default:
                return;
            case 7:
                if (i == 1) {
                    gl.u1(((vgc) obj).Q1.getEditText());
                    return;
                }
                return;
            case 8:
                ahc ahcVar = (ahc) obj;
                b1a b1aVar = ahcVar.j1;
                if (i == 0 && ahcVar.w1) {
                    if (gl.M(13.0f) + ahcVar.t1 + ahcVar.r0 < (gl.m << 1) && b1aVar.canScrollVertically(1) && (db9Var = (db9) b1aVar.L(0)) != null) {
                        View view = db9Var.a;
                        if (view.getTop() > 0) {
                            b1aVar.A0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 9:
                if (i == 1) {
                    gl.u1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 11:
                if (i == 1 && (wycVar = ((cwc) obj).o0) != null) {
                    wycVar.a();
                    return;
                }
                return;
            case 14:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    gl.u1(wallpapersListActivity.getParentActivity().getCurrentFocus());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w5b.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
