package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class wg9 {
    public final xg9 a;

    public wg9(xg9 xg9Var) {
        this.a = xg9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        xg9 xg9Var = this.a;
        xg9Var.g = string;
        xg9Var.h = bundle.getString("transferableTitle");
    }
}
