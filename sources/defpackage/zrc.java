package defpackage;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
public final class zrc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public zrc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        mze.d(1, allocate);
        mze.d(0, allocate);
        mze.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        mze.d(this.f, allocate);
        mze.d(this.h, allocate);
        mze.b(allocate, 72.0d);
        mze.b(allocate, 72.0d);
        allocate.putInt(0);
        mze.d(1, allocate);
        allocate.put((byte) (xbf.b(this.n) & 255));
        allocate.put(xbf.a(this.n));
        int b = xbf.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        mze.d(24, allocate);
        mze.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override
    public final long getSize() {
        int i;
        long b = b();
        long j = 78 + b;
        if (b + 86 >= 4294967296L) {
            i = 16;
        } else {
            i = 8;
        }
        return j + i;
    }
}
