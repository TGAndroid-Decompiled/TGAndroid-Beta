package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class xm4 implements OnSuccessListener, OnFailureListener {
    public final sm3 a;

    public xm4(sm3 sm3Var) {
        this.a = sm3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        zf4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (wnc wncVar : (List) obj) {
            if (wncVar.c == 1) {
                arrayList.add(wncVar);
            }
        }
        this.a.a(arrayList);
    }
}
