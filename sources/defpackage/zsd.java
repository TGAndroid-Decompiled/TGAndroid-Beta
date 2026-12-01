package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class zsd implements hv7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final qc4 f = new qc4("key", m00.n(nsb.q(qsd.class, new kqd(1))));
    public static final qc4 g = new qc4("value", m00.n(nsb.q(qsd.class, new kqd(2))));
    public static final did h = did.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final k19 d = new k19(this, (byte) 3);

    public zsd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(qc4 qc4Var) {
        qsd qsdVar = (qsd) qc4Var.b(qsd.class);
        if (qsdVar != null) {
            return qsdVar.zza();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final hv7 a(qc4 qc4Var, Object obj) {
        c(qc4Var, obj, true);
        return this;
    }

    public final void b(qc4 qc4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(qc4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(qc4 qc4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((j(qc4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    c(qc4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    k(h, qc4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(qc4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((j(qc4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                i(qc4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                h(qc4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(qc4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                gv7 gv7Var = (gv7) this.b.get(obj.getClass());
                if (gv7Var != null) {
                    k(gv7Var, qc4Var, obj, z);
                    return;
                }
                bic bicVar = (bic) this.c.get(obj.getClass());
                if (bicVar != null) {
                    k19 k19Var = this.d;
                    k19Var.b = false;
                    k19Var.d = qc4Var;
                    k19Var.c = z;
                    bicVar.a(obj, k19Var);
                } else if (obj instanceof csd) {
                    h(qc4Var, ((csd) obj).zza(), true);
                } else if (obj instanceof Enum) {
                    h(qc4Var, ((Enum) obj).ordinal(), true);
                } else {
                    k(did.g, qc4Var, obj, z);
                }
            }
        }
    }

    @Override
    public final hv7 d(qc4 qc4Var, boolean z) {
        h(qc4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final hv7 e(qc4 qc4Var, int i) {
        h(qc4Var, i, true);
        return this;
    }

    @Override
    public final hv7 f(qc4 qc4Var, double d) {
        b(qc4Var, d, true);
        return this;
    }

    @Override
    public final hv7 g(qc4 qc4Var, long j) {
        i(qc4Var, j, true);
        return this;
    }

    public final void h(qc4 qc4Var, int i, boolean z) {
        if (!z || i != 0) {
            qsd qsdVar = (qsd) qc4Var.b(qsd.class);
            if (qsdVar != null) {
                int ordinal = qsdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((qsdVar.zza() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(qsdVar.zza() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(qsdVar.zza() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(qc4 qc4Var, long j, boolean z) {
        if (!z || j != 0) {
            qsd qsdVar = (qsd) qc4Var.b(qsd.class);
            if (qsdVar != null) {
                int ordinal = qsdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((qsdVar.zza() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(qsdVar.zza() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(qsdVar.zza() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void k(gv7 gv7Var, qc4 qc4Var, Object obj, boolean z) {
        u56 u56Var = new u56((byte) 3);
        u56Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = u56Var;
            gv7Var.a(obj, this);
            this.a = outputStream;
            long j = u56Var.b;
            u56Var.close();
            if (z && j == 0) {
                return;
            }
            l((j(qc4Var) << 3) | 2);
            m(j);
            gv7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                u56Var.close();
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
