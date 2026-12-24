package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class yw7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public yw7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = kx7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(qk9 qk9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(qk9Var);
    }

    public final zw7 b() {
        qk9[] qk9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                qk9 qk9Var = (qk9) obj;
                qk9Var.getClass();
                arrayList2.add(qk9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            qk9[] qk9VarArr2 = (qk9[]) arrayList.toArray(new qk9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            qk9VarArr = null;
        } else {
            qk9VarArr = (qk9[]) arrayList2.toArray(new qk9[arrayList2.size()]);
        }
        return new zw7(this.a, this.b, this.c, this.e, qk9VarArr, this.d, this.g, this.h);
    }
}
