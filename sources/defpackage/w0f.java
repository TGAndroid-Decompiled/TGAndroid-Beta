package defpackage;

import java.io.IOException;
public abstract class w0f implements Cloneable {
    public final a1f a;
    public a1f b;
    public boolean c = false;

    public w0f(a1f a1fVar) {
        this.a = a1fVar;
        this.b = (a1f) a1fVar.d(4);
    }

    public static void b(a1f a1fVar, a1f a1fVar2) {
        s9f s9fVar = s9f.c;
        s9fVar.getClass();
        s9fVar.a(a1fVar.getClass()).e(a1fVar, a1fVar2);
    }

    public final void a(a1f a1fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, a1fVar);
    }

    public final void c(byte[] bArr, int i, eye eyeVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            s9f s9fVar = s9f.c;
            a1f a1fVar = this.b;
            s9fVar.getClass();
            kaf a = s9fVar.a(a1fVar.getClass());
            a1f a1fVar2 = this.b;
            ?? obj = new Object();
            eyeVar.getClass();
            a.c(a1fVar2, bArr, 0, i, obj);
        } catch (s2f e) {
            throw e;
        } catch (IOException e2) {
            odc.g("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw s2f.a();
        }
    }

    public final Object clone() {
        w0f w0fVar = (w0f) this.a.d(5);
        w0fVar.a(e());
        return w0fVar;
    }

    public final void d() {
        a1f a1fVar = (a1f) this.b.d(4);
        b(a1fVar, this.b);
        this.b = a1fVar;
    }

    public final a1f e() {
        boolean z = this.c;
        a1f a1fVar = this.b;
        if (z) {
            return a1fVar;
        }
        s9f s9fVar = s9f.c;
        s9fVar.getClass();
        s9fVar.a(a1fVar.getClass()).b(a1fVar);
        this.c = true;
        return this.b;
    }

    public final a1f f() {
        a1f e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                s9f s9fVar = s9f.c;
                s9fVar.getClass();
                z = s9fVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
