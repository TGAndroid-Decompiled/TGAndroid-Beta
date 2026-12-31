package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
public final class z3a implements yjf {
    public final byte a;
    public final LinkedHashSet b;
    public final Runnable c;

    public z3a(LinkedHashSet linkedHashSet, Runnable runnable, byte b) {
        this.a = b;
        this.b = linkedHashSet;
        this.c = runnable;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Runnable runnable = this.c;
        LinkedHashSet linkedHashSet = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList != null) {
                    linkedHashSet.addAll(arrayList);
                }
                runnable.run();
                return;
            default:
                pwb pwbVar = (pwb) obj;
                if (pwbVar != null) {
                    linkedHashSet.addAll(pwbVar.document_id);
                }
                runnable.run();
                return;
        }
    }
}
