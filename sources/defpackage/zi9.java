package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class zi9 {
    public final aj9 a;

    public zi9(aj9 aj9Var) {
        this.a = aj9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        aj9 aj9Var = this.a;
        aj9Var.g = string;
        aj9Var.h = bundle.getString("transferableTitle");
    }
}
