package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class w28 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public w28(int i, PendingIntent pendingIntent, String str) {
        IconCompat e;
        if (i == 0) {
            e = null;
        } else {
            e = IconCompat.e(null, "", i);
        }
        Bundle bundle = new Bundle();
        this.d = true;
        this.h = true;
        this.a = e;
        this.b = i38.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(jq9 jq9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(jq9Var);
    }

    public final x28 b() {
        jq9[] jq9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                jq9 jq9Var = (jq9) obj;
                jq9Var.getClass();
                arrayList2.add(jq9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            jq9[] jq9VarArr2 = (jq9[]) arrayList.toArray(new jq9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            jq9VarArr = null;
        } else {
            jq9VarArr = (jq9[]) arrayList2.toArray(new jq9[arrayList2.size()]);
        }
        return new x28(this.a, this.b, this.c, this.e, jq9VarArr, this.d, this.g, this.h);
    }
}
