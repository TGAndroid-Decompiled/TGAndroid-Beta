package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class w18 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public w18(int i, PendingIntent pendingIntent, String str) {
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
        this.b = i28.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(rp9 rp9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(rp9Var);
    }

    public final x18 b() {
        rp9[] rp9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                rp9 rp9Var = (rp9) obj;
                rp9Var.getClass();
                arrayList2.add(rp9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            rp9[] rp9VarArr2 = (rp9[]) arrayList.toArray(new rp9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            rp9VarArr = null;
        } else {
            rp9VarArr = (rp9[]) arrayList2.toArray(new rp9[arrayList2.size()]);
        }
        return new x18(this.a, this.b, this.c, this.e, rp9VarArr, this.d, this.g, this.h);
    }
}
