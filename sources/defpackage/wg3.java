package defpackage;

import java.nio.ByteBuffer;
public final class wg3 extends rxa implements wqb {
    public final String r;
    public final frb s;

    public wg3(String str, frb frbVar) {
        super(new brb[2], new crb[2]);
        this.r = str;
        q(1024);
        this.s = frbVar;
    }

    @Override
    public final ic3 f() {
        return new brb();
    }

    @Override
    public final kc3 g() {
        return new wxa(this);
    }

    @Override
    public final String getName() {
        return this.r;
    }

    @Override
    public final gc3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    @Override
    public final gc3 i(ic3 ic3Var, kc3 kc3Var, boolean z) {
        brb brbVar = (brb) ic3Var;
        crb crbVar = (crb) kc3Var;
        try {
            ByteBuffer byteBuffer = brbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            frb frbVar = this.s;
            if (z) {
                frbVar.reset();
            }
            vqb k = frbVar.k(0, limit, array);
            long j = brbVar.e;
            long j2 = brbVar.r;
            crbVar.timeUs = j;
            crbVar.a = k;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            crbVar.b = j;
            crbVar.shouldBeSkipped = false;
            return null;
        } catch (xqb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
