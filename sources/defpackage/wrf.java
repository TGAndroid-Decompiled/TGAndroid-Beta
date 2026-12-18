package defpackage;
public abstract class wrf {
    public static int a(o8e o8eVar) {
        int i;
        int i2 = 0;
        for (Object obj : o8eVar) {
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
