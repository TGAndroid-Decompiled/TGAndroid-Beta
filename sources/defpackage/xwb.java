package defpackage;
public abstract class xwb {
    public static void a(StringBuilder sb, Object obj, w05 w05Var) {
        boolean z;
        if (w05Var != null) {
            sb.append((CharSequence) w05Var.invoke(obj));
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
