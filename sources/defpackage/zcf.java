package defpackage;
public abstract class zcf {
    public static l6f a;

    public static String a(klf klfVar) {
        StringBuilder sb = new StringBuilder(klfVar.j());
        for (int i = 0; i < klfVar.j(); i++) {
            byte h = klfVar.h(i);
            if (h != 34) {
                if (h != 39) {
                    if (h != 92) {
                        switch (h) {
                            case 7:
                                sb.append("\\a");
                                continue;
                            case 8:
                                sb.append("\\b");
                                continue;
                            case 9:
                                sb.append("\\t");
                                continue;
                            case 10:
                                sb.append("\\n");
                                continue;
                            case 11:
                                sb.append("\\v");
                                continue;
                            case 12:
                                sb.append("\\f");
                                continue;
                            case 13:
                                sb.append("\\r");
                                continue;
                            default:
                                if (h >= 32 && h <= 126) {
                                    sb.append((char) h);
                                    continue;
                                } else {
                                    sb.append('\\');
                                    sb.append((char) (((h >>> 6) & 3) + 48));
                                    sb.append((char) (((h >>> 3) & 7) + 48));
                                    sb.append((char) ((h & 7) + 48));
                                    break;
                                }
                                break;
                        }
                    } else {
                        sb.append("\\\\");
                    }
                } else {
                    sb.append("\\'");
                }
            } else {
                sb.append("\\\"");
            }
        }
        return sb.toString();
    }

    public static synchronized nbf b(vaf vafVar) {
        nbf nbfVar;
        synchronized (zcf.class) {
            l6f l6fVar = a;
            if (l6fVar == null) {
                l6fVar = new l6f((byte) 2);
                a = l6fVar;
            }
            nbfVar = (nbf) l6fVar.c(vafVar);
        }
        return nbfVar;
    }

    public static synchronized nbf c() {
        nbf b;
        synchronized (zcf.class) {
            b = b(new Object());
        }
        return b;
    }
}
