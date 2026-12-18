package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public interface zy6 {
    void c(int i, e83 e83Var, long j, int i2);

    void f(int i, int i2, int i3, long j);

    void flush();

    void g(int i);

    ByteBuffer getInputBuffer(int i);

    ByteBuffer getOutputBuffer(int i);

    MediaFormat getOutputFormat();

    void h();

    boolean i(kn4 kn4Var);

    void j(int i, long j);

    int k();

    int l(MediaCodec.BufferInfo bufferInfo);

    void m(z9c z9cVar);

    void n(int i);

    void o(Surface surface);

    void p(ArrayList arrayList);

    void q(qz6 qz6Var, Handler handler);

    void r(ArrayList arrayList);

    void release();

    void setParameters(Bundle bundle);
}
