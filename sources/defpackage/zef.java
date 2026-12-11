package defpackage;
public abstract class zef {
    public static int a(cwd cwdVar) {
        int i;
        int i2 = 0;
        for (Object obj : cwdVar) {
            if (obj != null) {
                i = obj.hashCode();
            } else {
                i = 0;
            }
            i2 += i;
        }
        return i2;
    }
}
