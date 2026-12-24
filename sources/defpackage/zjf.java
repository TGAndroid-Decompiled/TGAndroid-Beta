package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class zjf implements sjf {
    public final ArrayList a;

    public zjf(Context context, njf njfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        njfVar.getClass();
        arrayList.add(new wkf(context, njfVar));
    }

    @Override
    public final void a(zob zobVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sjf) obj).a(zobVar);
        }
    }
}
