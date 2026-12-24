package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class z6g implements y6g {
    public final ArrayList a;

    public z6g(Context context, s6g s6gVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        s6gVar.getClass();
        arrayList.add(new j7g(context, s6gVar));
    }

    @Override
    public final void a(tz tzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((y6g) obj).a(tzVar);
        }
    }
}
