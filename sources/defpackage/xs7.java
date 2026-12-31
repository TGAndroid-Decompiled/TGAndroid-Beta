package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class xs7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public xs7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = jt7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(ge9 ge9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(ge9Var);
    }

    public final ys7 b() {
        ge9[] ge9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                ge9 ge9Var = (ge9) obj;
                ge9Var.getClass();
                arrayList2.add(ge9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            ge9[] ge9VarArr2 = (ge9[]) arrayList.toArray(new ge9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            ge9VarArr = null;
        } else {
            ge9VarArr = (ge9[]) arrayList2.toArray(new ge9[arrayList2.size()]);
        }
        return new ys7(this.a, this.b, this.c, this.e, ge9VarArr, this.d, this.g, this.h);
    }
}
