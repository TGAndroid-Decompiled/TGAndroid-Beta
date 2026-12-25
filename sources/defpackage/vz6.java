package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public interface vz6 {
    void c(int i, g93 g93Var, long j, int i2);

    void e(int i, int i2, int i3, long j);

    void f(int i);

    void flush();

    void g();

    ByteBuffer getInputBuffer(int i);

    ByteBuffer getOutputBuffer(int i);

    MediaFormat getOutputFormat();

    boolean h(mo4 mo4Var);

    void i(int i, long j);

    int j();

    int k(MediaCodec.BufferInfo bufferInfo);

    void l(tac tacVar);

    void m(int i);

    void n(Surface surface);

    void o(ArrayList arrayList);

    void p(m07 m07Var, Handler handler);

    void q(ArrayList arrayList);

    void release();

    void setParameters(Bundle bundle);
}
