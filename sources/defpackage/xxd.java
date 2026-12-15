package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class xxd implements dz7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final pe4 f = new pe4("key", o40.o(c4c.p(nxd.class, new ivd(1))));
    public static final pe4 g = new pe4("value", o40.o(c4c.p(nxd.class, new ivd(2))));
    public static final cnd h = cnd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final u59 d = new u59(this, (byte) 3);

    public xxd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(pe4 pe4Var) {
        nxd nxdVar = (nxd) pe4Var.b(nxd.class);
        if (nxdVar != null) {
            return nxdVar.zza();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final dz7 a(pe4 pe4Var, Object obj) {
        c(pe4Var, obj, true);
        return this;
    }

    public final void b(pe4 pe4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(pe4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(pe4 pe4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((j(pe4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    c(pe4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    k(h, pe4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(pe4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((j(pe4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                i(pe4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                h(pe4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(pe4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                cz7 cz7Var = (cz7) this.b.get(obj.getClass());
                if (cz7Var != null) {
                    k(cz7Var, pe4Var, obj, z);
                    return;
                }
                zmc zmcVar = (zmc) this.c.get(obj.getClass());
                if (zmcVar != null) {
                    u59 u59Var = this.d;
                    u59Var.b = false;
                    u59Var.d = pe4Var;
                    u59Var.c = z;
                    zmcVar.a(obj, u59Var);
                } else if (obj instanceof axd) {
                    h(pe4Var, ((axd) obj).zza(), true);
                } else if (obj instanceof Enum) {
                    h(pe4Var, ((Enum) obj).ordinal(), true);
                } else {
                    k(cnd.g, pe4Var, obj, z);
                }
            }
        }
    }

    @Override
    public final dz7 d(pe4 pe4Var, boolean z) {
        h(pe4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final dz7 e(pe4 pe4Var, int i) {
        h(pe4Var, i, true);
        return this;
    }

    @Override
    public final dz7 f(pe4 pe4Var, double d) {
        b(pe4Var, d, true);
        return this;
    }

    @Override
    public final dz7 g(pe4 pe4Var, long j) {
        i(pe4Var, j, true);
        return this;
    }

    public final void h(pe4 pe4Var, int i, boolean z) {
        if (!z || i != 0) {
            nxd nxdVar = (nxd) pe4Var.b(nxd.class);
            if (nxdVar != null) {
                int ordinal = nxdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((nxdVar.zza() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(nxdVar.zza() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(nxdVar.zza() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(pe4 pe4Var, long j, boolean z) {
        if (!z || j != 0) {
            nxd nxdVar = (nxd) pe4Var.b(nxd.class);
            if (nxdVar != null) {
                int ordinal = nxdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((nxdVar.zza() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(nxdVar.zza() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(nxdVar.zza() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void k(cz7 cz7Var, pe4 pe4Var, Object obj, boolean z) {
        e96 e96Var = new e96((byte) 3);
        e96Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = e96Var;
            cz7Var.a(obj, this);
            this.a = outputStream;
            long j = e96Var.b;
            e96Var.close();
            if (z && j == 0) {
                return;
            }
            l((j(pe4Var) << 3) | 2);
            m(j);
            cz7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                e96Var.close();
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
