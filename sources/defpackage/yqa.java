package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
public final class yqa implements xqa, va1 {
    public final xqa a;
    public final String b;
    public final Set c;

    public yqa(xqa xqaVar) {
        Set set;
        xqaVar.getClass();
        this.a = xqaVar;
        this.b = xqaVar.a() + '?';
        if (xqaVar instanceof va1) {
            set = ((va1) xqaVar).b();
        } else {
            HashSet hashSet = new HashSet(xqaVar.f());
            int f = xqaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(xqaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override
    public final String a() {
        return this.b;
    }

    @Override
    public final Set b() {
        return this.c;
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override
    public final q6h e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yqa)) {
            return false;
        }
        if (i46.a(this.a, ((yqa) obj).a)) {
            return true;
        }
        return false;
    }

    @Override
    public final int f() {
        return this.a.f();
    }

    @Override
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override
    public final xqa i(int i) {
        return this.a.i(i);
    }

    @Override
    public final boolean isInline() {
        return this.a.isInline();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
