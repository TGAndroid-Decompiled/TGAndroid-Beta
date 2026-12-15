package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
public final class xn5 {
    public final wn5 a;
    public final HashMap b;
    public final ArrayList c;
    public String d;

    public xn5(wn5 wn5Var, String str, Uri uri, int i) {
        this.a = wn5Var;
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

    public final iv5 a() {
        return iv5.q(this.b.keySet());
    }

    public final Uri b() {
        Uri uri = (Uri) this.b.get(this.d);
        uri.getClass();
        return uri;
    }
}
