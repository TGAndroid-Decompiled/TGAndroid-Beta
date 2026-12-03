package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class ytd implements xv7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final kd4 f = new kd4("key", z00.n(ttb.p(ptd.class, new krd(1))));
    public static final kd4 g = new kd4("value", z00.n(ttb.p(ptd.class, new krd(2))));
    public static final cjd h = cjd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final b29 d = new b29(this, (byte) 3);

    public ytd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(kd4 kd4Var) {
        ptd ptdVar = (ptd) kd4Var.b(ptd.class);
        if (ptdVar != null) {
            return ptdVar.zza();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final xv7 a(kd4 kd4Var, Object obj) {
        c(kd4Var, obj, true);
        return this;
    }

    public final void b(kd4 kd4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(kd4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(kd4 kd4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((j(kd4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    c(kd4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    k(h, kd4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(kd4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((j(kd4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                i(kd4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                h(kd4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(kd4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                wv7 wv7Var = (wv7) this.b.get(obj.getClass());
                if (wv7Var != null) {
                    k(wv7Var, kd4Var, obj, z);
                    return;
                }
                yic yicVar = (yic) this.c.get(obj.getClass());
                if (yicVar != null) {
                    b29 b29Var = this.d;
                    b29Var.b = false;
                    b29Var.d = kd4Var;
                    b29Var.c = z;
                    yicVar.a(obj, b29Var);
                } else if (obj instanceof ctd) {
                    h(kd4Var, ((ctd) obj).zza(), true);
                } else if (obj instanceof Enum) {
                    h(kd4Var, ((Enum) obj).ordinal(), true);
                } else {
                    k(cjd.g, kd4Var, obj, z);
                }
            }
        }
    }

    @Override
    public final xv7 d(kd4 kd4Var, boolean z) {
        h(kd4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final xv7 e(kd4 kd4Var, int i) {
        h(kd4Var, i, true);
        return this;
    }

    @Override
    public final xv7 f(kd4 kd4Var, double d) {
        b(kd4Var, d, true);
        return this;
    }

    @Override
    public final xv7 g(kd4 kd4Var, long j) {
        i(kd4Var, j, true);
        return this;
    }

    public final void h(kd4 kd4Var, int i, boolean z) {
        if (!z || i != 0) {
            ptd ptdVar = (ptd) kd4Var.b(ptd.class);
            if (ptdVar != null) {
                int ordinal = ptdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((ptdVar.zza() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(ptdVar.zza() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(ptdVar.zza() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(kd4 kd4Var, long j, boolean z) {
        if (!z || j != 0) {
            ptd ptdVar = (ptd) kd4Var.b(ptd.class);
            if (ptdVar != null) {
                int ordinal = ptdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((ptdVar.zza() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(ptdVar.zza() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(ptdVar.zza() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void k(wv7 wv7Var, kd4 kd4Var, Object obj, boolean z) {
        n66 n66Var = new n66((byte) 3);
        n66Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = n66Var;
            wv7Var.a(obj, this);
            this.a = outputStream;
            long j = n66Var.b;
            n66Var.close();
            if (z && j == 0) {
                return;
            }
            l((j(kd4Var) << 3) | 2);
            m(j);
            wv7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                n66Var.close();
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
