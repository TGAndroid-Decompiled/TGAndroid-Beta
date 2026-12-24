package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class zj9 {
    public final ak9 a;

    public zj9(ak9 ak9Var) {
        this.a = ak9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        ak9 ak9Var = this.a;
        ak9Var.g = string;
        ak9Var.h = bundle.getString("transferableTitle");
    }
}
