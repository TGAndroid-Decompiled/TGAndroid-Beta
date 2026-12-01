package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class x5b extends pc9 {
    public final byte a;
    public final Object b;

    public x5b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        eb9 eb9Var;
        yyc yycVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 3:
                if (i == 0) {
                    ((uvb) obj).t0 = false;
                    return;
                }
                return;
            case 4:
                if (i == 1) {
                    gl.u1(((ayb) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 5:
                if (i == 1) {
                    gl.u1(((h2c) obj).getParentActivity().getCurrentFocus());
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
                    gl.u1(((ygc) obj).Q1.getEditText());
                    return;
                }
                return;
            case 8:
                dhc dhcVar = (dhc) obj;
                c1a c1aVar = dhcVar.j1;
                if (i == 0 && dhcVar.w1) {
                    if (gl.M(13.0f) + dhcVar.t1 + dhcVar.r0 < (gl.m << 1) && c1aVar.canScrollVertically(1) && (eb9Var = (eb9) c1aVar.L(0)) != null) {
                        View view = eb9Var.a;
                        if (view.getTop() > 0) {
                            c1aVar.A0(0, view.getTop(), null);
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
                if (i == 1 && (yycVar = ((dwc) obj).o0) != null) {
                    yycVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x5b.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
