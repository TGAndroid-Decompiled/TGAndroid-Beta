package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class wdf implements fef {
    public final ArrayList a;

    public wdf(Context context, pdf pdfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        pdfVar.getClass();
        arrayList.add(new yef(context, pdfVar));
    }

    @Override
    public final void a(px pxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fef) obj).a(pxVar);
        }
    }
}
