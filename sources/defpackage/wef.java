package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public abstract class wef {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pfd pfdVar = (pfd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", pfdVar.a);
            bundle.putLong("event_timestamp", pfdVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
