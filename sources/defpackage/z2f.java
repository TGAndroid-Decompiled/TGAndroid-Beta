package defpackage;

import java.io.IOException;
public abstract class z2f implements Cloneable {
    public final d3f a;
    public d3f b;
    public boolean c = false;

    public z2f(d3f d3fVar) {
        this.a = d3fVar;
        this.b = (d3f) d3fVar.d(4);
    }

    public static void b(d3f d3fVar, d3f d3fVar2) {
        vbf vbfVar = vbf.c;
        vbfVar.getClass();
        vbfVar.a(d3fVar.getClass()).d(d3fVar, d3fVar2);
    }

    public final void a(d3f d3fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, d3fVar);
    }

    public final void c(byte[] bArr, int i, h0f h0fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            vbf vbfVar = vbf.c;
            d3f d3fVar = this.b;
            vbfVar.getClass();
            ncf a = vbfVar.a(d3fVar.getClass());
            d3f d3fVar2 = this.b;
            ?? obj = new Object();
            h0fVar.getClass();
            a.c(d3fVar2, bArr, 0, i, obj);
        } catch (v4f e) {
            throw e;
        } catch (IOException e2) {
            nfc.h("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw v4f.a();
        }
    }

    public final Object clone() {
        z2f z2fVar = (z2f) this.a.d(5);
        z2fVar.a(e());
        return z2fVar;
    }

    public final void d() {
        d3f d3fVar = (d3f) this.b.d(4);
        b(d3fVar, this.b);
        this.b = d3fVar;
    }

    public final d3f e() {
        boolean z = this.c;
        d3f d3fVar = this.b;
        if (z) {
            return d3fVar;
        }
        vbf vbfVar = vbf.c;
        vbfVar.getClass();
        vbfVar.a(d3fVar.getClass()).b(d3fVar);
        this.c = true;
        return this.b;
    }

    public final d3f f() {
        d3f e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                vbf vbfVar = vbf.c;
                vbfVar.getClass();
                z = vbfVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
