package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class wr4 implements OnSuccessListener, OnFailureListener {
    public final jq3 a;

    public wr4(jq3 jq3Var) {
        this.a = jq3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        rk4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (iyc iycVar : (List) obj) {
            if (iycVar.c == 1) {
                arrayList.add(iycVar);
            }
        }
        this.a.a(arrayList);
    }
}
