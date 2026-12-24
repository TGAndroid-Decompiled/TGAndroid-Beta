package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class yjf implements rjf {
    public final ArrayList a;

    public yjf(Context context, mjf mjfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        mjfVar.getClass();
        arrayList.add(new vkf(context, mjfVar));
    }

    @Override
    public final void a(zob zobVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rjf) obj).a(zobVar);
        }
    }
}
