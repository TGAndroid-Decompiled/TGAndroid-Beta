package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
public final class zn5 {
    public final yn5 a;
    public final HashMap b;
    public final ArrayList c;
    public String d;

    public zn5(yn5 yn5Var, String str, Uri uri, int i) {
        this.a = yn5Var;
        HashMap hashMap = new HashMap();
        this.b = hashMap;
        hashMap.put(str, uri);
        this.d = str;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        if (i != -1) {
            arrayList.add(Integer.valueOf(i));
        }
    }

    public final kv5 a() {
        return kv5.q(this.b.keySet());
    }

    public final Uri b() {
        Uri uri = (Uri) this.b.get(this.d);
        uri.getClass();
        return uri;
    }
}
