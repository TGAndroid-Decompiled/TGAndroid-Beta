package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class xdf implements gef {
    public final ArrayList a;

    public xdf(Context context, qdf qdfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        qdfVar.getClass();
        arrayList.add(new zef(context, qdfVar));
    }

    @Override
    public final void a(px pxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gef) obj).a(pxVar);
        }
    }
}
