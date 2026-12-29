package defpackage;

import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
public final class wg4 implements WritableByteChannel {
    public final FileOutputStream a;
    public final FileChannel b;

    public wg4(FileOutputStream fileOutputStream) {
        this.a = fileOutputStream;
        this.b = fileOutputStream.getChannel();
    }

    public final void a(long j) {
        this.b.position(j);
    }

    @Override
    public final void close() {
        this.a.close();
    }

    @Override
    public final boolean isOpen() {
        return this.b.isOpen();
    }

    @Override
    public final int write(ByteBuffer byteBuffer) {
        return this.b.write(byteBuffer);
    }
}
