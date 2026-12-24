package defpackage;

import java.util.HashMap;
public final class za0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new v4c();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public za0(o94 o94Var, j94 j94Var, itb itbVar, int i, int i2, int i3, int i4) {
        this.a = o94Var;
        this.c = j94Var;
        this.d = itbVar;
        this.f = itbVar.a(o94Var.t, new tr3(this, (byte) 2));
        this.g = new aqb(this, i);
        this.h = new bqb(this, i2);
        this.i = new cqb(this, i3);
        this.j = new dqb(this, i4);
        j40 j40Var = new j40(this, (byte) 3);
        this.b = j40Var;
        o94Var.m.a(j40Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            cub.b("Property \"autoMetadata\" has not been set");
        }
    }

    public final ab0 b() {
        String str;
        if (((String) this.a) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((i64) this.e) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.f) == null) {
            str = str.concat(" eventMillis");
        }
        if (((Long) this.g) == null) {
            str = str.concat(" uptimeMillis");
        }
        if (((HashMap) this.h) == null) {
            str = str.concat(" autoMetadata");
        }
        if (str.isEmpty()) {
            return new ab0((String) this.a, (Integer) this.c, (i64) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        cub.b("Missing required properties:".concat(str));
        return null;
    }
}
