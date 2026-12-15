package defpackage;
public abstract class yef {
    public static ref a;

    public static void a(int i, int i2) {
        String a2;
        if (i >= 0 && i < i2) {
            return;
        }
        if (i >= 0) {
            if (i2 < 0) {
                ji6.j(ss9.j(i2, "negative size: "));
                return;
            }
            a2 = zef.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            a2 = zef.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
        }
        throw new IndexOutOfBoundsException(a2);
    }

    public static void b(int i, int i2, int i3) {
        String c;
        if (i >= 0 && i2 >= i && i2 <= i3) {
            return;
        }
        if (i >= 0 && i <= i3) {
            if (i2 >= 0 && i2 <= i3) {
                c = zef.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            } else {
                c = c(i2, i3, "end index");
            }
        } else {
            c = c(i, i3, "start index");
        }
        throw new IndexOutOfBoundsException(c);
    }

    public static String c(int i, int i2, String str) {
        if (i < 0) {
            return zef.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return zef.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        ji6.j(ss9.j(i2, "negative size: "));
        return null;
    }

    public static synchronized ndf d(bcf bcfVar) {
        ndf ndfVar;
        synchronized (yef.class) {
            ref refVar = a;
            if (refVar == null) {
                refVar = new ref((byte) 0);
                a = refVar;
            }
            ndfVar = (ndf) refVar.c(bcfVar);
        }
        return ndfVar;
    }
}
