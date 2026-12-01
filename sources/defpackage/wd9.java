package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class wd9 {
    public final xd9 a;

    public wd9(xd9 xd9Var) {
        this.a = xd9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        xd9 xd9Var = this.a;
        xd9Var.g = string;
        xd9Var.h = bundle.getString("transferableTitle");
    }
}
