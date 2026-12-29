package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class zk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public zk(m48 m48Var) {
        d5i d5iVar = new d5i((byte) 19);
        Object obj = new Object();
        this.c = d5iVar;
        this.b = new ArrayList();
        this.a = obj;
        m48Var.a(new sh(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            xmg.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public zk(Object obj) {
        this.b = obj;
    }
}
