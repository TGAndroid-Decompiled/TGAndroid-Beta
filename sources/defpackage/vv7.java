package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class vv7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public vv7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = hw7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(vi9 vi9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(vi9Var);
    }

    public final wv7 b() {
        vi9[] vi9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                vi9 vi9Var = (vi9) obj;
                vi9Var.getClass();
                arrayList2.add(vi9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            vi9[] vi9VarArr2 = (vi9[]) arrayList.toArray(new vi9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            vi9VarArr = null;
        } else {
            vi9VarArr = (vi9[]) arrayList2.toArray(new vi9[arrayList2.size()]);
        }
        return new wv7(this.a, this.b, this.c, this.e, vi9VarArr, this.d, this.g, this.h);
    }
}
