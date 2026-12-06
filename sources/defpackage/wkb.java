package defpackage;
public abstract class wkb {
    public static void a(StringBuilder sb, Object obj, av4 av4Var) {
        boolean z;
        if (av4Var != null) {
            sb.append((CharSequence) av4Var.invoke(obj));
            return;
        }
        if (obj == null) {
            z = true;
        } else {
            z = obj instanceof CharSequence;
        }
        if (z) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }
}
