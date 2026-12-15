package defpackage;

import java.nio.ByteBuffer;
public final class zg3 extends pva implements kob {
    public final String r;
    public final tob s;

    public zg3(String str, tob tobVar) {
        super(new pob[2], new qob[2]);
        this.r = str;
        q(1024);
        this.s = tobVar;
    }

    @Override
    public final nc3 f() {
        return new pob();
    }

    @Override
    public final pc3 g() {
        return new uva(this);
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
        pob pobVar = (pob) nc3Var;
        qob qobVar = (qob) pc3Var;
        try {
            ByteBuffer byteBuffer = pobVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            tob tobVar = this.s;
            if (z) {
                tobVar.reset();
            }
            job j = tobVar.j(0, limit, array);
            long j2 = pobVar.e;
            long j3 = pobVar.r;
            qobVar.timeUs = j2;
            qobVar.a = j;
            if (j3 != Long.MAX_VALUE) {
                j2 = j3;
            }
            qobVar.b = j2;
            qobVar.shouldBeSkipped = false;
            return null;
        } catch (lob e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
