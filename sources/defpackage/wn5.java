package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class wn5 implements hk4 {
    public final String a;
    public final List b;
    public final boolean c;

    public wn5(String str, List list, boolean z) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableList(list);
        this.c = z;
    }
}
