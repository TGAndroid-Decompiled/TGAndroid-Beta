package defpackage;
public abstract class zmb {
    public static void a(StringBuilder sb, Object obj, qv4 qv4Var) {
        boolean z;
        if (qv4Var != null) {
            sb.append((CharSequence) qv4Var.invoke(obj));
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
