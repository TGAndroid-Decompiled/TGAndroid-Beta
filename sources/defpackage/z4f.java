package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class z4f implements p5f {
    public final ArrayList a;

    public z4f(Context context, h4f h4fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        h4fVar.getClass();
        arrayList.add(new t6f(context, h4fVar));
    }

    @Override
    public final void a(ry ryVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((p5f) obj).a(ryVar);
        }
    }
}
