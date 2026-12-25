package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class wbb extends lo9 {
    public final byte a;
    public final Object b;

    public wbb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        en9 en9Var;
        ufd ufdVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 6:
                if (i == 0) {
                    ((y9c) obj).w0 = false;
                    return;
                }
                return;
            case 7:
                if (i == 1) {
                    cn.x1(((lcc) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                if (i == 1) {
                    cn.x1(((qgc) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 9:
            case 10:
            case 15:
            case 17:
            case 18:
            default:
                return;
            case 11:
                if (i == 1) {
                    cn.x1(((svc) obj).T1.getEditText());
                    return;
                }
                return;
            case 12:
                ewc ewcVar = (ewc) obj;
                if (i == 1) {
                    ewcVar.V1 = false;
                    return;
                } else if (i == 0) {
                    if (ewcVar.V1) {
                        ewcVar.V1 = false;
                        return;
                    }
                    un9 un9Var = ewcVar.m1;
                    vo9 N = un9Var.N(0);
                    vo9 N2 = un9Var.N(1);
                    if (N != null && N2 != null && !ewcVar.L) {
                        int top = N.a.getTop() - un9Var.getPaddingTop();
                        int top2 = (N2.a.getTop() + ((int) un9Var.getY())) - cn.m;
                        if (top < 0 && top2 > 0) {
                            if (top2 <= (-top)) {
                                top = top2;
                            }
                            if (un9Var.canScrollVertically(top)) {
                                ewcVar.V1 = true;
                                un9Var.C0(0, top, k93.h);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 13:
                jwc jwcVar = (jwc) obj;
                bda bdaVar = jwcVar.m1;
                if (i == 0 && jwcVar.z1) {
                    if (cn.M(13.0f) + jwcVar.w1 + jwcVar.u0 < (cn.m << 1) && bdaVar.canScrollVertically(1) && (en9Var = (en9) bdaVar.N(0)) != null) {
                        View view = en9Var.a;
                        if (view.getTop() > 0) {
                            bdaVar.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                if (i == 1) {
                    cn.x1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 16:
                if (i == 1 && (ufdVar = ((ycd) obj).r0) != null) {
                    ufdVar.a();
                    return;
                }
                return;
            case 19:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    cn.x1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                wallpapersListActivity.j0 = z;
                return;
        }
    }

    @Override
    public final void b(androidx.recyclerview.widget.RecyclerView r5, int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wbb.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
