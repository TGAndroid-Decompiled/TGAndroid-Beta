package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class zo9 {
    public final ap9 a;

    public zo9(ap9 ap9Var) {
        this.a = ap9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        ap9 ap9Var = this.a;
        ap9Var.g = string;
        ap9Var.h = bundle.getString("transferableTitle");
    }
}
