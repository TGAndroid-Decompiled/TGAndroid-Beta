package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
public final class xb4 extends yb4 {
    public final p97 Z;
    public final LogSessionId a0;
    public boolean b0;

    public xb4(p97 p97Var, mk2 mk2Var, my myVar, LogSessionId logSessionId) {
        super(1, mk2Var, myVar);
        this.Z = p97Var;
        this.a0 = logSessionId;
    }

    @Override
    public final boolean L() {
        MediaCodec.BufferInfo bufferInfo;
        xd3 b = this.O.b();
        if (b != null) {
            if (!this.b0) {
                if (this.P.e()) {
                    ByteBuffer byteBuffer = b.c;
                    byteBuffer.getClass();
                    byteBuffer.limit(0);
                    b.addFlag(4);
                    this.Q = this.O.g();
                    return false;
                }
                ByteBuffer d = this.P.d();
                if (d != null) {
                    b.c(d.limit());
                    b.c.put(d).flip();
                    we3 we3Var = this.P;
                    if (we3Var.g(false)) {
                        bufferInfo = we3Var.a;
                    } else {
                        bufferInfo = null;
                    }
                    bufferInfo.getClass();
                    b.e = bufferInfo.presentationTimeUs;
                    b.setFlags(bufferInfo.flags);
                    this.P.j();
                    this.b0 = true;
                }
            }
            if (this.O.g()) {
                this.b0 = false;
                return true;
            }
        }
        return false;
    }

    @Override
    public final void M(ew4 ew4Var) {
        nif.f(!U(ew4Var));
        LogSessionId logSessionId = this.a0;
        p97 p97Var = this.Z;
        we3 b = ((f63) p97Var.b).b(ud.d(ew4Var), ew4Var, null, false, logSessionId);
        p97Var.c = b.c();
        this.P = b;
    }

    @Override
    public final boolean U(ew4 ew4Var) {
        if (Objects.equals(ew4Var.t, "audio/raw") && ovc.P(ew4Var.Q)) {
            return true;
        }
        return false;
    }

    @Override
    public final String i() {
        return "ExoAssetLoaderAudioRenderer";
    }
}
