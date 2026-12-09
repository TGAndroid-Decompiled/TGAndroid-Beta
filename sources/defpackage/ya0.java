package defpackage;

import java.util.HashMap;
public final class ya0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new l0c();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public ya0(b94 b94Var, w84 w84Var, ipb ipbVar, int i, int i2, int i3, int i4) {
        this.a = b94Var;
        this.c = w84Var;
        this.d = ipbVar;
        this.f = ipbVar.a(b94Var.t, new ar3(this, (byte) 2));
        this.g = new imb(this, i);
        this.h = new jmb(this, i2);
        this.i = new kmb(this, i3);
        this.j = new lmb(this, i4);
        j40 j40Var = new j40(this, (byte) 3);
        this.b = j40Var;
        b94Var.m.a(j40Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            bqb.d("Property \"autoMetadata\" has not been set");
        }
    }

    public final za0 b() {
        String str;
        if (((String) this.a) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((v54) this.e) == null) {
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
            return new za0((String) this.a, (Integer) this.c, (v54) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        bqb.d("Missing required properties:".concat(str));
        return null;
    }
}
