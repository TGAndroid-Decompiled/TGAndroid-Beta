package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class yh9 {
    public final zh9 a;

    public yh9(zh9 zh9Var) {
        this.a = zh9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        zh9 zh9Var = this.a;
        zh9Var.g = string;
        zh9Var.h = bundle.getString("transferableTitle");
    }
}
