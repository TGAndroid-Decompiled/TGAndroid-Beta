package defpackage;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
public final class yg9 {
    public final HashMap a;

    public yg9(Set set) {
        this.a = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            xg9 xg9Var = (xg9) it.next();
            HashMap hashMap = this.a;
            xg9Var.getClass();
            hashMap.put(q73.class, xg9Var.a);
        }
    }

    public final void a(IBinder iBinder) {
        synchronized (this.a) {
            if (iBinder != null) {
                iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
            }
            new bid();
            for (Map.Entry entry : this.a.entrySet()) {
                if (entry.getValue() == null) {
                    try {
                        throw null;
                        break;
                    } catch (RemoteException unused) {
                        String valueOf = String.valueOf(entry.getKey());
                        Log.w("WearableClient", "onPostInitHandler: Didn't add: " + valueOf + "/null");
                    }
                } else {
                    throw new ClassCastException();
                }
            }
        }
    }

    public yg9(byte b) {
        switch (b) {
            case 2:
                this.a = new HashMap();
                return;
            default:
                this.a = new HashMap();
                return;
        }
    }
}
