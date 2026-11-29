package defpackage;

import j$.util.Objects;
public abstract class xye {
    public static boolean a(k98 k98Var, k98 k98Var2) {
        if (k98Var == null) {
            if (k98Var2 == null) {
                return true;
            }
        } else if (k98Var2 != null) {
            String str = k98Var.d;
            String str2 = k98Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(k98Var.a), Objects.toString(k98Var2.a)) || !Objects.equals(k98Var.c, k98Var2.c) || !Boolean.valueOf(k98Var.e).equals(Boolean.valueOf(k98Var2.e)) || !Boolean.valueOf(k98Var.f).equals(Boolean.valueOf(k98Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(k98 k98Var) {
        if (k98Var == null) {
            return 0;
        }
        String str = k98Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(k98Var.a, k98Var.c, Boolean.valueOf(k98Var.e), Boolean.valueOf(k98Var.f));
    }
}
