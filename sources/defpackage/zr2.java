package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class zr2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public os2 f;
    public final HashSet g;

    public zr2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(l79.a(cls));
        for (Class cls2 : clsArr) {
            v4f.a(cls2, "Null interface");
            this.b.add(l79.a(cls2));
        }
    }

    public final void a(vg3 vg3Var) {
        if (!this.b.contains(vg3Var.a)) {
            this.c.add(vg3Var);
        } else {
            eg6.i("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final as2 b() {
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
            return new as2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        fpb.c("Missing required property: factory.");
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
            fpb.c("Instantiation type has already been set.");
        }
    }

    public zr2(l79 l79Var, l79... l79VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(l79Var);
        for (l79 l79Var2 : l79VarArr) {
            v4f.a(l79Var2, "Null interface");
        }
        Collections.addAll(this.b, l79VarArr);
    }
}
