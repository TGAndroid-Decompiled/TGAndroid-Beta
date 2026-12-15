package defpackage;

import java.nio.ByteBuffer;
public final class zg3 extends sva implements pob {
    public final String r;
    public final yob s;

    public zg3(String str, yob yobVar) {
        super(new uob[2], new vob[2]);
        this.r = str;
        q(1024);
        this.s = yobVar;
    }

    @Override
    public final nc3 f() {
        return new uob();
    }

    @Override
    public final pc3 g() {
        return new xva(this);
    }

    @Override
    public final String getName() {
        return this.r;
    }

    @Override
    public final lc3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    @Override
    public final lc3 i(nc3 nc3Var, pc3 pc3Var, boolean z) {
        uob uobVar = (uob) nc3Var;
        vob vobVar = (vob) pc3Var;
        try {
            ByteBuffer byteBuffer = uobVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            yob yobVar = this.s;
            if (z) {
                yobVar.reset();
            }
            oob j = yobVar.j(0, limit, array);
            long j2 = uobVar.e;
            long j3 = uobVar.r;
            vobVar.timeUs = j2;
            vobVar.a = j;
            if (j3 != Long.MAX_VALUE) {
                j2 = j3;
            }
            vobVar.b = j2;
            vobVar.shouldBeSkipped = false;
            return null;
        } catch (qob e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
