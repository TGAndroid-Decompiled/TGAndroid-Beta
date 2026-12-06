package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class zt7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public zt7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = lu7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(tg9 tg9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(tg9Var);
    }

    public final au7 b() {
        tg9[] tg9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                tg9 tg9Var = (tg9) obj;
                tg9Var.getClass();
                arrayList2.add(tg9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            tg9[] tg9VarArr2 = (tg9[]) arrayList.toArray(new tg9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            tg9VarArr = null;
        } else {
            tg9VarArr = (tg9[]) arrayList2.toArray(new tg9[arrayList2.size()]);
        }
        return new au7(this.a, this.b, this.c, this.e, tg9VarArr, this.d, this.g, this.h);
    }
}
