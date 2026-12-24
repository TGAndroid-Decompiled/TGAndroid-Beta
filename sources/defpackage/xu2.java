package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class xu2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public mv2 f;
    public final HashSet g;

    public xu2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(ei9.a(cls));
        for (Class cls2 : clsArr) {
            clf.a(cls2, "Null interface");
            this.b.add(ei9.a(cls2));
        }
    }

    public final void a(fl3 fl3Var) {
        if (!this.b.contains(fl3Var.a)) {
            this.c.add(fl3Var);
        } else {
            wo6.j("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final yu2 b() {
        boolean z;
        if (this.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String str = this.a;
            HashSet hashSet = new HashSet(this.b);
            HashSet hashSet2 = new HashSet(this.c);
            byte b = this.d;
            boolean z2 = this.e;
            return new yu2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        w5c.h("Missing required property: factory.");
        return null;
    }

    public final void c(int i) {
        boolean z;
        if (this.d == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.d = i;
        } else {
            w5c.h("Instantiation type has already been set.");
        }
    }

    public xu2(ei9 ei9Var, ei9... ei9VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(ei9Var);
        for (ei9 ei9Var2 : ei9VarArr) {
            clf.a(ei9Var2, "Null interface");
        }
        Collections.addAll(this.b, ei9VarArr);
    }
}
