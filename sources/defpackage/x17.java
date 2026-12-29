package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class x17 extends MediaRouter2$TransferCallback {
    public final y17 a;

    public x17(y17 y17Var) {
        this.a = y17Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        y17 y17Var = this.a;
        m37 m37Var = (m37) y17Var.w.remove(routingController);
        if (m37Var != null) {
            n75 n75Var = (n75) y17Var.s.b;
            if (m37Var == n75Var.e) {
                v37 c = n75Var.c();
                if (n75Var.e() != c) {
                    n75Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = n75.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        v37 v37Var;
        y17 y17Var = this.a;
        y17Var.w.remove(routingController);
        if (routingController2 == y17Var.r.getSystemController()) {
            n75 n75Var = (n75) y17Var.s.b;
            v37 c = n75Var.c();
            if (n75Var.e() != c) {
                n75Var.j(c, 3);
                return;
            }
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController2.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "Selected routes are empty. This shouldn't happen.");
            return;
        }
        int i = 0;
        String id = ej6.f(selectedRoutes.get(0)).getId();
        y17Var.w.put(routingController2, new u17(y17Var, routingController2, id));
        n75 n75Var2 = (n75) y17Var.s.b;
        ArrayList arrayList = n75Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v37Var = (v37) obj;
                if (v37Var.c() == n75Var2.r && TextUtils.equals(id, v37Var.b)) {
                    break;
                }
            } else {
                v37Var = null;
                break;
            }
        }
        if (v37Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            n75Var2.j(v37Var, 3);
        }
        y17Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
