package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class zm4 implements OnSuccessListener, OnFailureListener {
    public final bi3 a;

    public zm4(bi3 bi3Var) {
        this.a = bi3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        bg4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (doc docVar : (List) obj) {
            if (docVar.c == 1) {
                arrayList.add(docVar);
            }
        }
        this.a.a(arrayList);
    }
}
