package defpackage;

import java.nio.charset.StandardCharsets;
import org.telegram.tgnet.ConnectionsManager;
public final class zy implements j5b {
    public final byte a = 2;
    public final long b;
    public final int c;
    public final byte d;

    public zy(int i, long j, int i2) {
        this.c = i;
        this.b = j;
        this.d = i2;
    }

    public final boolean a(int i, int i2) {
        byte b = this.d;
        if (b != 1) {
            if ((b == 2 || b == 3) && ConnectionsManager.getInstance(i).getCurrentTime() >= this.b) {
                return false;
            }
        } else if (this.c >= i2) {
            return false;
        }
        return true;
    }

    public final int b() {
        byte b = this.d;
        if (b != 2) {
            if (b != 3) {
                return 14;
            }
            return 16;
        }
        return 15;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("AtomSizeTooSmall{type=");
                String str = ovc.a;
                int i = this.c;
                sb.append(new String(new byte[]{(byte) (i >> 24), (byte) (i >> 16), (byte) (i >> 8), (byte) i}, StandardCharsets.US_ASCII));
                sb.append(", size=");
                sb.append(this.b);
                sb.append(", minHeaderSize=");
                return cyb.h(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public zy(long j, int i, int i2) {
        this.b = j;
        this.c = i;
        this.d = i2;
    }

    public zy(int i, int i2, long j) {
        this.d = i;
        this.b = j;
        this.c = i2;
    }
}
