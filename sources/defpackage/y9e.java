package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class y9e implements l68 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final hj4 f = new hj4("key", y50.o(u9e.h(o9e.class, new j7e(1))));
    public static final hj4 g = new hj4("value", y50.o(u9e.h(o9e.class, new j7e(2))));
    public static final ezd h = ezd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final ld9 d = new ld9(this, (byte) 3);

    public y9e(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(hj4 hj4Var) {
        o9e o9eVar = (o9e) hj4Var.b(o9e.class);
        if (o9eVar != null) {
            return o9eVar.zza();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final l68 a(hj4 hj4Var, Object obj) {
        c(hj4Var, obj, true);
        return this;
    }

    public final void b(hj4 hj4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(hj4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(hj4 hj4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((j(hj4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    c(hj4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    k(h, hj4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(hj4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((j(hj4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                i(hj4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                h(hj4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(hj4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                k68 k68Var = (k68) this.b.get(obj.getClass());
                if (k68Var != null) {
                    k(k68Var, hj4Var, obj, z);
                    return;
                }
                lxc lxcVar = (lxc) this.c.get(obj.getClass());
                if (lxcVar != null) {
                    ld9 ld9Var = this.d;
                    ld9Var.b = false;
                    ld9Var.d = hj4Var;
                    ld9Var.c = z;
                    lxcVar.a(obj, ld9Var);
                } else if (obj instanceof b9e) {
                    h(hj4Var, ((b9e) obj).zza(), true);
                } else if (obj instanceof Enum) {
                    h(hj4Var, ((Enum) obj).ordinal(), true);
                } else {
                    k(ezd.g, hj4Var, obj, z);
                }
            }
        }
    }

    @Override
    public final l68 d(hj4 hj4Var, boolean z) {
        h(hj4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final l68 e(hj4 hj4Var, int i) {
        h(hj4Var, i, true);
        return this;
    }

    @Override
    public final l68 f(hj4 hj4Var, double d) {
        b(hj4Var, d, true);
        return this;
    }

    @Override
    public final l68 g(hj4 hj4Var, long j) {
        i(hj4Var, j, true);
        return this;
    }

    public final void h(hj4 hj4Var, int i, boolean z) {
        if (!z || i != 0) {
            o9e o9eVar = (o9e) hj4Var.b(o9e.class);
            if (o9eVar != null) {
                int ordinal = o9eVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((o9eVar.zza() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(o9eVar.zza() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(o9eVar.zza() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(hj4 hj4Var, long j, boolean z) {
        if (!z || j != 0) {
            o9e o9eVar = (o9e) hj4Var.b(o9e.class);
            if (o9eVar != null) {
                int ordinal = o9eVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((o9eVar.zza() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(o9eVar.zza() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(o9eVar.zza() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void k(k68 k68Var, hj4 hj4Var, Object obj, boolean z) {
        tf6 tf6Var = new tf6((byte) 3);
        tf6Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = tf6Var;
            k68Var.a(obj, this);
            this.a = outputStream;
            long j = tf6Var.b;
            tf6Var.close();
            if (z && j == 0) {
                return;
            }
            l((j(hj4Var) << 3) | 2);
            m(j);
            k68Var.a(obj, this);
        } catch (Throwable th) {
            try {
                tf6Var.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    public final void l(int i) {
        while (true) {
            int i2 = ((i & (-128)) > 0L ? 1 : ((i & (-128)) == 0L ? 0 : -1));
            int i3 = i & 127;
            OutputStream outputStream = this.a;
            if (i2 != 0) {
                outputStream.write(i3 | 128);
                i >>>= 7;
            } else {
                outputStream.write(i3);
                return;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            int i = (((-128) & j) > 0L ? 1 : (((-128) & j) == 0L ? 0 : -1));
            int i2 = ((int) j) & 127;
            OutputStream outputStream = this.a;
            if (i != 0) {
                outputStream.write(i2 | 128);
                j >>>= 7;
            } else {
                outputStream.write(i2);
                return;
            }
        }
    }
}
