package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class wy8 implements vs7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final ob4 f = new ob4("key", b00.n(b00.m(ty8.class, new vx(1))));
    public static final ob4 g = new ob4("value", b00.n(b00.m(ty8.class, new vx(2))));
    public static final tx5 h = new tx5((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final yy8 d = new yy8(this, (byte) 0);

    public wy8(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(ob4 ob4Var) {
        ty8 ty8Var = (ty8) ob4Var.b(ty8.class);
        if (ty8Var != null) {
            return ty8Var.tag();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final vs7 a(ob4 ob4Var, Object obj) {
        i(ob4Var, obj, true);
        return this;
    }

    public final void b(ob4 ob4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(ob4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(ob4 ob4Var, int i, boolean z) {
        if (!z || i != 0) {
            ty8 ty8Var = (ty8) ob4Var.b(ty8.class);
            if (ty8Var != null) {
                int ordinal = ty8Var.intEncoding().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((ty8Var.tag() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(ty8Var.tag() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(ty8Var.tag() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    @Override
    public final vs7 d(ob4 ob4Var, boolean z) {
        c(ob4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final vs7 e(ob4 ob4Var, int i) {
        c(ob4Var, i, true);
        return this;
    }

    @Override
    public final vs7 f(ob4 ob4Var, double d) {
        b(ob4Var, d, true);
        return this;
    }

    @Override
    public final vs7 g(ob4 ob4Var, long j) {
        h(ob4Var, j, true);
        return this;
    }

    public final void h(ob4 ob4Var, long j, boolean z) {
        if (!z || j != 0) {
            ty8 ty8Var = (ty8) ob4Var.b(ty8.class);
            if (ty8Var != null) {
                int ordinal = ty8Var.intEncoding().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((ty8Var.tag() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(ty8Var.tag() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(ty8Var.tag() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(ob4 ob4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((k(ob4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    i(ob4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    j(h, ob4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(ob4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((k(ob4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                h(ob4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                c(ob4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(ob4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                us7 us7Var = (us7) this.b.get(obj.getClass());
                if (us7Var != null) {
                    j(us7Var, ob4Var, obj, z);
                    return;
                }
                pfc pfcVar = (pfc) this.c.get(obj.getClass());
                if (pfcVar != null) {
                    yy8 yy8Var = this.d;
                    yy8Var.b = false;
                    yy8Var.d = ob4Var;
                    yy8Var.c = z;
                    pfcVar.a(obj, yy8Var);
                } else if (obj instanceof ry8) {
                    c(ob4Var, ((ry8) obj).a(), true);
                } else if (obj instanceof Enum) {
                    c(ob4Var, ((Enum) obj).ordinal(), true);
                } else {
                    j(zjd.a, ob4Var, obj, z);
                }
            }
        }
    }

    public final void j(us7 us7Var, ob4 ob4Var, Object obj, boolean z) {
        t36 t36Var = new t36((byte) 0);
        t36Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = t36Var;
            us7Var.a(obj, this);
            this.a = outputStream;
            long j = t36Var.b;
            t36Var.close();
            if (z && j == 0) {
                return;
            }
            l((k(ob4Var) << 3) | 2);
            m(j);
            us7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                t36Var.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void l(int i) {
        while (true) {
            int i2 = ((i & (-128)) > 0L ? 1 : ((i & (-128)) == 0L ? 0 : -1));
            OutputStream outputStream = this.a;
            if (i2 != 0) {
                outputStream.write((i & 127) | 128);
                i >>>= 7;
            } else {
                outputStream.write(i & 127);
                return;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            int i = (((-128) & j) > 0L ? 1 : (((-128) & j) == 0L ? 0 : -1));
            OutputStream outputStream = this.a;
            if (i != 0) {
                outputStream.write((((int) j) & 127) | 128);
                j >>>= 7;
            } else {
                outputStream.write(((int) j) & 127);
                return;
            }
        }
    }
}
